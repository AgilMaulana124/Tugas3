package com.android.aaa3


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.android.aaa3.BakpiaProduct
import java.text.NumberFormat
import java.util.Locale


// 1. The Adapter takes the list of products and a click listener function
class ProductAdapter(
    private val products: List<BakpiaProduct>,
    private val onItemClicked: (BakpiaProduct) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    // Helper for formatting price into Rupiah (or your local currency)
    private val priceFormatter: NumberFormat = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    // 2. The ViewHolder holds the views for a single item
    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tv_item_name)
        val description: TextView = itemView.findViewById(R.id.tv_item_description)
        val price: TextView = itemView.findViewById(R.id.tv_item_price)
        val image: ImageView = itemView.findViewById(R.id.iv_product_thumbnail)

        fun bind(product: BakpiaProduct) {
            name.text = product.name
            description.text = product.description

            // Format price for display (e.g., Rp 45.000,00)
            price.text = priceFormatter.format(product.price)

            // Note: In a real app, you would use a library like Glide or Picasso
            // to load 'product.imageUrl' into the 'image' ImageView.
            // image.setImageResource(...) // Placeholder for now

            // Set the click listener on the entire item view
            itemView.setOnClickListener {
                onItemClicked(product)
            }
        }
    }

    // 3. Called when RecyclerView needs a new ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    // 4. Returns the total number of items in the list
    override fun getItemCount(): Int = products.size

    // 5. Called by RecyclerView to display the data at the specified position
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.bind(product)
    }
}