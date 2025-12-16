package com.turingalan.examen.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.turingalan.examen.data.model.Book


@Database(
    entities = [BookEntity::class],
    version = 1
)


abstract class BookDataBase : RoomDatabase(){

    abstract fun getBookDao(): BookDao


}