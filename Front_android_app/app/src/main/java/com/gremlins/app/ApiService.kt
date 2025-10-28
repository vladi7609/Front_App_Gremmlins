package com.gremlins.app

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("pedidos")
    fun obtenerPedidos(): Call<List<Pedido>>

    @POST("pedidos")
    fun crearPedido(@Body pedido: Pedido): Call<Void>
}
