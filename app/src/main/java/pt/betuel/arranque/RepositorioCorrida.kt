package pt.betuel.arranque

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

    fun adicionar(ponto: LatLng) {
        _percurso.update { it + ponto } // lista nova, como já fazias no ecrã
    }

    // true enquanto o serviço está a gravar; o ecrã usa-o para mostrar Iniciar ou Parar.
    private val _aGravar = MutableStateFlow(false)
    val aGravar: StateFlow<Boolean> = _aGravar.asStateFlow()

    // Chamado pelo serviço ao arrancar: começa uma corrida nova, com o percurso vazio.
    fun iniciar() {
        _percurso.value = emptyList()
        _aGravar.value = true
    }

    // Chamado pelo serviço ao parar. O percurso fica, para se ver no mapa.
    fun parar() {
        _aGravar.value = false
    }
}