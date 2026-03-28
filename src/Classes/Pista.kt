package Classes

import Classes.enums.Clima
import Classes.enums.Status
import kotlin.random.Random

data class Pista (
    val listaDeCarrosAtivos: MutableList<Carro>,
    val listaDeCarrosParticipantes : MutableList<Carro>,
    var listaDePosicoes : ArrayDeque<Carro>,
    val voltas: Int,
    var clima: Clima,
){

    fun mudancaDeClima() {
        val numeroSorteado = Random.nextInt(1, 5)
        when (numeroSorteado) {
            1 -> clima = Clima.ENSOLARADO
            2 -> clima = Clima.CHUVA
            3 -> clima = Clima.NEBLINA
            4 -> clima = Clima.TEMPESTADE
        }
    }

    fun imprimirParticipantes() {
        for (carro in listaDeCarrosParticipantes) {
            if(carro.status == Status.ATIVO) {
                print("Pontuação: %.2f | Carro: ${carro.nome} | ".format(carro.pontosDeDesempenho))
                carro.piloto.apresentarPiloto()
            }
        }
    }

    fun atualizarPosicoes() {
        listaDePosicoes.clear()

        val carrosOrdenados = listaDeCarrosParticipantes
            .sortedByDescending { it.pontosDeDesempenho }

        for (carro in carrosOrdenados) {
            listaDePosicoes.add(carro)
        }
    }

    fun imprimirPodio() {
        atualizarPosicoes()

        println("=".repeat(100))
        println("🏆 RESULTADO FINAL DA CORRIDA 🏆")
        println("=".repeat(100))

        if (listaDePosicoes.isEmpty()) {
            println("Não há carros classificados.")
            return
        }

        if (listaDePosicoes.size >= 1) {
            val primeiro = listaDePosicoes[0]
            println("1° Lugar: ${primeiro.nome} | Piloto: ${primeiro.piloto.nome} | Pontos: %.2f".format(primeiro.pontosDeDesempenho))
        }

        if (listaDePosicoes.size >= 2) {
            val segundo = listaDePosicoes[1]
            println("2° Lugar: ${segundo.nome} | Piloto: ${segundo.piloto.nome} | Pontos: %.2f".format(segundo.pontosDeDesempenho))
        }

        if (listaDePosicoes.size >= 3) {
            val terceiro = listaDePosicoes[2]
            println("3° Lugar: ${terceiro.nome} | Piloto: ${terceiro.piloto.nome} | Pontos: %.2f".format(terceiro.pontosDeDesempenho))
        }

        println("=".repeat(100))
    }

}