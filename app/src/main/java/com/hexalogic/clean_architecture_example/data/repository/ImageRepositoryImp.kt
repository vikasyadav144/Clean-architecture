package com.hexalogic.clean_architecture_example.data.repository

import com.hexalogic.clean_architecture_example.data.remote.RetrofitInstance
import com.hexalogic.clean_architecture_example.domain.model.DomainModel
import com.hexalogic.clean_architecture_example.domain.repository.ImagesRepository

class ImageRepositoryImp : ImagesRepository {

    private val apiService by lazy { RetrofitInstance.apiService() }

    override suspend fun getImages(q: String): Result<List<DomainModel>> {
        return try {

            val result = apiService.getImages(q = q)

            val listOfDomainModel = result.hits.map { DomainModel(it.largeImageURL) }

            Result.success(listOfDomainModel)


        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}