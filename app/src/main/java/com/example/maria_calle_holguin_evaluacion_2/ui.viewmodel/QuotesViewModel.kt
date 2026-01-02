package com.example.maria_calle_holguin_evaluacion_2.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.maria_calle_holguin_evaluacion_2.data.repository.Quote
import com.example.maria_calle_holguin_evaluacion_2.data.repository.QuotesRepository
import com.example.maria_calle_holguin_evaluacion_2.data.repository.SqliteQuotesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class QuotesViewModel(app: Application) : AndroidViewModel(app) {
    private val repo: QuotesRepository = SqliteQuotesRepository(app)

    val allQuotes: StateFlow<List<Quote>> =
        repo.getAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val randomQuote: StateFlow<Quote?> =
        repo.getRandom().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun addQuote(text: String, author: String) = viewModelScope.launch {
        if (text.isNotBlank() && author.isNotBlank()) repo.insert(text, author)
    }

    fun deleteById(id: Int) = viewModelScope.launch { repo.delete(id) }
}