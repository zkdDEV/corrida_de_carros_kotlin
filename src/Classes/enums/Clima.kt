package Classes.enums

enum class Clima(val multiplicadorVelocidade: Double, val multiplicadorHabilidade: Double) {
    ENSOLARADO(0.04, 0.01),
    CHUVA(0.06, 0.03),
    NEBLINA(0.08,0.05),
    TEMPESTADE(0.12, 0.1)
}