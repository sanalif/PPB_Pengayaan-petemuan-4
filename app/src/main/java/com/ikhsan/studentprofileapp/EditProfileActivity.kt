package com.ikhsan.studentprofileapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val btnSave = findViewById<Button>(R.id.btnSave)
        val etName = findViewById<EditText>(R.id.etName)

        val currentName = intent.getStringExtra("name")
        etName.setText(currentName)

        btnSave.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("new_name", etName.text.toString())

            setResult(Activity.RESULT_OK, resultIntent) // 🔥 WAJIB
            finish()
        }
    }
}