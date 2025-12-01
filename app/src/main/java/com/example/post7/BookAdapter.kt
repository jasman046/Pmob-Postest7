package com.example.post7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.post7.databinding.ItemBookBinding

class BookAdapter(
    private val list: List<Book>,
    private val onClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = list[position]
        holder.bind(book)
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.apply {
                tvDetailTitle.text = book.title ?: "No Title"
                tvDate.text = book.releaseDate ?: "No Date"

                Glide.with(itemView.context)
                    .load(book.cover)
                    .into(ivBookCover)

                root.setOnClickListener { onClick(book) }
            }
        }
    }
}