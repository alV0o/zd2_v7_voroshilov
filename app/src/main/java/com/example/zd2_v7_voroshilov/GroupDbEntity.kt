package com.example.zd2_v7_voroshilov

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "groups")
data class GroupDbEntity(
    @PrimaryKey(autoGenerate = true) val id:Int = 0,
    val title:String,
    val cover_image:String,
    val genre:String,
    val style:String
)