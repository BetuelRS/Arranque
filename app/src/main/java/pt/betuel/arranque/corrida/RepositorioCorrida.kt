package pt.betuel.arranque.corrida

import android.location.Location
import android.os.SystemClock
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// "object": só existe um, partilhado pela app toda (o serviço escreve, o ecrã lê).
object RepositorioCorrida {

    // Pontos com precisão pior do que isto (em metros) são ignorados.
    private const val PRECISAO_MAXIMA = 20f

    // Privado e mutável: só este objeto o altera.
    private val _percurso = MutableStateFlow<List<LatLng>>(emptyList())
    // Público e só de leitura: o ecrã observa este.
    val percurso: StateFlow<List<LatLng>> = _percurso.asStateFlow()

    // Distância percorrida, em metros.
    private val _distancia = MutableStateFlow(0f)
    val distancia: StateFlow<Float> = _distancia.asStateFlow()

    // true enquanto o serviço está a gravar; o ecrã usa-o para mostrar Iniciar ou Parar.
    private val _aGravar = MutableStateFlow(false)
    val aGravar: StateFlow<Boolean> = _aGravar.asStateFlow()

    // Momento em que a corrida começou (relógio desde o arranque do telemóvel). 0 = nenhuma.
    var inicio = 0L
        private set

    // Último ponto aceite, para calcular a distância até ao seguinte.
    private var ultima: Location? = null

    // Chamado pelo serviço ao arrancar: começa uma corrida nova, com o percurso vazio.
    fun iniciar() {
        _distancia.value = 0f
        ultima = null
        inicio = SystemClock.elapsedRealtime()
        _percurso.value = emptyList()
        _aGravar.value = true
    }

    // Chamado pelo serviço a cada posição nova do GPS.
    fun adicionar(location: Location) {
        if (location.accuracy > PRECISAO_MAXIMA) return

        ultima?.let {
            _distancia.value += it.distanceTo(location)
        }
        ultima = location

        _percurso.value += LatLng(location.latitude, location.longitude)
    }

    // Chamado pelo serviço ao parar. O percurso fica, para se ver no mapa.
    fun parar() {
        _aGravar.value = false
    }
}
