package br.uniceub.cc.bd.model

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import br.uniceub.cc.myapplication.database.ConexaoBd
import br.uniceub.cc.myapplication.dataclasses.Estadio

class EstadioModel(context: Context) {

    // Instancia a classe de conexão que criamos anteriormente
    private val conexao = ConexaoBd(context)

    /**
     * Busca todos os estádios cadastrados no banco de dados.
     * @return Lista de objetos [Estadio]
     */
    fun buscarTodos(): List<Estadio> {
        val listaEstadios = mutableListOf<Estadio>()

        // Abre o banco apenas para leitura
        val db = conexao.readableDatabase
        val sql = "SELECT * FROM Estadios"

        val cursor: Cursor = db.rawQuery(sql, null)

        // Verifica se o cursor é válido e se possui registros
        if (cursor.moveToFirst()) {
            do {
                val estadio = cursorParaEstadio(cursor)
                listaEstadios.add(estadio)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return listaEstadios
    }

    /**
     * Busca um único estádio baseado no seu ID.
     * @param id O identificador do estádio no banco.
     * @return O objeto [Estadio] encontrado ou null caso não exista.
     */
    fun buscarPorId(id: Long): Estadio? {
        var estadio: Estadio? = null
        val db = conexao.readableDatabase

        // Usamos argumentos em 'selectionArgs' por segurança contra SQL Injection
        val sql = "SELECT * FROM Estadios WHERE id = ?"
        val cursor: Cursor? = db.rawQuery(sql, arrayOf(id.toString()))

        if (cursor != null && cursor.moveToFirst()) {
            estadio = cursorParaEstadio(cursor)
        }

        cursor?.close()
        db.close()

        return estadio
    }

    /**
     * Método auxiliar privado para transformar uma linha do Cursor em um objeto Estadio.
     * Evita repetição de código nos métodos de busca.
     */
    private fun cursorParaEstadio(cursor: Cursor): Estadio {
        val id = cursor.getLong(cursor.getColumnIndexOrThrow("id"))
        val codigoEstadio = cursor.getInt(cursor.getColumnIndexOrThrow("codigo_estadio"))
        val nomeEstadio = cursor.getString(cursor.getColumnIndexOrThrow("nome_estadio"))
        val descricao = cursor.getString(cursor.getColumnIndexOrThrow("descricao"))
        val capacidade = cursor.getInt(cursor.getColumnIndexOrThrow("capacidade"))
        val local = cursor.getString(cursor.getColumnIndexOrThrow("local"))
        val dataFundacao = cursor.getString(cursor.getColumnIndexOrThrow("data_fundacao"))
        val imagem = cursor.getString(cursor.getColumnIndexOrThrow("imagem"))

        // Tratamento especial para o campo nullable link_maps
        val indexLinkMaps = cursor.getColumnIndexOrThrow("link_maps")
        val linkMaps = if (cursor.isNull(indexLinkMaps)) null else cursor.getString(indexLinkMaps)

        return Estadio(
            id = id,
            codigoEstadio = codigoEstadio,
            nomeEstadio = nomeEstadio,
            descricao = descricao,
            capacidade = capacidade,
            local = local,
            dataFundacao = dataFundacao,
            imagem = imagem,
            linkMaps = linkMaps
        )
    }
}