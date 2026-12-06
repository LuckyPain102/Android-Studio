package com.example.assignment3.database

object CatalogueData {

    val movies = listOf(

        // Movies
        Catalogue( title = "Interstellar", type = "Movie", genre = "Sci-Fi", releaseYear = 2014, description = "A journey through space and time.",  imageName = "interstellar" ),
        Catalogue( title = "Inception", type = "Movie", genre = "Action", releaseYear = 2010, description = "A thief enters people's dreams.",  imageName = "inception" ),
        Catalogue( title = "Your Name", type = "Movie", genre = "Romance", releaseYear = 2016, description = "Two teenagers mysteriously switch bodies.",  imageName = "your_name" ),
        Catalogue( title = "The Dark Knight", type = "Movie", genre = "Action", releaseYear = 2008, description = "Batman faces a dangerous criminal.",  imageName = "the_dark_knight" ),
        Catalogue( title = "Spider-Man: Into the Spider-Verse", type = "Movie", genre = "Animation", releaseYear = 2018, description = "A young Spider-Man discovers the multiverse.",  imageName = "spiderverse" ),

        // Anime
        Catalogue( title = "Attack on Titan", type = "Anime", genre = "Action", releaseYear = 2013, description = "Humanity fights against giant Titans.",  imageName = "attack_on_titan" ),
        Catalogue( title = "Demon Slayer", type = "Anime", genre = "Action", releaseYear = 2019, description = "Tanjiro begins a journey to save his sister.",  imageName = "demon_slayer" ),
        Catalogue( title = "Jujutsu Kaisen", type = "Anime", genre = "Fantasy", releaseYear = 2020, description = "Sorcerers fight dangerous curses.",  imageName = "jujutsu_kaisen" ),
        Catalogue( title = "A Silent Voice", type = "Anime", genre = "Drama", releaseYear = 2016, description = "Depression with a cute looks",  imageName = "a_silent_voice" ),
        Catalogue( title = "Spirited Away", type = "Anime", genre = "Fantasy", releaseYear = 2001, description = "A girl enters a mysterious spirit world.",  imageName = "spirited_away" ),

        // TV Shows
        Catalogue( title = "Breaking Bad", type = "TV Show", genre = "Crime", releaseYear = 2008, description = "Let them cook",  imageName = "breaking_bad" ),
        Catalogue( title = "Stranger Things", type = "TV Show", genre = "Sci-Fi", releaseYear = 2016, description = "Things here are strange",  imageName = "the_last_of_us" ),
        Catalogue( title = "The Last of Us", type = "TV Show", genre = "Drama", releaseYear = 2023, description = "There are more of us",  imageName = "the_last_of_us" ),
        Catalogue( title = "Wednesday", type = "TV Show", genre = "Mystery", releaseYear = 2022, description = "Wednesday at school.",  imageName = "wednesday" ),
        Catalogue( title = "Sherlock", type = "TV Show", genre = "Crime", releaseYear = 2010, description = "detective solves cases.",  imageName = "sherlock" )
    )
}
