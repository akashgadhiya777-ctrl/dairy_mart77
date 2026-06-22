package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditprofileActivity : AppCompatActivity() {
    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_editprofile)
        val name=findViewById<EditText>(R.id.etName)
        val email=findViewById<EditText>(R.id.etEmail)
        val mobline=findViewById<EditText>(R.id.etphone)
        val address=findViewById<EditText>(R.id.etAddress)

        val saveBtn=findViewById<Button>(R.id.savebutton)

        saveBtn.setOnClickListener {
            val sharedPreferences=getSharedPreferences("UserProfile",MODE_PRIVATE)

          val editor=sharedPreferences.edit()

            editor.putString("name",name.text.toString())
            editor.putString("email",email.text.toString())
            editor.putString("moblie",mobline.text.toString())
            editor.putString("address",address.text.toString())
            editor.apply()

            Toast.makeText(this,"User save", Toast.LENGTH_SHORT).show()
          finish()
        }
    }
}