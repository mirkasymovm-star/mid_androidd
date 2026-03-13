package com.example.midterm.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController
import com.example.midterm.R
import com.example.midterm.adapter.ProductAdapter
import com.example.midterm.model.Product

class ProductListFragment : Fragment(R.layout.fragment_product_list) {

    private val products = listOf(
        Product("Phone", 500, "Smartphone with good camera", R.drawable.phone),
        Product("Laptop", 1200, "Powerful laptop for work", R.drawable.laptop),
        Product("Headphones", 150, "Wireless headphones", R.drawable.headphones),
        Product("Keyboard", 80, "Mechanical keyboard", R.drawable.keyboard)
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        val adapter = ProductAdapter(products) { product ->

            val bundle = Bundle()

            bundle.putString("name", product.name)
            bundle.putInt("price", product.price)
            bundle.putString("description", product.description)
            bundle.putInt("image", product.image)

            findNavController().navigate(
                R.id.action_productListFragment_to_productDetailFragment,
                bundle
            )
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }
}