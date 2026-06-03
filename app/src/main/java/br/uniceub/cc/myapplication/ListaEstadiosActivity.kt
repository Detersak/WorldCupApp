package br.uniceub.cc.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.uniceub.cc.bd.model.EstadioModel
import br.uniceub.cc.myapplication.adapter.EstadioAdapter

class ListaEstadiosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_estadios)

        val rvEstadios = findViewById<RecyclerView>(R.id.rvEstadios)

        // Configura o LayoutManager via código para garantir que a lista alinhe na vertical
        rvEstadios.layoutManager = LinearLayoutManager(this)

        // Instancia o model e busca os dados do banco
        val model = EstadioModel(this)
        val listaEstadios = model.buscarTodos()
        println("DEBUG_ESTADIOS: Quantidade de estádios encontrados: ${listaEstadios.size}")
        // Configura o adaptador passando a lista e a ação de clique
        val adapter = EstadioAdapter(listaEstadios) { estadio ->
            val intent = Intent(this, DetalheEstadioActivity::class.java)
            intent.putExtra("ESTADIO_ID", estadio.id)
            startActivity(intent)
        }

        rvEstadios.adapter = adapter
    }
}