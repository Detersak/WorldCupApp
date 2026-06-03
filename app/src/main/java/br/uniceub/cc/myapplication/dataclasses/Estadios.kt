package br.uniceub.cc.myapplication.dataclasses

data class Estadio(
    val id: Long = 0,
    val codigoEstadio: Int,
    val nomeEstadio: String,
    val descricao: String,
    val capacidade: Int,
    val local: String,
    val dataFundacao: String,
    val imagem: String,
    val linkMaps: String? = null
)