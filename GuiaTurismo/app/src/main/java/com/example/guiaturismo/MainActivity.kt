package com.example.guiaturismo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.guiaturismo.databinding.ActivityMainBinding

// Imagens dos destinos (mesma ordem do string-array "listDestinos")
val imagensDestinos = intArrayOf(
    R.drawable.logoitalia,
    R.drawable.logoespanha,
    R.drawable.logoinglaterra,
    R.drawable.logoegito,
    R.drawable.logomexico,
    R.drawable.logojapao,
    R.drawable.logoirlanda,
    R.drawable.logonoruega,
    R.drawable.logoportugal,
    R.drawable.logofrancaa
)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left + 24, bars.top + 24, bars.right + 24, bars.bottom)
            insets
        }

        val destinos = resources.getStringArray(R.array.listDestinos)

        // ListView personalizada: cada linha usa o layout item_destino.xml (imagem + nome)
        val adapter = object : ArrayAdapter<String>(this, R.layout.item_destino, destinos) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = convertView ?: layoutInflater.inflate(R.layout.item_destino, parent, false)
                view.findViewById<ImageView>(R.id.imgDestino).setImageResource(imagensDestinos[position])
                view.findViewById<TextView>(R.id.txtDestino).text = destinos[position]
                return view
            }
        }
        binding.listDestinos.adapter = adapter

        // Ao clicar em um destino, abre a tela de detalhes
        binding.listDestinos.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("posicao", position)
            startActivity(intent)
        }
    }
}
