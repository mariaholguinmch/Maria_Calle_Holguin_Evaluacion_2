package com.example.maria_calle_holguin_evaluacion_2.ui.manage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.maria_calle_holguin_evaluacion_2.databinding.FragmentManageQuotesBinding
import com.example.maria_calle_holguin_evaluacion_2.ui.adapter.QuoteAdapter
import com.example.maria_calle_holguin_evaluacion_2.ui.viewmodel.QuotesViewModel
import com.example.maria_calle_holguin_evaluacion_2.utils.showToast
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ManageQuotesFragment : Fragment() {

    private var _binding: FragmentManageQuotesBinding? = null
    private val binding get() = _binding!!

    // Usa la clase, no el nombre del archivo .kt
    private val quotesVM: QuotesViewModel by viewModels()

    private lateinit var adapter: QuoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentManageQuotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // Tu Quote tiene id: Int, así que NO convertimos a Int
        adapter = QuoteAdapter(onDelete = { quote ->
            quotesVM.deleteById(quote.id)
        })

        binding.rvQuotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvQuotes.adapter = adapter
        binding.rvQuotes.addItemDecoration(
            DividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL)
        )

        binding.tvAdd.setOnClickListener {
            val text = binding.etQuote.text?.toString().orEmpty()
            val author = binding.etAuthor.text?.toString().orEmpty()
            if (text.isBlank() || author.isBlank()) {
                showToast(requireContext(), "Por favor, completa ambos campos")
            } else {
                quotesVM.addQuote(text, author)
                binding.etQuote.text = null
                binding.etAuthor.text = null
            }
        }

        // Colecta el StateFlow del ViewModel y actualiza el adapter
        viewLifecycleOwner.lifecycleScope.launch {
            quotesVM.allQuotes.collectLatest { list ->
                // Si tu adapter usa submit(list) en vez de submitList(list), cambia esta línea.
                adapter.submit(list)
            }
        }

        // No llames quotesVM.refresh(): tu VM no lo tiene y no es necesario.
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}



