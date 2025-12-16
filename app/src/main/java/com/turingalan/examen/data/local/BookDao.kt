package com.turingalan.examen.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query


@Dao
interface BookDao {

    @Insert(onConflict = REPLACE)
    suspend fun insert(book: BookEntity)

    @Delete
    suspend fun delete(book: BookEntity)

    @Query("SELECT * FROM BookEntity")
    fun getAll(): List<BookEntity>


    @Query("SELECT * FROM BookEntity WHERE title = :title")
    fun getBookByName(name: String): Result<List<BookEntity>>



}
//   @Insert(onConflict = REPLACE)
//    suspend fun insert(character: CharacterEntity)
//
//    @Delete
//    suspend fun delete(character: CharacterEntity):Int
//
//    @Query("SELECT * FROM character")
//    fun getAll(): List<CharacterEntity>
//
//    @Query("SELECT * FROM character")
//    fun observeAll(): Flow<List<CharacterEntity>>
//
//    @Query("SELECT * FROM character WHERE id = :id")
//    suspend fun readCharacterById(id: Long): CharacterEntity?