package com.example.mediatv

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mediatv.databinding.ActivityMainBinding
import com.example.mediatv.uis.FooterPagerAdapter
import com.example.mediatv.uis.PopularVideoPagingAdapter
import com.example.mediatv.viewModels.VideoViewModels
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: VideoViewModels
    lateinit var adapter: PopularVideoPagingAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[VideoViewModels::class.java]

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)


        binding.apply {
            recyclerView.layoutManager= LinearLayoutManager(this@MainActivity)
            recyclerView.setHasFixedSize(true)
            adapter = PopularVideoPagingAdapter()
            recyclerView.adapter = adapter.withLoadStateHeaderAndFooter(header = FooterPagerAdapter(),footer = FooterPagerAdapter())
            viewModel.videos.observe(this@MainActivity) {

                adapter.submitData(lifecycle, it)


            }
        }

    }
}