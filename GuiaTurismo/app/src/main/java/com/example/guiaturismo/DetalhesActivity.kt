package com.example.guiaturismo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.guiaturismo.databinding.ActivityDetalhesBinding

class DetalhesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalhesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetalhesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // Posição do destino clicado na lista
        val i = intent.getIntExtra("posicao", 0)

        val telefone = resources.getStringArray(R.array.telefones)[i]
        val mapa = resources.getStringArray(R.array.mapas)[i]

        binding.imgDetalhe.setImageResource(imagensDestinos[i])
        binding.txtNome.text = resources.getStringArray(R.array.listDestinos)[i]
        binding.txtPacote.text = resources.getStringArray(R.array.pacotes)[i]
        binding.txtHotel.text = resources.getStringArray(R.array.hoteis)[i]
        binding.txtTelefone.text = telefone
        binding.txtComoChegar.text = resources.getStringArray(R.array.como_chegar)[i]

        // d) Clicar no telefone abre o discador
        binding.txtTelefone.setOnClickListener {
            abrir(Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", telefone, null)))
        }

        // e) Botão "Como chegar" abre o Google Maps
        binding.btnComoChegar.setOnClickListener {
            abrir(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + Uri.encode(mapa))))
        }

        // f) Botão "Enviar mensagem" abre o app de e-mail
        binding.btnEnviarMensagem.setOnClickListener {
            val email = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + getString(R.string.email_contato)))
            email.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.email_assunto))
            abrir(email)
        }
    }

    // Abre outro app; se não existir nenhum no celular/emulador, mostra um aviso em vez de fechar o app
    private fun abrir(intent: Intent) {
        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, R.string.erro_app, Toast.LENGTH_SHORT).show()
        }
    }
}
