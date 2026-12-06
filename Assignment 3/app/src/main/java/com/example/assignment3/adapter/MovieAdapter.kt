package com.example.assignment3.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment3.R
import com.example.assignment3.database.Movie

class MovieAdapter(
    private val onEditClick: (Movie) -> Unit,
    private val onDeleteClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    private var movieList = emptyList<Movie>()
    private var fullMovieList = emptyList<Movie>()

    class MovieViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val imgPoster: ImageView =
            itemView.findViewById(R.id.imgMoviePoster)

        val tvTitle: TextView =
            itemView.findViewById(R.id.tvMovieTitle)

        val tvInfo: TextView =
            itemView.findViewById(R.id.tvMovieInfo)

        val tvStatus: TextView =
            itemView.findViewById(R.id.tvMovieStatus)

        val tvRating: TextView =
            itemView.findViewById(R.id.tvMovieRating)

        val tvNotes: TextView =
            itemView.findViewById(R.id.tvMovieNotes)

        val btnEdit: Button =
            itemView.findViewById(R.id.btnEdit)

        val btnDelete: Button =
            itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {

        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_movie, parent, false
        )

        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {

        val movie = movieList[position]

        holder.tvTitle.text = movie.title

        holder.tvInfo.text =
            "${movie.type} • ${movie.genre} • ${movie.releaseYear}"

        holder.tvStatus.text = "Status: ${movie.status}"

        holder.tvRating.text = "Rating: ${movie.rating} / 5"

        holder.tvNotes.text = "Notes: ${movie.notes}"

        if (movie.imageUri != null) {
            holder.imgPoster.setImageURI(Uri.parse(movie.imageUri))
        } else {
            holder.imgPoster.setImageDrawable(null)
        }

        holder.btnEdit.setOnClickListener {
            onEditClick(movie)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(movie)
        }
    }

    override fun getItemCount(): Int {
        return movieList.size
    }

    fun setMovies(movies: List<Movie>) {
        fullMovieList = movies
        movieList = movies
        notifyDataSetChanged()
    }

    fun filterMovies(query: String, status: String = "All") {

        movieList = fullMovieList.filter { movie ->

            val matchesSearch =
                movie.title.contains(query, ignoreCase = true) ||
                        movie.genre.contains(query, ignoreCase = true) ||
                        movie.type.contains(query, ignoreCase = true)

            val matchesStatus =
                status == "All" || movie.status == status

            matchesSearch && matchesStatus
        }

        notifyDataSetChanged()
    }
}
