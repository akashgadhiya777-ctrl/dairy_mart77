package com.example.dairy_mart77
import ProductResponse
import retrofit2.Call
import retrofit2.http.GET

interface productInterface {
    @GET("products/category/groceries")
    fun getsanks(): Call<ProductResponse>
}