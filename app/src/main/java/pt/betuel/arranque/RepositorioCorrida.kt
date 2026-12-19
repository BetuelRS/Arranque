package pt.betuel.arranque

import android.location.Location
import android.os.SystemClock
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// "object": só existe um, partilhado pela app toda (o serviço escreve, o ecrã lê).
object RepositorioCorrida {
    // Privado e mutável: só este objeto o altera.
    private val _percurso = MutableStateFlow<List<LatLng>>(emptyList())
    // Público e só de leitura: o ecrã observa este.
    val percurso: StateFlow<List<LatLng>> = _percurso.asStateFlow()

    private val _distancia = MutableStateFlow<Float>(0F)
    val distancia: StateFlow<Float> = _distancia.asStateFlow()

    var inicio = 0L
    private var ultima: Location? = null

    fun adicionar(location: Location) {
        if (location.accuracy > 20f) return

        ultima?.let {
            _distancia.value += it.distanceTo(location)
        }

        ultima = location

        _percurso.value += LatLng(
            location.latitude,
            location.longitude
        )
    }

    // true enquanto o serviço está a gravar; o ecrã usa-o para mostrar Iniciar ou Parar.
    private val _aGravar = MutableStateFlow(false)
    val aGravar: StateFlow<Boolean> = _aGravar.asStateFlow()

    // Chamado pelo serviço ao arrancar: começa uma corrida nova, com o percurso vazio.
    fun iniciar() {
        _distancia.value = 0F
        ultima = null;
        inicio = SystemClock.elapsedRealtime()
        _percurso.value = emptyList()
        _aGravar.value = true
    }

    // Chamado pelo serviço ao parar. O percurso fica, para se ver no mapa.
    fun parar() {
        _aGravar.value = false
    }
}