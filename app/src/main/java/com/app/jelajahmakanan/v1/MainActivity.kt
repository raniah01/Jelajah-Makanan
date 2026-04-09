package com.app.jelajahmakanan.v1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.jelajahmakanan.v1.databinding.ActivityMainBinding
import android.content.Intent


// MainActivity adalah halaman utama aplikasi Jelajah Makanan
class MainActivity : AppCompatActivity() {

    // Variabel binding untuk mengakses komponen dari activity_main.xml
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Menghubungkan layout dengan ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Teks sambutan aplikasi
        binding.incHeader.tvGreeting.text = "Selamat Datang di Jelajah Makanan 🍜"

        // Lokasi pengguna
        binding.incHeader.tvLocation.text = "Temukan Kuliner disekitarmu"

        // Hint pada kolom pencarian
        binding.incSearch.etSearch.hint = "Cari apa hari ini..."
        binding.incPromo.btnExplore.setOnClickListener {
            binding.incPromo.btnExplore.setOnClickListener {
                startActivity(Intent(this, MenuListActivity::class.java))
            }
        }
        }

}