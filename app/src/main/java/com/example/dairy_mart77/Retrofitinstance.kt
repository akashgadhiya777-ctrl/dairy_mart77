package com.example.dairy_mart77

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Retrofitinstance{
    val api: productInterface by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(productInterface::class.java)

    }
}