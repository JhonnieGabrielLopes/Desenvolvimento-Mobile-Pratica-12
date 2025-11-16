package com.jhonnie.semana12

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2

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

        val listView: ListView = findViewById(R.id.listView)
        //List de imagens para tela detalhes do local
        val imagensParis = listOf(R.drawable.paris01, R.drawable.paris02, R.drawable.paris03, R.drawable.paris04)
        val imagensXangai = listOf(R.drawable.xangai01, R.drawable.xangai02, R.drawable.xangai03, R.drawable.xangai04)
        val imagensBudapeste = listOf(R.drawable.budapeste01, R.drawable.budapeste02, R.drawable.budapeste03, R.drawable.budapeste04)
        val imagensSingapura = listOf(R.drawable.singapura01, R.drawable.singapura02, R.drawable.singapura03, R.drawable.singapura04)
        val imagensMachu = listOf(R.drawable.machupicchu01, R.drawable.machupicchu02, R.drawable.machupicchu03, R.drawable.machupicchu04)
        val imagensCabo = listOf(R.drawable.cidadedocabo01, R.drawable.cidadedocabo02, R.drawable.cidadedocabo03, R.drawable.cidadedocabo04)

        val descParis = "Ideal para quem busca romantismo, arte e gastronomia. A cidade tem pontos icônicos como Torre Eiffel e Museu do Louvre, " +
                "além de cafés charmosos, arquitetura histórica e clima cultural sofisticado. " +
                "Boa para viagens a dois ou para quem ama história e estilo europeu."
        val descXangai = "Perfeita para quem gosta de modernidade extrema misturada com tradição. Arranha-céus futuristas, " +
                "vida noturna vibrante e bairros históricos como a Old Town. Forte na gastronomia e ótima para quem gosta de cidades grandes e dinâmicas."
        val descBudapeste = "Destaca-se pelo custo-benefício: é uma das capitais mais bonitas e baratas da Europa. Banhos termais famosos, " +
                "arquitetura imponente às margens do Danúbio, pontes iluminadas e clima jovem. Ótima para quem quer Europa sem gastar tanto."
        val descSingapura = "Um dos países mais limpos, seguros e organizados do mundo. Excelente para quem gosta de tecnologia, arquitetura futurista, " +
                "diversidade cultural e alta gastronomia. Destaque para Marina Bay, Gardens by the Bay e vida urbana impecável."
        val descMachu= "Destino perfeito para quem gosta de natureza, aventura e cultura histórica. As ruínas incas no topo das montanhas entregam uma experiência única. " +
                "Pode envolver trilhas intensas (como a Trilha Inca), mas também oferece opções mais leves."
        val descCabo= "Combina praias, montanhas e vida urbana de forma impressionante. Subida à Table Mountain, visita ao Cabo da Boa Esperança e uma gastronomia fantástica. " +
                "Destino ótimo para quem gosta de natureza e aventura com toque moderno."

        val destino = listOf(
            Lugar("Paris - França", R.drawable.paris_principal, imagensParis, descParis),
            Lugar("Xangai - China", R.drawable.xangai_principal, imagensXangai,descXangai),
            Lugar("Budapeste - Hungria", R.drawable.budapeste_principal, imagensBudapeste, descBudapeste),
            Lugar("Singapura", R.drawable.singapura_principal, imagensSingapura, descSingapura),
            Lugar("Machu Picchu - Peru", R.drawable.machupicchu_principal, imagensMachu, descMachu),
            Lugar("Cidade Do Cabo - ZAF", R.drawable.cidadedocabo_principal, imagensCabo, descCabo),
        )
        val adapter = AdapterHolder(this, destino)
        listView.adapter = adapter
        listView.setOnItemClickListener { parent, view, position, id ->
            val itemclicado = destino[position]
            val intent = Intent(this, detalhesActivity::class.java)
            intent.putExtra("lugar", itemclicado)
            startActivity(intent)
        }
    }
}