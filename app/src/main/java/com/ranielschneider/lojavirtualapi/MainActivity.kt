package com.ranielschneider.lojavirtualapi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.ranielschneider.lojavirtualapi.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import android.content.Intent
import android.view.View
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        buscarProdutos()

    }

    private fun buscarProdutos(){
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerProducts.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.getProducts()
                val adapter = ProductAdapter(response.products){ product ->
                    val intent = Intent(this@MainActivity, ProductDetailsActivity::class.java)
                    intent.putExtra("product_id", product.id)
                    intent.putExtra("product_title", product.title)
                    intent.putExtra("product_category", product.category)
                    intent.putExtra("product_price", product.price)
                    intent.putExtra("product_description", product.description)
                    intent.putExtra("product_thumbnail", product.thumbnail)
                    intent.putExtra("product_rating", product.rating)
                    intent.putExtra("product_stock", product.stock)
                    startActivity(intent)

                }
                binding.recyclerProducts.layoutManager = LinearLayoutManager(this@MainActivity)
                binding.recyclerProducts.adapter = adapter

                binding.progressBar.visibility = View.GONE
                binding.recyclerProducts.visibility = View.VISIBLE

            } catch (e: Exception){
                e.printStackTrace()
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}