package com.example.registerlogindashboard

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent

class LupaPassword : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.lupapassword)

        val btningat: Button = findViewById(R.id.btningat)
        val btnlupae: Button = findViewById(R.id.btnlupae)

        btningat.setOnClickListener {
            val pindah: Intent = Intent(this, Login::class.java)
            startActivity(pindah)
        }

        btnlupae.setOnClickListener {
            val pindah: Intent = Intent(this, Register::class.java)
            startActivity(pindah)
        }
    }
}