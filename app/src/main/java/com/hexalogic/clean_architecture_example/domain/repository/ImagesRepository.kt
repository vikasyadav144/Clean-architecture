package com.hexalogic.clean_architecture_example.domain.repository

import com.hexalogic.clean_architecture_example.domain.model.DomainModel

interface ImagesRepository {

    // ye Instruction hai isko data layer follow karega

    suspend fun getImages(q: String): Result<List<DomainModel>>

}