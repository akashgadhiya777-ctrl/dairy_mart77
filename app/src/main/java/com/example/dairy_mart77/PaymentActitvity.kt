package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PaymentActitvity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment_actitvity)
        val continusesBtn=findViewById<Button>(R.id.continuesBtn)
          val payamentGroup=findViewById<RadioGroup>(R.id.paymentGroup)
        continusesBtn.setOnClickListener {
            val selectedId=payamentGroup.checkedRadioButtonId
            if (selectedId == -1){
                Toast.makeText(this,"Please Select Payment Method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val paymentMethod=findViewById<android.widget.RadioButton>(selectedId)
                .text.toString()

           val intent= Intent(this, Address::class.java)
            intent.putExtra("title",getIntent().getStringExtra("title"))
            intent.putExtra("price",getIntent().getStringExtra("price"))
            intent.putExtra("image",getIntent().getStringExtra("image"))

            intent.putExtra("paymentMethod",paymentMethod)
            startActivity(intent)

        }
    }
}