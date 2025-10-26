package com.example.registerlogindashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        val username: EditText = findViewById(R.id.edituser)
        val btnlogin: Button = findViewById(R.id.buttonlogin)
        val btnsignup: Button = findViewById(R.id.buttonsignup)
        val gender: RadioGroup = findViewById(R.id.radiogender)
        val chksetuju: CheckBox = findViewById(R.id.chksetuju)
        val spnrdomisili: Spinner = findViewById(R.id.spnrdomisili)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.pilihandomisili,
            android.R.layout.simple_spinner_item
        )
        spnrdomisili.adapter = adapter

        spnrdomisili.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {}
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnlogin.setOnClickListener {
            val pindah: Intent = Intent(this, Login::class.java)
            startActivity(pindah)
        }

        btnsignup.setOnClickListener {
            val domisiliTerpilih = spnrdomisili.selectedItem.toString()

            val pilihgenderId = gender.checkedRadioButtonId
            val pilihgender = when (pilihgenderId){
                R.id.rdgenlakilaki -> "Laki-laki"
                R.id.rdgenperempuan -> "Perempuan"
                else -> "Tidak diketahui"
            }

            val checked = chksetuju.isChecked

            // 2. Gunakan nilai yang baru saja diambil di dalam Toast
            Toast.makeText(this, "Gender : $pilihgender, Domisili : $domisiliTerpilih", Toast.LENGTH_SHORT).show()

            val usernameValue = username.text.toString()
            val pindah: Intent = Intent(this, Dashboard::class.java)
            pindah.putExtra("nama", usernameValue)
            startActivity(pindah)
        }
    }
}
