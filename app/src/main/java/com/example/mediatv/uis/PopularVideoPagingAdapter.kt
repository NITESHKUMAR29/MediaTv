package com.example.mediatv.uis

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions
import com.example.mediatv.R
import com.example.mediatv.databinding.ItemPopularVideoBinding
import com.example.mediatv.models.Video

class PopularVideoPagingAdapter() : PagingDataAdapter<Video, RecyclerView.ViewHolder>(Video) {
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val popularVideoViewHolder = holder as PopularVideoViewHolder
        val video = getItem(position)

        popularVideoViewHolder.binding.apply {

            Glide.with(popularVideoViewHolder.itemView.context)
                .load(video?.image)
                .thumbnail(
                    Glide.with(popularVideoViewHolder.itemView.context)
                        .load(video?.image)
                        .apply(RequestOptions().override(100))
                )
                 .thumbnail(0.1f)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(previewImage)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return PopularVideoViewHolder(
            ItemPopularVideoBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    inner class PopularVideoViewHolder(val binding: ItemPopularVideoBinding) :
        RecyclerView.ViewHolder(binding.root)


}