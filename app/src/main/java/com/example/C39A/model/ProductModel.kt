package com.example.C39A.model

data class ProductModel(
    var id: String = "",
    var productName: String = "",
    var price: Double = 0.0,
    var desc: String = "",
    var imageUrl: String? = "",
){
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "productName" to productName,
            "price" to price,
            "desc" to desc,
            "imageUrl" to imageUrl
        )
    }
}
