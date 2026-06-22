package com.example.dairy_mart77

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import de.hdodenhof.circleimageview.CircleImageView
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class UserDetailsActivity : AppCompatActivity() {
   lateinit var imageView: CircleImageView
    @SuppressLint("MissingInflatedId")
  private val pickimage=registerForActivityResult(ActivityResultContracts.GetContent()) {
            uri->
        if (uri !==null){
            saveImage(uri)
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_user_details)

        val editBtn=findViewById<Button>(R.id.editbtn)
        //edit button form chane koolshe
        editBtn.setOnClickListener {
            startActivity(Intent(this, EditprofileActivity::class.java))
        }


        imageView=findViewById(R.id.userimage)
   loadImage()
        imageView.setOnClickListener {
         pickimage.launch("image/*")
     }
    }
    //img savemate
    private fun saveImage(url: Uri){
        val input: InputStream?=contentResolver.openInputStream(url)
        val file= File(filesDir,"profile.jpg")
       val output= FileOutputStream(file)

      input?.copyTo(output)
       input?.close()
       output?.close()

        val pref=getSharedPreferences("profile", Context.MODE_PRIVATE)
        pref.edit().putString("img",file.absolutePath).apply()
        loadImage()
    }
   @SuppressLint("SuspiciousIndentation")
   private fun loadImage(){
       val pref=getSharedPreferences("profile", Context.MODE_PRIVATE)
      val path=pref.getString("img",null)
        if (path!==null){
            val bitmap= BitmapFactory.decodeFile(path)
            imageView.setImageBitmap(bitmap)
        }
   }
}