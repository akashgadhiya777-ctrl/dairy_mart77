package com.example.dairy_mart77

import Product
import ProductResponse
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Response
import retrofit2.Callback
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView


class
MainActivity : AppCompatActivity() {
    lateinit var recyclerview: RecyclerView
    lateinit var searchView: SearchView
    lateinit var adapter: productAdapter

    //2button top che te
    lateinit var allBtn: Button
    lateinit var mensBtn: Button
   //toolbar
    lateinit var toolbar: Toolbar
      //search productLsit2
     var productList2=listOf<Product>()
     @SuppressLint("MissingInflatedId", "SuspiciousIndentation")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        recyclerview = findViewById(R.id.recyclerview2)
        recyclerview.layoutManager = GridLayoutManager(this,2)

         mensBtn=findViewById(R.id.menubtn)
     //nevigistion

         val navigationView=findViewById<NavigationView>(R.id.navigationView2)
         //button
         val drawkaLayout=findViewById<DrawerLayout>(R.id.drawerlayout)

       //= togle sidedler
           toolbar=findViewById(R.id.toolbar)
           setSupportActionBar(toolbar)
         val toggle= ActionBarDrawerToggle(
             this,drawkaLayout,
             toolbar,
             R.string.open,
             R.string.Close)
            drawkaLayout.addDrawerListener(toggle)
          toggle.syncState()

         navigationView.setNavigationItemSelectedListener {

             when(it.itemId){
                 R.id.Home2->{
                     Toast.makeText(this,"HomeClicked", Toast.LENGTH_SHORT
                     ).show()
                 }
                R.id.Profile2->{
                    startActivity(Intent(this, UserDetailsActivity::class.java))
                    Toast.makeText(this,"Profile", Toast.LENGTH_SHORT).show()
                }

                 //wishlist click open page hart product dekahgada mate
                  R.id.wishlist ->{
                   startActivity(Intent(this, WishlistActivity::class.java))
               }

               R.id.Recentsearches->{
                   startActivity(Intent(this, RecentSearchActivty::class.java))
                   Toast.makeText(this,"Recent search clicked", Toast.LENGTH_SHORT
                   ).show()
               }
               R.id.oderHistory->{
                   startActivity(Intent(this, oder_History::class.java))
               }
               R.id.nav_setting->{
                   startActivity(Intent(this, SettingActivity::class.java))
               }
             }
             drawkaLayout.closeDrawers()
              true
         }

        searchView=findViewById(R.id.searchBox)


         //bottomNavagition
          val bottomNab=findViewById<BottomNavigationView>(R.id.bttomNav)

         val cartstore=findViewById<TextView>(R.id.cartstore)
          cartstore.setOnClickListener {
              val intent= Intent(this, CartActivity::class.java)
              Toast.makeText(this,"Cart", Toast.LENGTH_SHORT).show()
              startActivity(intent)
          }

         bottomNab.setOnItemSelectedListener { item->
             when(item.itemId){
                 R.id.home->{
                     Toast.makeText(this,"Home", Toast.LENGTH_SHORT).show()
                 true
                 }

               R.id.profile->{
                   startActivity(Intent(this, ProfileActivity::class.java)
                   )
                   Toast.makeText(this,"profile", Toast.LENGTH_SHORT).show()
                   true
               }
               R.id.oderstore->{
                   startActivity(Intent(this, oder_History::class.java))
                   Toast.makeText(this,"WatchOder", Toast.LENGTH_SHORT).show()
                 true
               }
                else -> false
             }

         }


        Retrofitinstance.api.getsanks()
            .enqueue(object : Callback<ProductResponse> {
                override fun onResponse(
                    p0: Call<ProductResponse?>,
                    p1: Response<ProductResponse?>
                ) {
                    //searchview
                    productList2=p1.body()?.products?:emptyList()

                    val filteredList = mutableListOf<Product>()

                    for(product in productList2){

                        if(
                            !product.title.contains("Apple", true) &&
                            !product.title.contains("Beef", true) &&
                            !product.title.contains("Cat", true)
                        ){
                            filteredList.add(product)
                        }
                    }
                    recyclerview.adapter= productAdapter(filteredList)

                    //mens button clikc product show
                    mensBtn.setOnClickListener {
                        val filteredList=productList2.filter {
                            it.title.contains(
                                "Food",true
                            )}
                        adapter= productAdapter(filteredList.toMutableList())
                        recyclerview.adapter=adapter
                    }

                }

                override fun onFailure(p0: Call<ProductResponse?>, p1: Throwable) {
                    p1.printStackTrace()
                }
            })

             //search view
           searchView.setOnQueryTextListener(
               object : SearchView.OnQueryTextListener{
                   override fun onQueryTextSubmit(p0: String?): Boolean {
                     if (!p0.isNullOrEmpty()){
                         SearchHistory.addSearch(p0)
                     }

                     return true
                   }

                   override fun onQueryTextChange(p0: String?): Boolean {
                       val searchList=productList2.filter {
                           it.title.contains(p0?:"",true)
                       }
                     adapter= productAdapter(searchList.toMutableList())
                       recyclerview.adapter=adapter
                       return true
                   }

               })
         //cartcount circle
         val cartCount=findViewById<TextView>(R.id.cartCount)
         cartCount.text= CartManager.getcart().size.toString()

    }

}