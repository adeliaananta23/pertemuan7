package com.adel.pertemuan7

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.adel.pertemuan7.databinding.DetailActivityBinding


class DetailActivity : AppCompatActivity() {

    private lateinit var binding: DetailActivityBinding

    private val image = listOf(
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/1.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/2.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/3.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/4.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/5.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/6.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/7.png",
        "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/covers/8.png"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DetailActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val position = intent.getIntExtra("position", 0)
        val pages = intent.getIntExtra("pages", 0)
        val imageUrl = image[position % image.size]

        Glide.with(this)
            .load(imageUrl)
            .into(binding.imageView)

        binding.txtDetailTitle.text = title
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.tvDetailPages.text = "Pages: $pages"
    }
}