package com.ranielschneider.lojavirtualapi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.ranielschneider.lojavirtualapi.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        buscarProdutos()

    }

    private fun buscarProdutos(){
        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.getProducts()
                val adapter = ProductAdapter(response.products){ product ->

                }
                binding.recyclerProducts.layoutManager = LinearLayoutManager(this@MainActivity)
                binding.recyclerProducts.adapter = adapter
            } catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}