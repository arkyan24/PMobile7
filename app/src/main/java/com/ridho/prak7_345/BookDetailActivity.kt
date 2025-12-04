package com.ridho.prak7_345

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.ridho.prak7_345.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Book Detail"

        val book = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_BOOK", Book::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_BOOK")
        }

        book?.let {
            Glide.with(this).load(it.cover).into(binding.imgCoverDetail)
            binding.txtTitleDetail.text = it.title
            binding.txtOriginalDetail.text = "Original: ${it.originalTitle}"
            binding.txtReleaseDetail.text = "Released: ${it.releaseDate}"
            binding.txtPagesDetail.text = "${it.pages} Pages"
            binding.txtDescDetail.text = it.description
        }
    }
}