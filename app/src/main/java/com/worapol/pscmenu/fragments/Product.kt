package com.worapol.pscmenu.models

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val imageResource: Int,
    val description: String = "",
    val isAvailable: Boolean = true
)