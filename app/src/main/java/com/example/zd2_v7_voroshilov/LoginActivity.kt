package com.example.zd2_v7_voroshilov

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    lateinit var login:EditText
    lateinit var password:EditText
    lateinit var pref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        pref = getPreferences(MODE_PRIVATE)
        login = findViewById(R.id.login)
        password = findViewById(R.id.password)

        login.setText(pref.getString("login", ""))
        password.setText(pref.getString("password",""))
    }

    fun Login(view: View) {
        if(login.text.isNotEmpty() && password.text.isNotEmpty()){
            pref.edit()
                .putString("login", login.text.toString())
                .putString("password", password.text.toString())
                .apply()

            intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }
        else{
            Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show()
        }
    }
}