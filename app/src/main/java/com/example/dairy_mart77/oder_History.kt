package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class oder_History : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_oder_history)

        val recyclerView=findViewById<RecyclerView>(R.id.oderRecyclerview)

        recyclerView.layoutManager= LinearLayoutManager(this)
        val db= OderDatabaseHelper(this)
        val oderList=db.getAlloders()
        recyclerView.adapter= productAdapter(oderList)

        val trackBtn=findViewById<Button>(R.id.btnTrackOder)

        trackBtn.setOnClickListener {
            startActivity(Intent(this, Oder_tracking::class.java))
        }
    }
}