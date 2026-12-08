package com.example.kosakata

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Kosakata Jepang\n\n" +
                "Cara pasang widget:\n" +
                "1. Tahan lama di layar utama\n" +
                "2. Pilih \"Widget\"\n" +
                "3. Cari \"Kosakata Jepang\" lalu tambahkan\n\n" +
                "Ketuk widget untuk ganti ke kata berikutnya. " +
                "Kata juga berganti otomatis sekitar tiap 30 menit."
            textSize = 18f
            setPadding(48, 96, 48, 48)
        }
        setContentView(tv)
    }
}
