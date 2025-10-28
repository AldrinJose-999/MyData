package com.example.mydata

import android.content.ContentValues
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var CONTENT_URI = Uri.parse("content://com.example.profilemy.provider/myuser")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val newUser: EditText = findViewById(R.id.newUser)
        val addDB: Button = findViewById(R.id.AddDB)
        val readDB: Button = findViewById(R.id.ReadDB)
        val dbListView: ListView = findViewById(R.id.listdb)

        readDB.setOnClickListener {
            val cursor = contentResolver.query(
                CONTENT_URI, null, null, null, null
            )

            val dataList = mutableListOf<String>()

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    val idIndex = cursor.getColumnIndex("id")
                    val nameIndex = cursor.getColumnIndex("name")

                    if (idIndex >= 0 && nameIndex >= 0) {
                        val id = cursor.getString(idIndex)
                        val name = cursor.getString(nameIndex)
                        dataList.add("$id - $name")
                    }
                } while (cursor.moveToNext())

                cursor.close()
            }

            if (dataList.isNotEmpty()) {
                val adapter = ArrayAdapter(
                    this,
                    R.layout.list_item,  // custom layout for list row
                    R.id.itemText,       // TextView inside list_item
                    dataList
                )
                dbListView.adapter = adapter
            } else {
                Toast.makeText(this, "No records found", Toast.LENGTH_SHORT).show()
            }
        }

        addDB.setOnClickListener {
            val name = newUser.text.toString()

            if (name.isNotEmpty()) {
                // Create ContentValues to insert into the provider
                val values = ContentValues().apply {
                    put("name", name)
                }
                // Use the content resolver to insert data into the ContentProvider
                val uri = contentResolver.insert(
                    Uri.parse("content://com.example.profilemy.provider/myuser"),
                    values
                )

                if (uri != null) {
                    Toast.makeText(this, "User Added-CP", Toast.LENGTH_SHORT).show()
                    newUser.text.clear()
                } else {
                    Toast.makeText(this, "Error Adding User", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Enter a name first!", Toast.LENGTH_SHORT).show()
            }


        }

    }

}
