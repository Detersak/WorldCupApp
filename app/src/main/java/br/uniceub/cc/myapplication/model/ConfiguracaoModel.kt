import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import br.uniceub.cc.myapplication.database.ConexaoBd
import br.uniceub.cc.myapplication.dataclasses.Lingua

class ConfiguracaoModel(context: Context) {

    private val conexao = ConexaoBd(context)

    /**
     * Salva ou altera o idioma escolhido pelo usuário no aplicativo.
     * Garante que apenas uma configuração exista por vez.
     */
    fun salvarIdiomaEscolhido(idLingua: Long) {
        val db = conexao.writableDatabase

        // Inicia uma transação para garantir segurança na substituição do dado
        db.beginTransaction()
        try {
            // 1. Limpa a configuração antiga (só queremos 1 registro de idioma ativo)
            db.execSQL("DELETE FROM ${ConexaoBd.TABELA_CONFIGURACOES}")

            // 2. Prepara os dados para o novo insert
            val valores = ContentValues().apply {
                put("id_lingua", idLingua)
            }

            // 3. Insere a nova configuração
            db.insertOrThrow(ConexaoBd.TABELA_CONFIGURACOES, null, valores)

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
            db.close()
        }
    }

    /**
     * Recupera o idioma que está atualmente ativo no aplicativo do usuário.
     * Faz um INNER JOIN utilizando as constantes da ConexaoDb.
     * * @return O [LinguaPojo] ativo ou null caso o usuário ainda não tenha escolhido.
     */
    fun buscarIdiomaAtual(): Lingua? {
        var linguaAtiva: Lingua? = null
        val db = conexao.readableDatabase

        // Query cruzando a tabela de configuração com a tabela de línguas
        val sql = """
            SELECT L.id, L.codigo_iso, L.nome 
            FROM ${ConexaoBd.TABELA_CONFIGURACOES} C
            INNER JOIN ${ConexaoBd.TABELA_LINGUAS} L ON C.id_lingua = L.id
            LIMIT 1
        """.trimIndent()

        val cursor: Cursor? = db.rawQuery(sql, null)

        if (cursor != null && cursor.moveToFirst()) {
            linguaAtiva = Lingua(
                id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                codigoIso = cursor.getString(cursor.getColumnIndexOrThrow("codigo_iso")),
                nome = cursor.getString(cursor.getColumnIndexOrThrow("nome"))
            )
        }

        cursor?.close()
        db.close()
        return linguaAtiva
    }
}