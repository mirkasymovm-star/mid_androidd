package com.example.midterm.fragments

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.midterm.R
import android.widget.ImageView
import androidx.navigation.fragment.findNavController


class ProductDetailFragment : Fragment(R.layout.fragment_product_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val name = arguments?.getString("name")
        val price = arguments?.getInt("price")
        val description = arguments?.getString("description")
        val image = arguments?.getInt("image")


        view.findViewById<TextView>(R.id.nameText).text = name
        view.findViewById<TextView>(R.id.priceText).text = "$price$"
        view.findViewById<TextView>(R.id.descriptionText).text = description
        view.findViewById<ImageView>(R.id.detailImage).setImageResource(image!!)

    }
}