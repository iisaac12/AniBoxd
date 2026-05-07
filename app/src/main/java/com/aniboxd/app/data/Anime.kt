package com.aniboxd.app.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Anime(
    val id: String,
    val title: String,
    @SerialName("image_url")
    val imageUrl: String,
    val rating: Double,
    val year: Int,
    val genres: List<String>
)

val mockAnimeList = listOf(
    Anime("1", "One Piece", "https://images.unsplash.com/photo-1578632292335-df3abbb0d586", 9.1, 1999, listOf("Action", "Adventure")),
    Anime("2", "Jujutsu Kaisen", "https://images.unsplash.com/photo-1618336753974-aae8e04506aa", 8.7, 2020, listOf("Action", "Fantasy")),
    Anime("3", "Attack on Titan", "https://images.unsplash.com/photo-1541562232579-512a21360020", 9.0, 2013, listOf("Action", "Drama")),
    Anime("4", "Demon Slayer", "https://images.unsplash.com/photo-1621478373722-151d743d53a9", 8.8, 2019, listOf("Action", "Supernatural")),
    Anime("5", "Steins;Gate", "https://images.unsplash.com/photo-1528360983277-13d401cdc186", 9.1, 2011, listOf("Sci-Fi", "Thriller")),
    Anime("6", "Haikyuu!!", "https://images.unsplash.com/photo-1628155239482-7561317d6abe", 8.9, 2014, listOf("Sports", "Drama"))
)
