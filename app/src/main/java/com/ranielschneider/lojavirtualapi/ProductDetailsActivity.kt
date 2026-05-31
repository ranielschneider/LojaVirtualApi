package com.ranielschneider.lojavirtualapi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.ranielschneider.lojavirtualapi.databinding.ActivityProductDetailsBinding

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("product_title")
        val category = intent.getStringExtra("product_category")
        val price = intent.getDoubleExtra("product_price", 0.0)
        val description = intent.getStringExtra("product_description")
        val thumbnail = intent.getStringExtra("product_thumbnail")
        val rating = intent.getDoubleExtra("product_rating", 0.0)
        val stock = intent.getIntExtra("product_stock", 0)


        binding.textProductDetailsName.text = title
        binding.textProductDetailsCategory.text = category
        binding.textProductDetailsPrice.text = "$$price"
        binding.textProductDetailsDescription.text = description
        binding.textProductDetailsRating.text = "Rating: $rating"
        binding.textProductDetailsStock.text = "Stock: $stock"

        Glide.with(this)
            .load(thumbnail)
            .into(binding.imageProductDetails)

        binding.buttonBack.setOnClickListener {
            finish()
        }
    }
}