package pt.betuel.arranque.ui

// Funções soltas (fora de classes): usam-se em qualquer sítio da app só pelo nome.

// Transforma milissegundos em texto de cronómetro: "01:05" ou "1:02:05".
fun formatarTempo(ms: Long): String {
    val total = ms / 1000              // segundos inteiros (65_000 ms → 65 s)
    val horas = total / 3600           // 3600 s numa hora
    val minutos = (total % 3600) / 60  // o que sobra das horas, em minutos
    val segundos = total % 60          // o que sobra dos minutos

    return if (horas > 0) {
        "%d:%02d:%02d".format(horas, minutos, segundos)
    } else {
        "%02d:%02d".format(minutos, segundos)
    }
}

// Ritmo em minutos por km: "5:30 /km". Com menos de 10 m ainda não faz sentido.
fun formatarRitmo(ms: Long, metros: Float): String {
    if (metros < 10f) return "--:-- /km"

    val segundos = ms / 1000f                    // tempo total em segundos
    val km = metros / 1000f                      // distância em km
    val segundosPorKm = (segundos / km).toLong() // quantos segundos demora cada km

    val minutos = segundosPorKm / 60
    val resto = segundosPorKm % 60
    return "%d:%02d /km".format(minutos, resto)
}