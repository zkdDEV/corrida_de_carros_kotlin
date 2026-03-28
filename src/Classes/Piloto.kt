package Classes

data class Piloto (
    var nome: String,
    var idade: Int,
    var habilidade: Int
) {

    fun apresentarPiloto() {
        println("Piloto: $nome | Idade: $idade | Nível Habilidade: $habilidade")
    }
}