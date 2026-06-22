package com.example.dairy_mart77

import Product

object WishlistManager {
    private val wishlist=mutableListOf<Product>()

    fun add(product: Product){
        if (!wishlist.contains(product)){
            wishlist.add(product)
        }
    }

    fun remove(product: Product){
        wishlist.remove(product)
    }

    fun getWishList(): List<Product>{
        return wishlist
    }
    fun isFavorite(product: Product): Boolean{
        return wishlist.contains(product)
    }

}