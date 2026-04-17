package com.example.dicodingevent.ui.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.dicodingevent.data.database.FavoriteEvent
import com.example.dicodingevent.databinding.ItemFavoriteBinding
import com.example.dicodingevent.ui.activity.DetailEventActivity
import com.example.dicodingevent.ui.adapter.FavoriteAdapter.MyViewHolder
import com.example.dicodingevent.ui.viewmodel.DetailEventViewModel

class FavoriteAdapter : ListAdapter<FavoriteEvent, MyViewHolder> (DIFF_CALLBACK) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        val binding = ItemFavoriteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val event = getItem(position)
        holder.bind(event)

//        event click
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailEventActivity::class.java)
            intent.putExtra(DetailEventViewModel.EVENT_ID, event.id)
            holder.itemView.context.startActivity(intent)
        }
    }

    class MyViewHolder(val binding : ItemFavoriteBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(event: FavoriteEvent) {
            binding.tvEventName.text = event.name
            Glide.with(binding.root.context)
                .load(event.mediaCover)
                .into(binding.ivImgEvent)
        }

    }

    companion object {

        val DIFF_CALLBACK = object  : DiffUtil.ItemCallback<FavoriteEvent> () {

            override fun areContentsTheSame(
                oldItem: FavoriteEvent,
                newItem: FavoriteEvent
            ): Boolean {
                return oldItem == newItem
            }

            override fun areItemsTheSame(oldItem: FavoriteEvent, newItem: FavoriteEvent): Boolean {
                return oldItem == newItem
            }
        }
    }

}