package com.example.myapplication

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.myapplication.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val post = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("post", Post::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("post")
        }

        if (post != null) {
            binding.tvPostTitle.text = post.title
            binding.tvPostCompleted.text = "Completed: ${post.completed}"
        }

        binding.tvName.text = "Nama: Kevin Erdianto Simon"
        binding.tvNim.text = "NIM: 2702223683"
    }
}