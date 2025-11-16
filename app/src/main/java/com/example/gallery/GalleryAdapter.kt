package com.example.gallery

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class GalleryAdapter(
    private val images: List<Int>
) : RecyclerView.Adapter<GalleryAdapter.ImageViewHolder>() {

    // Callback enviado desde el fragment/activity
    lateinit var onLongClick: (View, Int) -> Unit

    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imageItem)

        fun bind(position: Int, onLongClick: (View, Int) -> Unit) = with(itemView) {

            setOnLongClickListener {
                onLongClick(itemView, position)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_gallery_image, parent, false)

        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        holder.imageView.setImageResource(images[position])
        holder.bind(position, onLongClick)
    }

    override fun getItemCount(): Int = images.size
}
