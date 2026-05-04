package com.example.lab9rmp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lab9rmp.databinding.CatItemBinding
import com.example.lab9rmp.model.Cat
import com.squareup.picasso.Picasso

class CatAdapter(private var cats: List<Cat>) : RecyclerView.Adapter<CatAdapter.CatViewHolder>() {

    class CatViewHolder(val binding: CatItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatViewHolder {
        val binding = CatItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CatViewHolder, position: Int) {
        val cat = cats[position]
        Picasso.get()
            .load(cat.url)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.binding.catImage)
    }

    override fun getItemCount(): Int = cats.size

    fun updateCats(newCats: List<Cat>) {
        cats = newCats
        notifyDataSetChanged()
    }
}
