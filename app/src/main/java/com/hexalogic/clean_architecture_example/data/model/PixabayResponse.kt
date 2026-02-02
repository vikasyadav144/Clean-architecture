package com.hexalogic.clean_architecture_example.data.model

data class PixabayResponse(
    val hits: List<Hit>, val total: Int, val totalHits: Int
)