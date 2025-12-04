    package com.example.zd2_v7_voroshilov

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

    class ListTracksActivity : AppCompatActivity() {
    val adapter = GroupAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_tracks)

        val recyclerView:RecyclerView = findViewById(R.id.groups_view)

        val database = GroupDb.getDb(this)

        adapter.data = database.getGroupDao().getAll()

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    fun Delete(view: View) {
        try {
            val database = GroupDb.getDb(this)

            database.getGroupDao().delete(adapter.selectedGroup)

            adapter.data = database.getGroupDao().getAll()
        }
        catch (e:Exception){
            Snackbar.make(view, "Ошибка удаления!", Snackbar.LENGTH_SHORT).show()
        }
    }

    fun Back(view: View) {
        finish()
    }
}