package com.example.maria_calle_holguin_evaluacion_2.data.repository

import kotlinx.coroutines.flow.Flow

data class Quote(val id: Int, val text: String, val author: String)

interface QuotesRepository {
    fun getAll(): Flow<List<Quote>>
    fun getRandom(): Flow<Quote?>
    suspend fun insert(text: String, author: String)
    suspend fun delete(id: Int)
}