package com.ikhsan.studentprofileapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import android.app.PendingIntent
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private var currentName: String? = null
    private var position: Int = -1

    private fun createNotificationChannel() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            val channel = android.app.NotificationChannel(
                "CHANNEL_ID",
                "Profile Channel",
                android.app.NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private val editLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {

                val newName = result.data?.getStringExtra("new_name")

                if (newName != null) {
                    currentName = newName
                    tvName.text = newName
                    showNotification()

                    val resultIntent = Intent()
                    resultIntent.putExtra("updated_name", newName)
                    resultIntent.putExtra("position", position)

                    setResult(Activity.RESULT_OK, resultIntent) // 🔥 kirim ke MainActivity
                }
            }
        }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvName = findViewById(R.id.tvName)
        val btnEdit = findViewById<Button>(R.id.btnEdit)
        val btnImplicit = findViewById<Button>(R.id.btnImplicit)

        currentName = intent.getStringExtra("name")
        tvName.text = currentName

        createNotificationChannel()

        position = intent.getIntExtra("position", -1)

        btnEdit.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            intent.putExtra("name", currentName)
            editLauncher.launch(intent)
        }

        // Implicit Intent (LinkedIn)
        btnImplicit.setOnClickListener {
            val url = "https://www.linkedin.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        if (android.os.Build.VERSION.SDK_INT >= 33) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
        }
    }

    private fun showNotification() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.putExtra("name", currentName)

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(this, "CHANNEL_ID")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Profile Updated")
            .setContentText("Nama berhasil diubah menjadi $currentName")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(1, builder.build())
    }
}