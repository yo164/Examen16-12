package com.turingalan.examen.data.remote.model

data class BookRemote(
    val id:String,
    val title:String = "",
    val authors:List<String> = listOf(),
    val publicationYear:Int = 9999,
)