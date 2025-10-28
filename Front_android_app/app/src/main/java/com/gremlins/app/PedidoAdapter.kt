package com.gremlins.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PedidoAdapter(private val items: List<Pedido>) : RecyclerView.Adapter<PedidoAdapter.VH>() {
    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvCliente: TextView = view.findViewById(R.id.tvCliente)
        val tvProducto: TextView = view.findViewById(R.id.tvProducto)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_pedido, parent, false)
        return VH(v)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = items[position]
        holder.tvCliente.text = p.cliente
        holder.tvProducto.text = p.producto
    }
    override fun getItemCount(): Int = items.size
}
