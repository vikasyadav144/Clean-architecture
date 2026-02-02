package com.hexalogic.clean_architecture_example.domain.useCases

import com.hexalogic.clean_architecture_example.data.repository.ImageRepositoryImp
import com.hexalogic.clean_architecture_example.domain.repository.ImagesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class GetImagesUseCase {

    private val repository: ImagesRepository by lazy { ImageRepositoryImp() }

    operator fun invoke(q: String) = flow {


        val response = repository.getImages(q)
        emit(response)

    }.catch {

        emit(Result.failure(it))
    }.flowOn(Dispatchers.IO)

}