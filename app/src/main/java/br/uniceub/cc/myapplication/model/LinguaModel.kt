package br.uniceub.cc.myapplication.model

import android.content.Context
import android.database.Cursor
import br.uniceub.cc.myapplication.database.ConexaoBd
import br.uniceub.cc.myapplication.dataclasses.Lingua

class LinguaModel(context: Context) {

    private val conexao = ConexaoBd(context)

    /**
     * Retorna a lista de todos os idiomas disponíveis no sistema.
     */
    fun buscarTodos(): List<Lingua> {
        val lista = mutableListOf<Lingua>()
        val db = conexao.readableDatabase

        // Consulta simples buscando da constante da ConexaoDb
        val sql = "SELECT * FROM ${ConexaoBd.TABELA_LINGUAS}"
        val cursor: Cursor? = db.rawQuery(sql, null)

        if (cursor != null && cursor.moveToFirst()) {
            do {
                lista.add(cursorParaPojo(cursor))
            } while (cursor.moveToNext())
        }

        cursor?.close()
        db.close()
        return lista
    }

    /**
     * Busca um idioma específico pelo ID (útil para validações).
     */
    fun buscarPorId(id: Long): Lingua? {
        var lingua: Lingua? = null
        val db = conexao.readableDatabase
        val sql = "SELECT * FROM ${ConexaoBd.TABELA_LINGUAS} WHERE id = ?"

        val cursor: Cursor? = db.rawQuery(sql, arrayOf(id.toString()))

        if (cursor != null && cursor.moveToFirst()) {
            lingua = cursorParaPojo(cursor)
        }

        cursor?.close()
        db.close()
        return lingua
    }

    /**
     * Método auxiliar para mapear o Cursor para o Pojo de Língua
     */
    private fun cursorParaPojo(cursor: Cursor): Lingua {
        return Lingua(
            id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
            codigoIso = cursor.getString(cursor.getColumnIndexOrThrow("codigo_iso")),
            nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
        )
    }
}