package com.example.dairy_mart77

import Product


object CartManager {
    val cartItems=mutableListOf<Product>()
    fun addTocart(product: Product){
         cartItems.add(product)
    }
    fun removeproduct(product: Product){
     cartItems.remove(product)
    }
    fun getcart(): List<Product>{
        return cartItems
    }

    fun clearcart(){
        cartItems.clear()
    }
}