package com.gremlins.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var recycler: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        recycler = findViewById(R.id.recyclerPedidos)
        recycler.layoutManager = LinearLayoutManager(this)
        cargarPedidos()
    }

    private fun cargarPedidos() {
        val call = RetrofitClient.instance.obtenerPedidos()
        call.enqueue(object: Callback<List<Pedido>> {
            override fun onResponse(call: Call<List<Pedido>>, response: Response<List<Pedido>>) {
                if (response.isSuccessful) {
                    val lista = response.body() ?: emptyList()
                    recycler.adapter = PedidoAdapter(lista)
                } else {
                    Toast.makeText(this@MainActivity, "Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<List<Pedido>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Fallo conexión: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
