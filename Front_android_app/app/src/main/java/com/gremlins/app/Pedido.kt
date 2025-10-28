package com.gremlins.app

data class Pedido(
    val id: Int = 0,
    val cliente: String = "",
    val producto: String = "",
    val cantidad: Int = 0,
    val estado: String = ""
)
