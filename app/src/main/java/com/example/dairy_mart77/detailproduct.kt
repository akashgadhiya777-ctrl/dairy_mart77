package com.example.dairy_mart77

import Dimensions
import Meta
import Product
import Review
import android.R.attr.category
import android.R.attr.description
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import kotlin.String

class detailproduct : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailproduct)

        val image=findViewById<ImageView>(R.id.detailImage)
       val  title=findViewById<TextView>(R.id.detailTitle)
        val price=findViewById<TextView>(R.id.detailprice)

        val procductTitle=intent.getStringExtra("title")
        val productImge=intent.getStringExtra("image")
        val productprice=intent.getStringExtra("price")

        title.text=procductTitle
        price.text=productprice

        Glide.with(this)
            .load(productImge)
            .into(image)

    //addto cart
        val addToCartBtn = findViewById<Button>(R.id.addtocartbtn)

        val btnbuy=findViewById<Button>(R.id.BuyNowbtn)

        btnbuy.setOnClickListener {
            val intent= Intent(this, order_summary::class.java)
            //oder summry product img title show karava mate
            intent.putExtra("title",procductTitle)
            intent.putExtra("image",productImge)
            intent.putExtra("price",productprice)
            startActivity(intent)
        }



        addToCartBtn.setOnClickListener {

            val product = Product(
                availabilityStatus = "",
                category = "",
                description = "",
                dimensions = Dimensions(0.0, 0.0, 0.0),
                discountPercentage = 0.0,
                id = 0,
                images = emptyList(),
                meta = Meta("", "", "",""),
                minimumOrderQuantity = 1,
                rating = 0.0,
                returnPolicy = "",
                reviews = emptyList<Review>(),
                shippingInformation = "",
                sku = "",
                stock = 0,
                tags = emptyList(),
                thumbnail = productImge ?: "",
                title = procductTitle ?: "",
                warrantyInformation = "",
                weight = 0,
                price = productprice?.toDoubleOrNull()?:0.0,
                randomPrice = productprice?.toIntOrNull()?:0
            )

            CartManager.addTocart(product)
            Toast.makeText(this, "Added to Cart", Toast.LENGTH_SHORT).show()
            Toast.makeText(this,"Cartsize=${CartManager.getcart().size}", Toast.LENGTH_LONG).show()
            finish()
        }

        //-+ button
     val plusBtn=findViewById<Button>(R.id.plusBtn)
        val minusBtn=findViewById<Button>(R.id.minusBtn)
        val qtyText=findViewById<TextView>(R.id.qtyText)

        var quantity=1
       plusBtn.setOnClickListener {
           quantity++
           qtyText.text=quantity.toString()
       }
     minusBtn.setOnClickListener {
         if (quantity>1){
             quantity--
             qtyText.text=quantity.toString()
         }
     }
    }
}