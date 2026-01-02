package com.example.maria_calle_holguin_evaluacion_2.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.maria_calle_holguin_evaluacion_2.data.repository.Quote
import com.example.maria_calle_holguin_evaluacion_2.databinding.ItemQuoteBinding

class QuoteAdapter(
    private val onDelete: (Quote) -> Unit
) : RecyclerView.Adapter<QuoteAdapter.VH>() {

    private val items = mutableListOf<Quote>()

    fun submit(list: List<Quote>) {
        items.clear(); items.addAll(list); notifyDataSetChanged()
    }

    inner class VH(val b: ItemQuoteBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(ItemQuoteBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.tvItemText.text = item.text
        holder.b.tvItemAuthor.text = item.author
        holder.b.ivDelete.setOnClickListener { onDelete(item) }
    }

    override fun getItemCount() = items.size
}
