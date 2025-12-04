package com.example.zd2_v7_voroshilov

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import org.json.JSONObject

class InputActivity : AppCompatActivity() {

    lateinit var group:EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)
        group = findViewById(R.id.group)
    }

    fun Save(view: View) {
        val token = "gZeLfElqATNeAnTACzCIOICWnfAZtoTFJrwEkFmr"
        val url ="https://api.discogs.com/database/search?q=${group.text}&token=${token}"

        val database = GroupDb.getDb(this)

        if(group.text.trim().isNotEmpty()) {
            val queue = Volley.newRequestQueue(this)
            val stringRequest = StringRequest(
                Request.Method.GET,
                url,
                { response ->
                    val obj = JSONObject(response)
                    val tempArray = obj.getJSONArray("results")

                    val temp = tempArray.getJSONObject(0)
                    val tempForGenre = tempArray.getJSONObject(tempArray.length()-1)

                    database.getGroupDao().insert(
                        GroupDbEntity(
                            title = temp.getString("title"),
                            cover_image = temp.getString("cover_image"),
                            genre = tempForGenre.getString("genre").trim('[',']','"'),
                            style = tempForGenre.getString("style").trim('[',']','"')
                        )
                    )

                    Snackbar.make(view, "Сохранено", Snackbar.LENGTH_SHORT).show()
                },
                {
                    Log.d("MyLog", "VOLLEY ERROR: $it")
                }
            )
            queue.add(stringRequest)
        }
        else Snackbar.make(view, "заполните поля!", Snackbar.LENGTH_SHORT).show()
    }

    fun Back(view: View) {
        finish()
    }
}