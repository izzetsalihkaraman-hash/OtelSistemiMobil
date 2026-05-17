package com.example.otelsistemimobil

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ReservationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reservation)

        // Tasarımdaki bileşenleri bağlıyoruz
        val txtMusteriAd = findViewById<EditText>(R.id.txtMusteriAd)
        val btnRezervasyonYap = findViewById<Button>(R.id.btnRezervasyonYap)

        // Butona tıklanma olayı
        btnRezervasyonYap.setOnClickListener {
            val musteri = txtMusteriAd.text.toString()

            if(musteri.isNotEmpty()){
                Toast.makeText(this, "Sayın $musteri, rezervasyonunuz başarıyla onaylandı!", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Lütfen müşteri adını giriniz!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}