package com.jhonnie.semana12

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
class AdapterHolder(
    private val context: Context,
    private val dados: List<Lugar>
) : BaseAdapter() {
    private val layoutInflater = LayoutInflater.from(context)
    private class ViewHolder(view: View) {
        val imagem: ImageView = view.findViewById(R.id.item_imagem)
        val texto: TextView = view.findViewById(R.id.item_texto)
    }
    override fun getCount(): Int {
        return dados.size
    }
    override fun getItem(position: Int): Any {
        return dados[position]
    }
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder
        if (convertView == null) {
            view = layoutInflater.inflate(R.layout.item_lista, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }
        val item = dados[position]
        viewHolder.texto.text = item.nome
        viewHolder.imagem.setImageResource(item.imagem)

        return view
    }
}