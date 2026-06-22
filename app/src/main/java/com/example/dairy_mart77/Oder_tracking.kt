package com.example.dairy_mart77

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Oder_tracking : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_oder_tracking)
      val txtPlaced=findViewById<TextView>(R.id.txtPlaced)
      val txtpacked=findViewById<TextView>(R.id.txtPacked)
      val txtshipped=findViewById<TextView>(R.id.txtShipped)
      val txtDelivery=findViewById<TextView>(R.id.txtDelivery)
      val textDone=findViewById<TextView>(R.id.txtDone)

      //current status
      txtPlaced.setTextColor(Color.GREEN)
      txtpacked.setTextColor(Color.GRAY)
      txtshipped.setTextColor(Color.GRAY)
      txtDelivery.setTextColor(Color.GRAY)
      textDone.setTextColor(Color.GRAY)

    }
}