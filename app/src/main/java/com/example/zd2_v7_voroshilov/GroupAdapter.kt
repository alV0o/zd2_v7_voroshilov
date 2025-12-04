package com.example.zd2_v7_voroshilov

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.squareup.picasso.Picasso

class GroupAdapter:RecyclerView.Adapter<GroupAdapter.GroupViewHolder>() {

    var data:List<GroupDbEntity> = emptyList()
        set(newValue){
            field = newValue
            notifyDataSetChanged()
        }

    lateinit var selectedGroup:GroupDbEntity

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroupViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.group_item, parent, false)
        return GroupViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: GroupViewHolder, position: Int) {
        Picasso.get()
            .load(data[position].cover_image)
            .into(holder.groupPoster)
        holder.groupName.text = data[position].title
        holder.groupStyle.text = "Стиль: ${data[position].style}"
        holder.groupGenre.text = "Жанр: ${data[position].genre}"


        holder.itemView.setOnClickListener{
            selectedGroup = data[position]
            Snackbar.make(holder.itemView, "Вы выбрали: ${selectedGroup.title}", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = data.size

    class GroupViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val groupPoster: ImageView = itemView.findViewById(R.id.poster)
        val groupName: TextView = itemView.findViewById(R.id.name_of_group)
        val groupGenre: TextView = itemView.findViewById(R.id.genre)
        val groupStyle: TextView = itemView.findViewById(R.id.style)
    }
}