package br.uniceub.cc.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.uniceub.cc.bd.model.EstadioModel

class DetalheEstadioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhe_estadio)

        // Recupera o ID enviado pela ListaEstadiosActivity
        val estadioId = intent.getLongExtra("ESTADIO_ID", -1)

        if (estadioId == -1L) {
            Toast.makeText(this, "Erro ao carregar estádio", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Busca o estádio específico no banco usando o ID recebido
        val model = EstadioModel(this)
        val estadio = model.buscarPorId(estadioId)

        if (estadio != null) {
            // Mapeia a ImageView do layout
            val imgEstadio = findViewById<ImageView>(R.id.imgDetEstadio)

            // TRUQUE DINÂMICO: Transforma o texto do banco de dados no ID de recurso da pasta drawable
            // Exemplo: se estadio.imagem for "estadio1_toronto", busca R.drawable.estadio1_toronto
            val imageResource = resources.getIdentifier(estadio.imagem, "drawable", packageName)

            if (imageResource != 0) {
                // Se encontrou a imagem na pasta drawable, define no componente
                imgEstadio.setImageResource(imageResource)
            } else {
                // Caso a imagem física não exista na pasta drawable, define uma imagem padrão ou deixa em branco
                imgEstadio.setImageResource(android.R.drawable.ic_menu_gallery)
            }

            // Preenche os demais campos de texto com as informações do banco
            findViewById<TextView>(R.id.txtDetNome).text = estadio.nomeEstadio
            findViewById<TextView>(R.id.txtDetCodigo).text = estadio.codigoEstadio.toString()
            findViewById<TextView>(R.id.txtDetDescricao).text = estadio.descricao
            findViewById<TextView>(R.id.txtDetCapacidade).text = String.format("%,d lugares", estadio.capacidade)
            findViewById<TextView>(R.id.txtDetLocal).text = estadio.local
            findViewById<TextView>(R.id.txtDetFundacao).text = estadio.dataFundacao
            // Mapeia o novo botão do layout
            // Mudamos o tipo dentro do menor/maior para Button
            val btnMaps = findViewById<android.widget.Button>(R.id.btnAbrirMaps)

            if (!estadio.linkMaps.isNullOrEmpty()) {
                // Se o estádio tem um link válido, configura a ação do botão
                btnMaps.setOnClickListener {
                    try {
                        val intentMapa = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            android.net.Uri.parse(estadio.linkMaps)
                        )
                        startActivity(intentMapa)
                    } catch (e: Exception) {
                        android.widget.Toast.makeText(this, "Não foi possível abrir o mapa.", android.widget.Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                // Caso não exista link no banco para esse estádio, desabilitamos o botão
                btnMaps.isEnabled = false
                btnMaps.text = "Mapa indisponível"
            }
        } else {
            Toast.makeText(this, "Estádio não encontrado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}