package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.firestore.FirebaseFirestore

class Address : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_address)
        val savbeBtn=findViewById<Button>(R.id.saveAddressBtn)
        val nameET=findViewById<EditText>(R.id.nameEt)
        val moblineET=findViewById<EditText>(R.id.MobliEt)
        val addressEt=findViewById<EditText>(R.id.addressEt)
        val cityEt=findViewById<EditText>(R.id.cityEt)
        val pindcodeEt=findViewById<EditText>(R.id.pincodeEt)
          val paymentMethod="UPI"
        savbeBtn.setOnClickListener {
            //data firabase
           val payementMothod=intent.getStringExtra("paymentMethod")

            val db= FirebaseFirestore.getInstance()
            val order=hashMapOf(
                "title" to intent.getStringExtra("title"),
                "price" to intent.getStringExtra("price"),
                "image" to intent.getStringExtra("image"),

                "customerName" to nameET.text.toString(),
                "moblie" to moblineET.text.toString(),
                "address" to addressEt.text.toString(),
                 "city" to pindcodeEt.text.toString(),
                 "pincode" to cityEt.text.toString(),
                "payementStatus" to  payementMothod,
                "status" to "Panding"


            )
            db.collection("orders")
                .add(order)
                .addOnSuccessListener {
                    Toast.makeText(this,"Oder Saved", Toast.LENGTH_SHORT).show()
                    val intent=Intent(this, Oder_Sucess::class.java)
                    startActivity(intent)
                finish()
                }
                .addOnFailureListener {
                    android.widget.Toast.makeText(this,"Oder Save Failde", android.widget.Toast.LENGTH_SHORT).show()
                }
            val intent= Intent(this, Oder_Sucess::class.java)
            intent.putExtra("title",getIntent().getStringExtra("title"))
            intent.putExtra("price",getIntent().getStringExtra("price"))
            intent.putExtra("image",getIntent().getStringExtra("image"))
            startActivity(intent)
        }
    }
}