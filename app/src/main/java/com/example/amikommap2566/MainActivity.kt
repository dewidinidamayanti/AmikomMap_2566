package com.example.amikommap2566

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etLatitude : EditText = findViewById(R.id.etLatitude)
        val etLongitude : EditText = findViewById(R.id.etLongitude)
        val btMap : Button = findViewById(R.id.btMap)

        btMap.setOnClickListener {
            // Ambil teks dari EditText
            val latitudeText = etLatitude.text.toString()
            val longitudeText = etLongitude.text.toString()

            // Perbaiki kondisi: Lanjutkan HANYA JIKA KEDUANYA TIDAK KOSONG
            if (latitudeText.isNotEmpty() && longitudeText.isNotEmpty()) {
                try {
                    // Konversi teks menjadi Double
                    val latitude: Double = latitudeText.toDouble()
                    val longitude: Double = longitudeText.toDouble()

                    // Buat Intent untuk pindah ke MapsActivity
                    val intent = Intent(this, MapsActivity::class.java)
                    intent.putExtra("latitude", latitude)
                    intent.putExtra("longitude", longitude)
                    startActivity(intent)

                } catch (e: NumberFormatException) {
                    // Menangani jika input bukan angka yang valid, misal hanya tanda "-" atau "."
                    Toast.makeText(this, "Format angka tidak valid", Toast.LENGTH_SHORT).show()
                }
            } else {
                // Beri tahu pengguna jika salah satu atau kedua kolom masih kosong
                Toast.makeText(this, "Latitude dan Longitude harus diisi", Toast.LENGTH_SHORT).show()
            }
        }

    }
}