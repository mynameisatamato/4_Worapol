package com.worapol.pscmenu.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.worapol.pscmenu.R
import com.worapol.pscmenu.adapters.ProductAdapter
import com.worapol.pscmenu.models.Product

class HomeFragment : Fragment() {

    private lateinit var recyclerViewProducts: RecyclerView
    private lateinit var productAdapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        recyclerViewProducts = view.findViewById(R.id.recyclerViewProducts)

        setupRecyclerView()
        loadProducts()

        return view
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(emptyList()) { product ->
            onProductClick(product)
        }

        recyclerViewProducts.apply {
            adapter = productAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

    private fun loadProducts() {
        val sampleProducts = listOf(
            Product("1", "มะพร้าว", 20.0, R.drawable.product01),
            Product("2", "โยเกิร์ต", 20.0, R.drawable.product02),
            Product("3", "โคล่า", 20.0, R.drawable.product03),
            Product("4", "สตอเบอร์รี่", 20.0, R.drawable.product04),
            Product("5", "โกโก้", 20.0, R.drawable.product05),
            Product("6", "นมสด", 20.0, R.drawable.product06),
            Product("7", "ชาเขียว", 20.0, R.drawable.product07),
            Product("8", "ชาไทย", 20.0, R.drawable.product08),
            Product("9", "แคนตาลูป", 20.0, R.drawable.product09, isAvailable = false),
            Product("10", "เผือก", 20.0, R.drawable.product10)
        )

        productAdapter.updateProducts(sampleProducts)
    }

    private fun onProductClick(product: Product) {
        if (!product.isAvailable) {
            Toast.makeText(requireContext(),
                "${product.name} ขณะนี้ไม่พร้อมให้บริการ",
                Toast.LENGTH_SHORT).show()
            return
        }

        // นำทางไปหน้ารายละเอียดสินค้า
        val detailFragment = ProductDetailFragment.newInstance(
            productId = product.id,
            productName = product.name,
            productPrice = product.price,
            productImageRes = product.imageResource
        )

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, detailFragment)
            .addToBackStack(null)
            .commit()
    }
}