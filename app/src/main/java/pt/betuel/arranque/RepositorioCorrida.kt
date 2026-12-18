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
}