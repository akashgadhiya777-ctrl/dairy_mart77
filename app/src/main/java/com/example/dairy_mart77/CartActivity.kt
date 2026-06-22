package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)

        val recyclerView=findViewById<RecyclerView>(R.id.cartRecycler)

        recyclerView.layoutManager= LinearLayoutManager(this)

        val adapter= productAdapter(CartManager.getcart().toMutableList())

        recyclerView.adapter=adapter

        //totalprice
      val totalprice=findViewById<TextView>(R.id.totalprice)
        var total=0
        for (product in CartManager.getcart()){
            println(product.randomPrice)
            total+=product.randomPrice
        }
        totalprice.text="Total:$total"



        val checkoutBtn=findViewById<Button>(R.id.checkoutBtn)
        checkoutBtn.setOnClickListener {
           val intent= Intent(this, order_summary::class.java)

            startActivity(intent)
        }
     val removeproduct=findViewById<Button>(R.id.Removeproductbtn)
      removeproduct.setOnClickListener {
          Toast.makeText(this,"Removeproduct", Toast.LENGTH_SHORT).show()

          CartManager.clearcart()
          recyclerView.adapter= productAdapter(CartManager.getcart().toMutableList())
          totalprice.text="Total:₹0"
      }
        //cart
        if (CartManager.getcart().isEmpty()){
            totalprice.text="your cart is Empty 🛒"
         checkoutBtn.visibility=View.GONE
         removeproduct.visibility= View.GONE
        }else{
            checkoutBtn.visibility= View.VISIBLE
            removeproduct.visibility= View.VISIBLE
        }
    }
}