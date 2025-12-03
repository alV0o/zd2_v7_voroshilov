package com.example.zd2_v7_voroshilov

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    version = 1,
    entities = [GroupDbEntity::class]
)
abstract class GroupDb:RoomDatabase() {
    abstract fun getGroupDao():GroupDao

    companion object{
        fun getDb(context: Context) : GroupDb{
            return Room.databaseBuilder(context, GroupDb::class.java, "group_db")
                .fallbackToDestructiveMigration()
                .allowMainThreadQueries()
                .build()
        }
    }
}