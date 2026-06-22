package com.example.dairy_mart77

import Product
import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class productAdapter(private val list: MutableList<Product>): RecyclerView.Adapter<productAdapter.MyViweHolder>(){
    class MyViweHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val image=itemView.findViewById<ImageView>(R.id.productimage3)
        val title=itemView.findViewById<TextView>(R.id.productTitle3)
        val price=itemView.findViewById<TextView>(R.id.productPrice3)
        val favoriteBtn=itemView.findViewById<ImageView>(R.id.favoriteBtn)

   }
    @SuppressLint("SuspiciousIndentation")
    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): MyViweHolder {
       val view= LayoutInflater.from(p0.context)
           .inflate(R.layout.dairy_item,p0,false)
         return MyViweHolder(view)

    }

    override fun onBindViewHolder(
        p0: MyViweHolder,
        p1: Int
    ) {

        val item=list[p1]
        p0.title.text=item?.title
  //redome price set
        //fix add rahe tane mate code
        if (item.randomPrice==0){
            item.randomPrice=(100..1000).random()
        }
        p0.price.text="${item.randomPrice}"

        Glide.with(p0.image.context)
            .load(item?.thumbnail)
            .into(p0.image)


        p0.itemView.setOnClickListener {
            val intent= Intent(p0.itemView.context, detailproduct::class.java)
            intent.putExtra("title",item?.title)
            intent.putExtra("image",item?.thumbnail)
            intent.putExtra("price","${item.randomPrice.toString()}")
            p0.itemView.context.startActivity(intent)
        }
        //removeproduct
        p0.itemView.findViewById<TextView>(R.id.Removebtn).setOnClickListener {
            val db= OderDatabaseHelper(p0.itemView.context)
            if (db.deleteOder(item.title)){
                notifyItemRemoved(p0.adapterPosition)
                notifyItemRangeChanged(p0.adapterPosition,list.size)
                Toast.makeText(p0.itemView.context,"oder Deletd", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(p0.itemView.context,"Delete Failed", Toast.LENGTH_SHORT).show()
            }
        }
        //WishList Hart 💜
        if (WishlistManager.isFavorite(item)){
            p0.favoriteBtn.setImageResource(R.drawable.baseline_favorite_24)
        }else{
            p0.favoriteBtn.setImageResource(R.drawable.baseline_favorite_border_24)
        }
        p0.favoriteBtn.setOnClickListener {
            if (WishlistManager.isFavorite(item)){
                WishlistManager.remove(item)
                p0.favoriteBtn.setImageResource(R.drawable.baseline_favorite_border_24)
                p0.favoriteBtn.setColorFilter(android.graphics.Color.BLACK)
                Toast.makeText(p0.itemView.context,"Removed from WishList", Toast.LENGTH_SHORT).show()
            }else{
                WishlistManager.add(item)
                p0.favoriteBtn.setImageResource(R.drawable.baseline_favorite_24)
                p0.favoriteBtn.setColorFilter(android.graphics.Color.RED)
                Toast.makeText(p0.itemView.context,"Added to WishList", Toast.LENGTH_SHORT).show()
            }
        }

        //deleteBtn button
       p0.itemView.findViewById<TextView>(R.id.Removebtn).setOnClickListener {
           val db= OderDatabaseHelper(p0.itemView.context)
           if (db.deleteOder(item.title)){
             list.removeAt(p0.adapterPosition)
               notifyDataSetChanged()
               notifyItemRemoved(p0.adapterPosition)
               notifyItemRangeChanged(p0.adapterPosition,list.size)
               Toast.makeText(p0.itemView.context,"Oder product deleted", Toast.LENGTH_SHORT).show()
              }else{
               Toast.makeText(p0.itemView.context,"Delete Failed", Toast.LENGTH_SHORT).show()
              }
       }

    }

    override fun getItemCount(): Int {
       return list?.size?:0
    }



}