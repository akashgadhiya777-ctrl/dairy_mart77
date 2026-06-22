package com.example.dairy_mart77

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SearchAdapeter(
    private val list: MutableList<String>): RecyclerView.Adapter<SearchAdapeter.ViewHolder>(){

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val txt=itemView.findViewById<TextView>(android.R.id.text1)
    }

    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): ViewHolder {
      val view= LayoutInflater.from(p0.context)
          .inflate(android.R.layout.simple_list_item_1,p0,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        p0: ViewHolder,
        p1: Int
    ) {
       p0.txt.text=list[p1]
    }

    override fun getItemCount(): Int {
      return  list.size
    }

}