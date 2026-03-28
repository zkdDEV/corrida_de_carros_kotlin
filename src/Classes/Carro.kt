package Classes

import Classes.enums.Clima
import Classes.enums.Status
import kotlin.random.Random

data class Carro (
    var nome: String,
    var pontosDeDesempenho: Double,
    var velocidade: Double,
    var aceleracao: Double,
    var qualidadeFreio: Int,
    var tanqueCombustivel: Double,
    var consumoCombustivel: Double,
    var resistencia: Int,
    var piloto: Piloto,
    var status: Status
) {

    fun calcularDesempenho(clima: Clima): Double {
        val desempenhoVelocidade = velocidade * clima.multiplicadorVelocidade
        val desempenhoAceleracao = aceleracao * 0.5
        val desempenhoHabilidade = piloto.habilidade * clima.multiplicadorHabilidade

        return desempenhoVelocidade + desempenhoAceleracao + desempenhoHabilidade
    }

    fun verificarFreios() {
        val chanceDeEstragar = Random.nextInt(1, 101);
        if(chanceDeEstragar > qualidadeFreio) {
            resistencia -= (chanceDeEstragar - qualidadeFreio)
        }
    }

    fun calcularConsumoDeCombustivel() {
        consumoCombustivel = (velocidade * 0.01) + (aceleracao * 0.05)
        tanqueCombustivel  -= consumoCombustivel;
    }

    fun verificarResistencia(): Boolean{
        val chanceDeQuebra = Random.nextInt(1, 101);
        return resistencia > chanceDeQuebra;
    }

}