package com.example.evafinal.data.remote

import com.google.gson.annotations.SerializedName

data class VideojuegoDto(
    val id: Int,
    @SerializedName("title") val name: String,
    @SerializedName("thumbnail") val backgroundImage: String?,
    @SerializedName("release_date") val released: String?,
    @SerializedName("short_description") val shortDescription: String?,
)
