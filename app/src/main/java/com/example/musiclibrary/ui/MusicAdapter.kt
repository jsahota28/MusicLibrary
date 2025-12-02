package com.example.musiclibrary.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.musiclibrary.data.Music
import com.example.musiclibrary.databinding.ItemMusicBinding

class MusicAdapter(private val listener: Listener) :
    ListAdapter<Music, MusicAdapter.VH>(DIFF) {

    interface Listener {
        fun onEdit(item: Music)
        fun onDelete(item: Music)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemMusicBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class VH(private val b: ItemMusicBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: Music) {
            b.txtTitle.text = item.title
            b.txtArtistAlbum.text = "${item.artist} — ${item.album}"
            b.txtYear.text = item.year?.toString() ?: "—"
            b.txtRating.text = item.rating?.toString() ?: "—"

            b.btnEdit.setOnClickListener { listener.onEdit(item) }
            b.btnDelete.setOnClickListener { listener.onDelete(item) }
        }
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Music>() {
            override fun areItemsTheSame(oldItem: Music, newItem: Music) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Music, newItem: Music) = oldItem == newItem
        }
    }
}
