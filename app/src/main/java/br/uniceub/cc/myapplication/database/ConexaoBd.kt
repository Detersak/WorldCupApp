package br.uniceub.cc.myapplication.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ConexaoBd(context: Context) : SQLiteOpenHelper(context, NOME_BANCO, null, VERSAO_BANCO) {

    // O ccompanion object em Kotlin substitui os membros estáticos (static) do Java
    companion object {
        private const val NOME_BANCO = "estadios.db"
        private const val VERSAO_BANCO = 5
        const val TABELA_ESTADIOS = "Estadios"
        const val TABELA_LINGUAS = "Linguas"
        const val TABELA_CONFIGURACOES = "Configuracoes"
    }

    // Método chamado quando o banco de dados é criado pela primeira vez
    override fun onCreate(db: SQLiteDatabase) {
        val ddl = """
            CREATE TABLE IF NOT EXISTS "Estadios" (
                "id" INTEGER  PRIMARY KEY AUTOINCREMENT NOT NULL,
                "codigo_estadio" INTEGER NOT NULL,
                "nome_estadio" TEXT NOT NULL,
                "descricao" TEXT NOT NULL,
                "capacidade" INTEGER NOT NULL,
                "local" TEXT NOT NULL,
                "data_fundacao" TEXT NOT NULL,
                "imagem" TEXT NOT NULL,
                "link_maps" TEXT
            );
        """.trimIndent()

        val ddlLinguas = """
            CREATE TABLE IF NOT EXISTS "$TABELA_LINGUAS" (
                "id" INTEGER PRIMARY KEY AUTOINCREMENT,
                "codigo_iso" TEXT NOT NULL UNIQUE,
                "nome" TEXT NOT NULL
            );
        """.trimIndent()

        val ddlConfiguracoes = """
            CREATE TABLE IF NOT EXISTS "$TABELA_CONFIGURACOES" (
                "id" INTEGER PRIMARY KEY AUTOINCREMENT,
                "id_lingua" INTEGER NOT NULL,
                FOREIGN KEY("id_lingua") REFERENCES "$TABELA_LINGUAS"("id") ON DELETE CASCADE
            );
        """.trimIndent()

        val insertLinguas = listOf(
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('en', 'English');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('zh', '中文 (Mandarim)');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('es', 'Español');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('fr', 'Français');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('ar', 'العربية (Árabe)');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('de', 'Deutsch');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('pt', 'Português');",
            "INSERT OR IGNORE INTO $TABELA_LINGUAS (codigo_iso, nome) VALUES ('ja', '日本語 (Japonês)');"
        )

        for (query in insertLinguas) {
            db.execSQL(query)
        }

        db.execSQL(ddl)
        db.execSQL(ddlLinguas)
        db.execSQL(ddlConfiguracoes)
        inserirEstadios(db)
    }

    private fun inserirEstadios(db: SQLiteDatabase) {
        // Lista contendo: 0: NomeArquivo, 1: NomeEstádio, 2: Capacidade, 3: Local, 4: Fundação, 5: Descrição
        val estadios = listOf(
            listOf(
                "estadio1_toronto",
                "BMO Field",
                "45736",
                "Toronto, Ontario - Canadá",
                "28/04/2007",
                "Conhecido principalmente como a casa do Toronto FC na MLS, o estádio passou por expansões significativas na sua estrutura para receber partidas históricas da fase de grupos da Copa do Mundo de 2026."
            ),
            listOf(
                "estadio2_vancouver",
                "BC Place",
                "54500",
                "Vancouver, British Columbia - Canadá",
                "19/06/1983",
                "Famoso por sua impressionante estrutura de teto retrátil e arquitetura moderna, é um dos principais palcos esportivos do oeste canadense, situado às margens de False Creek."
            ),
            listOf(
                "estadio3_cidadeDelMexico",
                "Estádio Azteca",
                "87523",
                "Cidade do México - México",
                "29/05/1966",
                "Um dos templos mais sagrados do futebol mundial. É o primeiro estádio da história a sediar jogos de três edições de Copa do Mundo (1970, 1986 e 2026), consagrando lendas como Pelé e Maradona."
            ),
            listOf(
                "estadio4_guadalajara",
                "Estádio Akron",
                "48071",
                "Guadalajara, Jalisco - México",
                "30/07/2010",
                "Casa do Club Deportivo Guadalajara (Chivas), possui um design revolucionário que se assemelha a um vulcão coroado por uma nuvem. É uma das arenas mais modernas da América Latina."
            ),
            listOf(
                "estadio5_monterrey",
                "Estádio BBVA",
                "53500",
                "Monterrey, Nuevo León - México",
                "02/08/2015",
                "Apelidado de 'El Gigante de Acero', este estádio oferece uma das vistas mais espetaculares do mundo do futebol, com a famosa montanha Cerro de la Silla emoldurando o cenário de fundo."
            ),
            listOf(
                "estadio6_atlanta",
                "Mercedes-Benz Stadium",
                "71000",
                "Atlanta, Georgia - EUA",
                "26/08/2017",
                "Uma maravilha da engenharia moderna com teto retrátil em formato de teto solar pinwheel e um gigantesco painel de vídeo em 360 graus. É a casa do Atlanta United e do Atlanta Falcons."
            ),
            listOf(
                "estadio7_boston",
                "Gillette Stadium",
                "65878",
                "Boston (Foxborough), Massachusetts - EUA",
                "11/05/2002",
                "Sede histórica de grandes dinastias da NFL com o New England Patriots, este estádio possui um imponente farol em sua entrada e serve como fortaleza esportiva na região da Nova Inglaterra."
            ),
            listOf(
                "estadio8_dallas",
                "AT&T Stadium",
                "80000",
                "Dallas (Arlington), Texas - EUA",
                "27/05/2009",
                "Uma das maiores e mais luxuosas arenas esportivas do planeta. Conhecido por sua gigantesca tela central suspensa e por sua imensa capacidade de expansão de público, além do imponente teto retrátil."
            ),
            listOf(
                "estadio9_houston",
                "NRG Stadium",
                "72220",
                "Houston, Texas - EUA",
                "24/08/2002",
                "Foi o primeiro estádio da NFL construído com uma cobertura de teto retrátil. É um espaço multiuso super dinâmico, acostumado a receber desde grandes rodeios texanos até finais de Super Bowl."
            ),
            listOf(
                "estadio10_kansas",
                "Arrowhead Stadium",
                "76416",
                "Kansas City, Missouri - EUA",
                "12/08/1972",
                "Oficialmente reconhecido pelo Guinness Book como o estádio aberto mais barulhento do mundo. Possui uma atmosfera mística de arquibancadas pulsantes e uma tradição esportiva riquíssima."
            ),
            listOf(
                "estadio11_miami",
                "Hard Rock Stadium",
                "64767",
                "Miami ( there Gardens), Flórida - EUA",
                "16/08/1987",
                "Um centro global de entretenimento que passou por reformas bilionárias. Além do futebol e NFL, o complexo ao seu redor sedia o circuito de Fórmula 1 do Grande Prêmio de Miami."
            ),
            listOf(
                "estadio12_novayork",
                "MetLife Stadium",
                "82500",
                "Nova York (East Rutherford), Nova Jersey - EUA",
                "10/04/2010",
                "Localizado na região metropolitana de Nova York, é o gigantesco palco escolhido para sediar a grande final da Copa do Mundo de 2026, unindo tecnologia de iluminação externa personalizável."
            ),
            listOf(
                "estadio13_filadelfia",
                "Lincoln Financial Field",
                "69796",
                "Filadélfia, Pennsylvania - EUA",
                "03/08/2003",
                "Carinhosamente chamado de 'The Linc', destaca-se pelo seu compromisso ecológico, gerando grande parte de sua própria energia através de painéis solares e turbinas eólicas instaladas na estrutura."
            ),
            listOf(
                "estadio14_sanfrancisco",
                "Levis Stadium",
                "68500",
                "San Francisco (Santa Clara), Califórnia - EUA",
                "17/07/2014",
                "Localizado no coração do Vale do Silício, é um dos estádios tecnologicamente mais avançados do mundo, com foco em sustentabilidade (Certificação LEED Gold) e alta conectividade de dados."
            ),
            listOf(
                "estadio15_seattle",
                "Lumen Field",
                "69000",
                "Seattle, Washington - EUA",
                "28/07/2002",
                "Famoso pelo seu design acústico em formato de ferradura que amplifica o som da torcida. Oferece uma vista belíssima do horizonte urbano do centro de Seattle e é famoso pela paixão local por futebol."
            )
        )

        // Loop que insere cada estádio no banco de dados de maneira limpa
        estadios.forEachIndexed { index, info ->
            val codigo = 202601 + index // Ex: 202601, 202602...
            val imagem = info[0]
            val nome = info[1].replace("'", "''") // Trata aspas simples no nome (ex: Levi's)
            val capacidade = info[2].toInt()
            val local = info[3]
            val fundacao = info[4]
            val descricao = info[5].replace("'", "''") // Trata aspas simples na descrição
            val linkMaps = "https://www.google.com/maps/search/?api=1&query=${info[1].replace(" ", "+")}"

            val sql = """
            INSERT INTO Estadios (codigo_estadio, nome_estadio, descricao, capacidade, local, data_fundacao, imagem, link_maps)
            VALUES ($codigo, '$nome', '$descricao', $capacidade, '$local', '$fundacao', '$imagem', '$linkMaps');
        """.trimIndent()

            db.execSQL(sql)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Remove as tabelas na ordem inversa da criação por conta das chaves estrangeiras
        db.execSQL("DROP TABLE IF EXISTS \"$TABELA_CONFIGURACOES\"")
        db.execSQL("DROP TABLE IF EXISTS \"$TABELA_LINGUAS\"")
        db.execSQL("DROP TABLE IF EXISTS \"$TABELA_ESTADIOS\"")
        onCreate(db)
    }
}