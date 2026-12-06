package com.example.assignment3.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.assignment3.R
import com.example.assignment3.database.Catalogue

class CatalogueAdapter(
    private val onAddClick: (Catalogue) -> Unit
) : RecyclerView.Adapter<CatalogueAdapter.CatalogueViewHolder>() {

    private var catalogueList = emptyList<Catalogue>()

    class CatalogueViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val imgPoster: ImageView =
            itemView.findViewById(R.id.imgCataloguePoster)

        val tvTitle: TextView =
            itemView.findViewById(R.id.tvCatalogueTitle)

        val tvInfo: TextView =
            itemView.findViewById(R.id.tvCatalogueInfo)

        val tvDescription: TextView =
            itemView.findViewById(R.id.tvCatalogueDescription)

        val btnAdd: Button =
            itemView.findViewById(R.id.btnAddToWatchlist)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CatalogueViewHolder {

        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_catalogue, parent, false
        )

        return CatalogueViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CatalogueViewHolder,
        position: Int
    ) {
        val catalogue = catalogueList[position]

        val imageResId = holder.itemView.context.resources.getIdentifier(
            catalogue.imageName,
            "drawable",
            holder.itemView.context.packageName
        )

        if (imageResId != 0) {
            holder.imgPoster.setImageResource(imageResId)
        } else {
            holder.imgPoster.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.tvTitle.text = catalogue.title

        holder.tvInfo.text =
            "${catalogue.type} • ${catalogue.genre} • ${catalogue.releaseYear}"

        holder.tvDescription.text = catalogue.description

        holder.btnAdd.setOnClickListener {
            onAddClick(catalogue)
        }
    }

    override fun getItemCount(): Int = catalogueList.size

    fun setCatalogue(catalogue: List<Catalogue>) {
        catalogueList = catalogue
        notifyDataSetChanged()
    }
}
