package com.example.otelsistemimobil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // XML'deki bileşenleri buluyoruz
        val txtKullaniciAdi = findViewById<EditText>(R.id.txtKullaniciAdi)
        val txtSifre = findViewById<EditText>(R.id.txtSifre)
        val btnGiris = findViewById<Button>(R.id.btnGiris)

        // Butona tıklanma olayı
        btnGiris.setOnClickListener {
            val kullanici = txtKullaniciAdi.text.toString()
            val sifre = txtSifre.text.toString()

            // Şifre kontrolü
            if (kullanici == "admin" && sifre == "otel74") {
                Toast.makeText(this, "Giriş Başarılı! Yönlendiriliyor...", Toast.LENGTH_SHORT).show()

                // İkinci ekrana geçiş (Intent) kodları:
                val intent = Intent(this, ReservationActivity::class.java)
                startActivity(intent)
                finish() // Giriş ekranını kapatır
            } else {
                Toast.makeText(this, "Hatalı Kullanıcı Adı veya Şifre!", Toast.LENGTH_LONG).show()
            }
        }
    }
}