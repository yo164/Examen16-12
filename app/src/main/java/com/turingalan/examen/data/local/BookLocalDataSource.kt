package com.turingalan.examen.data.local

import com.turingalan.examen.common.exception.BookNotFoundException
import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.ui.navigation.Routes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class BookLocalDataSource@Inject constructor(
    private val scope: CoroutineScope,
    private val bookDao: BookDao
): BookDataSource {

    override suspend fun addAll(bookList: List<Book>){
        bookList.forEach {
            book -> val entity = book.toEntity()
            withContext(Dispatchers.IO){
                bookDao.insert(entity)
            }
        }
    }

    override suspend fun getBooksByName(name: String): Result<List<Book>>  {
        val entity = bookDao.getBookByName(name)
        return if(entity == null){
            Result.failure(BookNotFoundException)
        }
    }

    override suspend fun getBookByName(name: String): Result<Book> {

    }


}