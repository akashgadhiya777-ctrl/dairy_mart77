package com.example.dairy_mart77

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Oder_Sucess : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_oder_sucess)

        val homeBtn=findViewById<Button>(R.id.homebtn)
        homeBtn.setOnClickListener {
            CartManager.clearcart()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        //get the method of address mathi kari che
       val title=intent.getStringExtra("title")?:""
        val price=intent.getStringExtra("price")?:""
        val image=intent.getStringExtra("image")?:""
        val db= OderDatabaseHelper(this)
        val result=db.insertOder(title,price,image)
        Toast.makeText(this,"saved=$result", Toast.LENGTH_SHORT).show()

    }
}