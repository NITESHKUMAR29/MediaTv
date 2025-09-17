package com.example.mediatv.uis

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.paging.LoadState
import androidx.paging.LoadStateAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mediatv.databinding.ItemFooterProgressBinding

class FooterPagerAdapter() : LoadStateAdapter<RecyclerView.ViewHolder>() {

    inner class FooterViewHolder(val binding: ItemFooterProgressBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, loadState: LoadState) {
        val footerViewHolder = holder as FooterViewHolder
        footerViewHolder.binding.apply {
            progressBar.isVisible = loadState is LoadState.Loading
        }

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        loadState: LoadState
    ): RecyclerView.ViewHolder {
        return FooterViewHolder(
            ItemFooterProgressBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }


}