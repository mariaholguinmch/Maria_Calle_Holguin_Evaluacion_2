package com.example.maria_calle_holguin_evaluacion_2.data.repository

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlin.random.Random

private const val DB_NAME = "quotes.db"
private const val DB_VERSION = 1
private const val TBL_QUOTES = "quotes"

class QuotesDbHelper(ctx: Context) : SQLiteOpenHelper(ctx, DB_NAME, null, DB_VERSION) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE quotes(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                text TEXT NOT NULL,
                author TEXT NOT NULL
            )
            """.trim()
        )
        fun seed(text: String, author: String) {
            val cv = ContentValues()
            cv.put("text", text); cv.put("author", author)
            db.insert(TBL_QUOTES, null, cv)
        }
        seed("El éxito consiste en obtener lo que se desea. La felicidad en disfrutar lo que se obtiene.","Ralph Waldo Emerson")
        seed("Las personas no son recordadas por el número de veces que fracasan, sino por el número de veces que tienen éxito.","Thomas Edison")
        seed("Ningún viento es bueno para el barco que no sabe adónde va.","Séneca")
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
}

class SqliteQuotesRepository(ctx: Context) : QuotesRepository {
    private val db = QuotesDbHelper(ctx.applicationContext).writableDatabase
    private val state = MutableStateFlow(loadAll())

    private fun loadAll(): List<Quote> {
        val list = mutableListOf<Quote>()
        db.rawQuery("SELECT id, text, author FROM quotes ORDER BY id DESC", null).use { c ->
            while (c.moveToNext()) {
                list.add(Quote(
                    id = c.getInt(0),
                    text = c.getString(1),
                    author = c.getString(2)
                ))
            }
        }
        return list
    }

    override fun getAll(): Flow<List<Quote>> = state

    override fun getRandom(): Flow<Quote?> = state.map { list ->
        if (list.isEmpty()) null else list[kotlin.random.Random.nextInt(list.size)]
    }

    override suspend fun insert(text: String, author: String) {
        val cv = ContentValues()
        cv.put("text", text.trim()); cv.put("author", author.trim())
        db.insert(TBL_QUOTES, null, cv)
        state.value = loadAll()
    }

    override suspend fun delete(id: Int) {
        db.delete(TBL_QUOTES, "id=?", arrayOf(id.toString()))
        state.value = loadAll()
    }
}
