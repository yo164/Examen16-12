package com.turingalan.examen.data.remote

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

class BookRemoteDataSource@Inject constructor(
    private val api: BookApi,
    private val scope: CoroutineScope
): BookDataSource {
    override suspend fun addAll(bookList: List<Book>) {

    }

    override suspend fun getBooksByName(name: String): Result<List<Book>> {
        val response = api.getBooksByName(name)


    }


    override suspend fun getBookByName(name:String): Result<Book>{
        val response = api.getBookByName(name)
        return response.body()?.let { bookList ->
            bookList.firstOrNull()?.toExternal()
        }
    }

}