package com.example.trailerstv.models

object TrailerData {
    val trailers = listOf(
        Trailer(
            title = "Interstellar",
            // Trailer oficial archivado (formato mp4 directo)
            videoUrl = "https://archive.org/download/InterstellarMovieTrailer/Interstellar%20Movie%20-%20Official%20Trailer%203.mp4",
            // Póster oficial resolución original (TMDB)
            imageUrl = "https://wallpapercat.com/w/full/5/a/0/306069-3840x2160-desktop-4k-interstellar-wallpaper.jpg",
            description = "Un grupo de astronautas viajan a través de un agujero de gusano en busca de un nuevo hogar para la humanidad."
        ),
        Trailer(
            title = "Inception",
            // Trailer oficial archivado
            videoUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSMp2E7l2bNFeyeLHMlpQeVF8eJ421RP2xcCQ&s",
            // Póster oficial resolución original (TMDB)
            imageUrl = "https://image.tmdb.org/t/p/original/9gk7adHYeDvHkCSEqAvQNLV5Uge.jpg",
            description = "Un ladrón con la habilidad de entrar a los sueños de las personas acepta una última misión para redimirse."
        ),
        Trailer(
            title = "The Dark Knight",
            // Trailer oficial archivado
            videoUrl = "https://archive.org/download/TheDarkKnight_201812/TheDarkKnight.mp4",
            // Póster oficial resolución original (TMDB)
            imageUrl = "https://m.media-amazon.com/images/I/7175EHtzjhL.jpg",
            description = "Batman enfrenta su mayor desafío psicológico y físico cuando el Joker desata el caos en Gotham."
        )
    )
}