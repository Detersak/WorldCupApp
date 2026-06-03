package br.uniceub.cc.myapplication.dataclasses

data class Configuracao(
    var id: Long? = null,
    var idLingua: Long = 0 // Chave estrangeira que aponta para o ID da Língua
)