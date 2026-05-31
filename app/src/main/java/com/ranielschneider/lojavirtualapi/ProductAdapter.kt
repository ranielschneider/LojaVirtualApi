package com.ranielschneider.lojavirtualapi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ranielschneider.lojavirtualapi.databinding.ItemProductBinding
import com.bumptech.glide.Glide

class ProductAdapter (
    private val products: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>(){

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product){
            binding.textProductName.text = product.title
            binding.textProductCategory.text = product.category
            binding.textProductPrice.text = "${product.price}"
            binding.textProductDiscount.text = "${product.discountPercentage}% off"

            Glide.with(binding.root.context)
                .load(product.thumbnail)
                .into(binding.imageProduct)

            binding.root.setOnClickListener {
                onItemClick(product)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) : ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int){
        holder.bind(products[position])
    }

    override fun getItemCount() = products.size
}