package com.example.post7

import com.google.gson.annotations.SerializedName

data class Book(
    @SerializedName("title")
    val title: String?,

    @SerializedName("releaseDate")
    val releaseDate: String?,

    @SerializedName("description")
    val description: String?,

    @SerializedName("cover")
    val cover: String?
)