package com.example.dairy_mart77

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SplashActitity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_actitity)

    //splace screen ma loging aseh to direct main screen but jo noy loging screen ave she
         val sp=getSharedPreferences("UserData",MODE_PRIVATE)

        Handler(Looper.getMainLooper()).postDelayed({

            if (sp.getBoolean("isLoging",false)){
                startActivity(Intent(this, MainActivity::class.java))

            }else{
                startActivity(Intent(this, LogingActivity::class.java))

            }
            finish()
        },2000)
    }
}