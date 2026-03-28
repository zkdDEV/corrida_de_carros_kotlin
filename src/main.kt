import Classes.Carro
import Classes.enums.Clima
import Classes.Piloto
import Classes.Pista
import Classes.enums.Status
import java.lang.Thread.sleep
import kotlin.random.Random

fun main() {

    val pilotoFalcon = Piloto(nome = "Ayrton Senna", habilidade = 87, idade = 32)
    val pilotoVortex = Piloto("Lewis Hamilton", 41,83)
    val pilotoTitan = Piloto(nome = "Max Verstappen", habilidade = 80, idade = 28)

    val falconX1 = Carro(piloto = pilotoFalcon, pontosDeDesempenho = 0.0, nome= "Falcon X1", velocidade = 0.0, aceleracao = 0.0, qualidadeFreio = 90, tanqueCombustivel = 100.00, consumoCombustivel = 12.5, resistencia = 90, status = Status.ATIVO)
    val vortexGT = Carro("Vortex GT",0.0,0.0, 0.0, 85, 100.00, 10.00, 80, pilotoVortex, Status.ATIVO);
    val titanXR = Carro("Titan XR", 0.0,0.0, 0.0, 85, 100.00, 10.00, 80, pilotoTitan, Status.ATIVO);

    val listaDeCarrosParticipantes: MutableList<Carro> = mutableListOf(falconX1, vortexGT, titanXR);
    val listaDeCarroAtivos: MutableList<Carro> = mutableListOf(falconX1, vortexGT, titanXR);
    val listaDePosicoes: ArrayDeque<Carro> = ArrayDeque<Carro> (listaDeCarrosParticipantes.toList())

    val pistaDeCorrida = Pista(listaDeCarroAtivos, listaDeCarrosParticipantes, listaDePosicoes, 4, Clima.ENSOLARADO)

    println("=".repeat(100))
    println("🏁  CAMPEONATO DE CORRIDA KOTLIN 2026  🏁")
    for (volta in 1..pistaDeCorrida.voltas) {
        println("=".repeat(100))
        if(pistaDeCorrida.listaDeCarrosAtivos.isEmpty()) {
            println("Todos os carros tiveram problemas!")
            break;
        }
        println("VOLTA: $volta°")
        println("CLIMA: ${pistaDeCorrida.clima}")
        println("=".repeat(100))
        pistaDeCorrida.imprimirParticipantes();
        println("=".repeat(100))

        // Thread usada apenas para fazer com que o usuário aguarde um tempo para leitura
        val aguardarLeitura = Thread {
            sleep(8000)
        }
        aguardarLeitura.start();
        aguardarLeitura.join();

        for(carro in pistaDeCorrida.listaDeCarrosAtivos) {
            println("-".repeat(100))
            if(carro.status == Status.ATIVO) {
                val velocidadeInicial = carro.velocidade;
                val maximoDeAceleracao = Random.nextDouble(1.0, 51.0);
                val ganhoDeVelocidade = Random.nextDouble(0.0, maximoDeAceleracao);
                val velocidadeFinal = (ganhoDeVelocidade + velocidadeInicial).coerceAtMost(320.0);
                carro.velocidade = velocidadeFinal;
                carro.aceleracao = velocidadeFinal - velocidadeInicial;
                carro.verificarFreios();
                carro.calcularConsumoDeCombustivel();
                val resistenciaEstaEstavel = carro.verificarResistencia();
                carro.pontosDeDesempenho += carro.calcularDesempenho(pistaDeCorrida.clima)
                if(carro.tanqueCombustivel <= 0) {
                    carro.status = Status.DESATIVO
                    println("O carro ${carro.nome} ficou sem combustível! Portanto, ele foi desclassificado!")
                    println("=".repeat(100))
                } else if(carro.resistencia <= 0 || !resistenciaEstaEstavel) {
                    carro.status = Status.DESATIVO
                    println("O carro ${carro.nome} perdeu resistência, capotou e explodiu! Portanto, ele foi desclassificado!")
                    println("=".repeat(100))
                } else {
                    println("O ${carro.nome} está tendo um desempenho de %.2f pontos!".format(carro.pontosDeDesempenho))
                    println("-".repeat(100))
                }


            } else {
                println("O ${carro.nome} está fora da partida com %.2f pontos!".format(carro.pontosDeDesempenho))
                println("-".repeat(100))
            }

            // Thread usada apenas para fazer com que o usuário aguarde um tempo para leitura
            val aguardarLeitura = Thread {
                sleep(3000)
            }
            aguardarLeitura.start();
            aguardarLeitura.join();
        }

        pistaDeCorrida.mudancaDeClima()
    }

    pistaDeCorrida.imprimirPodio()

}