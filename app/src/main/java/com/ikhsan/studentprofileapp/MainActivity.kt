package com.ikhsan.studentprofileapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.result.contract.ActivityResultContracts


class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ArrayAdapter<String>

    private val students = mutableListOf(
        "Ikhsan", "Budi", "Siti", "Andi", "Rina"
    )

    private val profileLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {

                val newName = result.data?.getStringExtra("updated_name")
                val position = result.data?.getIntExtra("position", -1) ?: -1

                if (newName != null && position != -1) {
                    students[position] = newName
                    adapter.notifyDataSetChanged()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listView)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, students)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("name", students[position])
            intent.putExtra("position", position)

            profileLauncher.launch(intent)
        }
    }
}