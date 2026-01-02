
package com.example.maria_calle_holguin_evaluacion_2.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.maria_calle_holguin_evaluacion_2.R
import com.example.maria_calle_holguin_evaluacion_2.databinding.FragmentHomeBinding
import com.example.maria_calle_holguin_evaluacion_2.ui.viewmodel.QuotesViewModel
import com.example.maria_calle_holguin_evaluacion_2.ui.viewmodel.SettingsViewModel
import com.example.maria_calle_holguin_evaluacion_2.utils.showSnack
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    // 🔽 Requiere 'androidx.fragment:fragment-ktx' para funcionar
    private val quotesVM: QuotesViewModel by viewModels()
    private val settingsVM: SettingsViewModel by viewModels()

    private var allowDeleteOnHome = false
    private var currentQuoteId: Int? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        // Toolbar "engranaje" -> navegar a Settings
        requireActivity()
            .findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
            .setOnMenuItemClickListener {
                if (it.itemId == R.id.action_settings) {
                    findNavController().navigate(R.id.settingsFragment)
                    true
                } else false
            }

        // Observa el switch de configuración
        viewLifecycleOwner.lifecycleScope.launch {
            settingsVM.allowDeleteOnHome.collectLatest { allow ->
                allowDeleteOnHome = allow
                binding.cardQuote.isLongClickable = allow
            }
        }

        // Muestra la cita aleatoria
        viewLifecycleOwner.lifecycleScope.launch {
            quotesVM.randomQuote.collectLatest { quote ->
                if (quote != null) {
                    currentQuoteId = quote.id
                    binding.tvQuoteText.text = quote.text
                    binding.tvQuoteAuthor.text = quote.author
                } else {
                    binding.tvQuoteText.text = getString(R.string.no_quotes)
                    binding.tvQuoteAuthor.text = ""
                }
            }
        }

        // Long-press para borrar (si el switch está ON)
        binding.cardQuote.setOnLongClickListener {
            val id = currentQuoteId
            if (allowDeleteOnHome && id != null) {
                showSnack(binding.root, getString(R.string.confirm_delete)) {
                    quotesVM.deleteById(id)
                }
                true
            } else {
                false
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
