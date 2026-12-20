package pt.betuel.arranque.corrida

// Estado do sinal GPS durante uma corrida.
enum class EstadoGps {
    A_PROCURAR, // ainda não chegou nenhum ponto bom
    BOM,        // os pontos estão a chegar
    PERDIDO     // o Android diz que não há sinal, ou passou muito tempo sem pontos bons
}