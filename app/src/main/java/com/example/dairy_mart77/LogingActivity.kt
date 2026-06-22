package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LogingActivity : AppCompatActivity() {
    lateinit var loginbtn: Button
    @SuppressLint("MissingInflatedId", "SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_loging)
        loginbtn=findViewById(R.id.loginbtn)

        val signupTxt=findViewById<TextView>(R.id.signupTxt)
        signupTxt.setOnClickListener {
            startActivity(
                Intent(this, signup::class.java)
            )
        }


        loginbtn.setOnClickListener {
            //loging thay pachi fari screen no ave tena mate code
            val sp=getSharedPreferences("UserData",MODE_PRIVATE)
            val editor=sp.edit()
                editor.putBoolean("isLogin",true)
            editor.apply()
            startActivity(
                Intent(this, MainActivity::class.java)
            )
            finish()
        }

    }
}