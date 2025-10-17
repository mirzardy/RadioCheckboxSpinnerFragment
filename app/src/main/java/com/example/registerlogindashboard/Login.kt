package com.example.registerlogindashboard

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.EditText

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val edituser: EditText = findViewById(R.id.edituser)
        val editpass: EditText = findViewById(R.id.editpass)
        val btnlogin: Button = findViewById(R.id.buttonlogin)
        val btndaftar: Button = findViewById(R.id.buttondaftar)
        val btnlupa: Button = findViewById(R.id.buttonforgotpass)

        btnlogin.setOnClickListener {
            val username = edituser.text.toString()
            val pindah: Intent = Intent(this, Dashboard::class.java)

            pindah.putExtra("nama", username)
            startActivity(pindah)
        }

        btndaftar.setOnClickListener {
            val pindah: Intent = Intent(this, Register::class.java)
            startActivity(pindah)
        }

        btnlupa.setOnClickListener {
            val pindah: Intent = Intent(this, LupaPassword::class.java)
            startActivity(pindah)
        }
    }
}