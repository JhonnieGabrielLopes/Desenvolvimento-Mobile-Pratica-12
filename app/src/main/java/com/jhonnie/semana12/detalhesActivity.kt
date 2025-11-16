package com.jhonnie.semana12

import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2

class detalhesActivity : AppCompatActivity() {
    private var currentPage = 0
    private val delay: Long = 3000
    private lateinit var viewPager: ViewPager2
    private lateinit var imagens: List<Int>
    private val handler = Handler(Looper.getMainLooper())

    private fun startAutoSlide() {
        handler.postDelayed(object : Runnable {
            override fun run() {
                if (!::viewPager.isInitialized || imagens.isEmpty()) return

                currentPage = (currentPage + 1) % imagens.size
                viewPager.setCurrentItem(currentPage, true)

                Log.d("DEBUG", "Mudou para página: $currentPage")

                handler.postDelayed(this, delay)
            }
        }, delay)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalhes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val titulo = findViewById<TextView>(R.id.tvTitle)
        viewPager = findViewById(R.id.viewPager)
        val descricao = findViewById<TextView>(R.id.tvDescricao)
        val itemclicado = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("lugar", Lugar::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Lugar>("lugar")
        }
        Log.d("DEBUG", "itemclicado: $itemclicado")
        itemclicado?.let { lugar ->
            Log.d("DEBUG", "Qtd imagens: ${lugar.imagens.size}")
            imagens = lugar.imagens
            val adapterCarrossel = CarrosselAdapter(imagens)
            viewPager.adapter = adapterCarrossel
            viewPager.offscreenPageLimit = 3
            val transformer = CompositePageTransformer().apply {
                addTransformer(MarginPageTransformer(24))
                addTransformer { page, position ->
                    val v = 1 - kotlin.math.abs(position)
                    page.scaleY = 0.85f + v * 0.15f
                    page.alpha = 0.5f + v * 0.5f
                }
            }
            viewPager.setPageTransformer(transformer)
            titulo.text = itemclicado.nome
            descricao.text = itemclicado.descricao
            startAutoSlide()
        }
    }

    override fun onPause() {
        super.onPause()
        if (::viewPager.isInitialized) {
            handler.removeCallbacksAndMessages(null)
        }
    }
}