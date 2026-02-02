package com.hexalogic.clean_architecture_example.data.remote

import com.hexalogic.clean_architecture_example.data.model.PixabayResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {


    // https://pixabay.com/api/?key=54418160-5ade29a7b52bbfaa5332c02bf

    @GET("api/")
    suspend fun getImages(
        @Query("key") key: String = "54418160-5ade29a7b52bbfaa5332c02bf", @Query("q") q: String
    ): PixabayResponse


}