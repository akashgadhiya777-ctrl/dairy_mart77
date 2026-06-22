package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import de.hdodenhof.circleimageview.CircleImageView

class ProfileActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        val logout=findViewById<Button>(R.id.btnLogout)

      logout.setOnClickListener {
          val sp=getSharedPreferences("UserData",MODE_PRIVATE)
          sp.edit().clear().apply()

          val intent= Intent(this, LogingActivity::class.java)
          intent.flags= Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
          startActivity(intent)
          finish()
      }

        //img chaneg

        val image=findViewById<CircleImageView>(R.id.userimage)
        val pref=getSharedPreferences("profile",MODE_PRIVATE)
        val path=pref.getString("img",null)
        if (path!==null){
            image.setImageBitmap(BitmapFactory.decodeFile(path))


//getstring editprofile ma thi che
            val sharedPreferences=getSharedPreferences("UserProfile",MODE_PRIVATE)

            val name=sharedPreferences.getString("name","Akash Patel")
            val email=sharedPreferences.getString("email","No Email")
            val moblie=sharedPreferences.getString("moblie","No Moblie")
            val address=sharedPreferences.getString("address","No Address")

            findViewById<TextView>(R.id.txtName).text=name
            findViewById<TextView>(R.id.txtEmail).text=email
            findViewById<TextView>(R.id.txtMoblie).text=moblie
            findViewById<TextView>(R.id.txtAddress).text=address
        }
    }
}