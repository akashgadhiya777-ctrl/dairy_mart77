package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import com.google.firebase.firestore.FirebaseFirestore
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

class order_summary : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_summary)

        val totalprice=findViewById<TextView>(R.id.totalOderprice)

        val total=intent.getStringExtra("total")?:0

       totalprice.text="Total Price:₹$total"

        //odersumbary product title.price,imge show karavamate
        val title=intent.getStringExtra("title")
        val image=intent.getStringExtra("image")
        val price=intent.getStringExtra("price")

        val productTitle=findViewById<TextView>(R.id.prodcutTitle)
        val productPrice=findViewById<TextView>(R.id.productPrice)
        val productImage=findViewById<ImageView>(R.id.productImage)

        productTitle.text=title
        productPrice.text="₹$price"

        Glide.with(this)
            .load(image)
            .into(productImage)

        val placeOderBtn=findViewById<Button>(R.id.placeOderBtn)

        placeOderBtn.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Confirm Oder")
                .setMessage("Are you sure want to place this order?")
                .setPositiveButton("yes"){ _,_->
                    val intent= Intent(this, PaymentActitvity::class.java)

                    //data same che
                      intent.putExtra("title",title)
                      intent.putExtra("price",price)
                    intent.putExtra("image",image)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("No",null)
                .show()
        }



    }

}