package com.example.zd2_v7_voroshilov

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)
    }

    fun ToAdd(view: View) {
        intent = Intent(this, InputActivity::class.java)
        startActivity(intent)
    }
    fun ToList(view: View) {
        intent = Intent(this, ListTracksActivity::class.java)
        startActivity(intent)
    }
}