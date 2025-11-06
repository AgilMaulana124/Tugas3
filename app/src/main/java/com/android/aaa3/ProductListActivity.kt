package com.android.aaa3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class ProductListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_products)

        // Mock Data - In a real app, this would come from a server (e.g., Firebase/API)
        val products = listOf(
            BakpiaProduct(1, "Bakpia Original", "Classic mung bean filling.", 35000.0, "url_original"),
            BakpiaProduct(2, "Bakpia Chocolate", "Sweet chocolate filling.", 40000.0, "url_chocolate"),
            BakpiaProduct(3, "Bakpia Keju", "Savory cheese filling.", 45000.0, "url_keju")
        )

        val adapter = ProductAdapter(products) { product ->
            // Handle item click to go to ProductDetailActivity
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT_ID", product.id)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}

