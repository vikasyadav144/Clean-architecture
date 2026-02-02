package com.hexalogic.clean_architecture_example.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {


    fun getInstance(): Retrofit {

        return Retrofit.Builder().baseUrl("https://pixabay.com/")
            .addConverterFactory(GsonConverterFactory.create()).build()

    }


    fun apiService(): ApiService {
        return getInstance().create(ApiService::class.java)
    }

}