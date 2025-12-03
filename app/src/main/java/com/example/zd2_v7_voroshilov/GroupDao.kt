package com.example.zd2_v7_voroshilov

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface GroupDao {
    @Query("select * from `groups`")
    fun getAll(): List<GroupDbEntity>

    @Insert
    fun insert(vararg groups: GroupDbEntity)

    @Delete
    fun delete(entity: GroupDbEntity)
}