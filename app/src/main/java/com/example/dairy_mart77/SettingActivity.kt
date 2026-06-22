package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SettingActivity : AppCompatActivity() {
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_setting)

        val darkSwitch=findViewById<Switch>(R.id.switchDarkMode)
        val sharePreferences=getSharedPreferences("Settings",MODE_PRIVATE)

        val isDark=sharePreferences.getBoolean("darkMode",false)
         darkSwitch.isChecked=isDark
           if (isDark){
               AppCompatDelegate.setDefaultNightMode(
                   AppCompatDelegate.MODE_NIGHT_YES)
           }else{
               AppCompatDelegate.setDefaultNightMode(
                   AppCompatDelegate.MODE_NIGHT_NO
               )
           }

        darkSwitch.setOnCheckedChangeListener { _,isChecked ->
            val editor=sharePreferences.edit()
            editor.putBoolean("darkMode",isChecked)
            editor.apply()
              if (isChecked){
                  AppCompatDelegate.setDefaultNightMode(
                      AppCompatDelegate.MODE_NIGHT_YES
                  )
              }else{
                  AppCompatDelegate.setDefaultNightMode(
                      AppCompatDelegate.MODE_NIGHT_NO
                  )
              }
        }
       //share  button
        val btnShare=findViewById<Button>(R.id.btnShare)

        btnShare.setOnClickListener {
            val intent= Intent(Intent.ACTION_SEND)
              intent.type="type/plain"
            intent.putExtra(
                Intent.EXTRA_TEXT,
                "Dowload My Dairy Mart App"
            )
          startActivity(Intent.createChooser(intent,"Share App"))
        }
        //Rate App Button
        val btnRate=findViewById<Button>(R.id.btnRate)

        btnRate.setOnClickListener {
            Toast.makeText(this,"Thanks for Rating 🌟🌟🌟🌟", Toast.LENGTH_SHORT).show()
        }
      val btnAbout=findViewById<Button>(R.id.btnAbout)
        btnAbout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("About Dairy Mart")
                .setMessage("Dairy Mart\n\n"+
                        "Version:1.0\n\n"+
                "Developer:Akash Patel\n\n"+
                "Online Dairy Shopping App\n\n")
                .setPositiveButton("OK",null)
                .show()
        }
    }
}