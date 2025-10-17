package com.example.registerlogindashboard

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class Dashboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dashboard)

        val welcome: TextView = findViewById(R.id.welcome)
        val username = intent.getStringExtra("nama")
        val btnwebsi: Button = findViewById(R.id.btnwebsi)
        val btnlogout: Button = findViewById(R.id.btnlogout)

        welcome.text = "Selamat datang, $username. Jangan lupa bernafas.."

        btnwebsi.setOnClickListener {
            val websi = "https://si.amikom.ac.id"
            val pindah: Intent = Intent(Intent.ACTION_VIEW, android.net.Uri.parse(websi))
            startActivity(pindah)
        }

        btnlogout.setOnClickListener {
            val pindah: Intent = Intent(this, Login::class.java)
            startActivity(pindah)
        }
    }
}