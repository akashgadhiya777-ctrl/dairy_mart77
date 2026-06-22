package com.example.dairy_mart77

import Dimensions
import Meta
import Product
import Review
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class OderDatabaseHelper(context: Context): SQLiteOpenHelper(context,"OderDB",null,1) {
    override fun onCreate(p0: SQLiteDatabase?) {
//local data base banaviyo che
        p0?.execSQL(
            """ 
              CREATE TABLE oder(
                 id INTEGER PRIMARY KEY AUTOINCREMENT,
                  title TEXT,
                  price TEXT,
                  image TEXT
              )  
            """
        )
    }

    override fun onUpgrade(
        p0: SQLiteDatabase?,
        p1: Int,
        p2: Int
    ) {
       p0?.execSQL("DROP TABLE IF EXISTS oder")
       onCreate(p0)
    }
    fun insertOder(title: String,price: String,image: String): Boolean{
        val db=this.writableDatabase

       val values= ContentValues()
        values.put("title",title)
        values.put("price",price)
        values.put("image",image)

        val result=db.insert("oder",null,values)
        db.close()
        return result != -1L
    }
    //All oder Read (vachi shakay tena mate)
    fun  getAlloders(): MutableList<Product>{

         val orderList=mutableListOf<Product>()
        val db=this.readableDatabase
        val  curcor=db.rawQuery("SELECT*FROM oder",null)

         if (curcor.moveToFirst()){
             do {
                 val title=curcor.getString(1)
                 val price=curcor.getString(2)
                 val image=curcor.getString(3)

                 val product = Product(
                     availabilityStatus = "",
                     category = "",
                     description = "",
                     dimensions = Dimensions(0.0, 0.0, 0.0),
                     discountPercentage = 0.0,
                     id = 0,
                     images = emptyList(),
                     meta = Meta("", "", "",""),
                     minimumOrderQuantity = 1,
                     rating = 0.0,
                     returnPolicy = "",
                     reviews = emptyList<Review>(),
                     shippingInformation = "",
                     sku = "",
                     stock = 0,
                     tags = emptyList(),
                     thumbnail = image,
                     title = title,
                     warrantyInformation = "",
                     weight = 0,
                     price = price.toDoubleOrNull() ?: 0.0
                 )
                 orderList.add(product)


             } while (curcor.moveToNext())
         }
        curcor.close()
        db.close()
        return orderList
    }
    //detele product function
    fun deleteOder(title: String): Boolean{
        val db=this.writableDatabase

        val result=db.delete(
            "oder",
            "title=?",
            arrayOf(title)
        )
        db.close()
        return  result>0
    }
}