package com.turingalan.examen.data
import com.turingalan.examen.data.model.Book
import org.w3c.dom.CharacterData


interface BookDataSource {

        suspend fun addAll(bookList: List<Book>)
        suspend fun getBooksByName(name: String): Result<List<Book>>

        suspend fun getBookByName(name: String): Result<Book>

}