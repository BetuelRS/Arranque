package pt.betuel.arranque.corrida

import android.location.Location
import android.os.SystemClock
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.PolyUtil
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import pt.betuel.arranque.dados.Corrida

// "object": só existe um, partilhado pela app toda (o serviço escreve, o ecrã lê).
object RepositorioCorrida {

    // Pontos com precisão pior do que isto (em metros) são ignorados.
    private const val PRECISAO_MAXIMA = 20f
    // Sem pontos bons durante mais do que isto (em milissegundos), o sinal conta como perdido.
    private const val TEMPO_SEM_SINAL = 10_000L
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

    // Se o Android diz que há localização disponível. Quem o atualiza é o serviço.
    private val _sinalDisponivel = MutableStateFlow(true)
    val sinalDisponivel: StateFlow<Boolean> = _sinalDisponivel.asStateFlow()




    // Momento em que a corrida começou (relógio desde o arranque do telemóvel). 0 = nenhuma.
    var inicio = 0L
        private set

    // Data e hora em que a corrida começou (currentTimeMillis). 0 = nenhuma.
    // É outro relógio: o inicio serve para medir o tempo, a data para saber o dia e a hora.
    var data = 0L
        private set
    // Momento do último ponto aceite (mesmo relógio do inicio). 0 = ainda nenhum.

    var ultimoPontoBom = 0L
        private set

    // Último ponto aceite, para calcular a distância até ao seguinte.
    private var ultima: Location? = null

    // Chamado pelo serviço ao arrancar: começa uma corrida nova, com o percurso vazio.
    fun iniciar() {
        _distancia.value = 0f
        ultima = null
        inicio = 0
        data = 0
        _percurso.value = emptyList()
        _aGravar.value = true
        ultimoPontoBom = 0
        _sinalDisponivel.value = true
    }

    // Chamado pelo serviço quando o Android avisa que o sinal ficou (ou deixou de estar) disponível.
    fun atualizarSinal(disponivel: Boolean) {
        _sinalDisponivel.value = disponivel
    }

    // Chamado pelo serviço a cada posição nova do GPS.
    fun adicionar(location: Location) {
        if (location.accuracy > PRECISAO_MAXIMA) return

        if (inicio == 0L) {
            inicio = SystemClock.elapsedRealtime()
            data = System.currentTimeMillis()
        }
        ultimoPontoBom = SystemClock.elapsedRealtime()
        ultima?.let {
            _distancia.value += it.distanceTo(location)
        }
        ultima = location

        _percurso.value += LatLng(location.latitude, location.longitude)
    }

    // Estado do sinal num dado momento. Recebe o "agora" (o mesmo relógio do inicio)
    // em vez de o ler sozinha: assim quem chama decide de quanto em quanto tempo pergunta.
    fun estadoGps(agora: Long): EstadoGps = when {
        inicio == 0L -> EstadoGps.A_PROCURAR
        !_sinalDisponivel.value -> EstadoGps.PERDIDO
        agora - ultimoPontoBom > TEMPO_SEM_SINAL -> EstadoGps.PERDIDO
        else -> EstadoGps.BOM
    }
    // A corrida tal como está neste momento, pronta para a base de dados.
    // Devolve null se não houver nada para guardar.
    fun paraGuardar(terminada: Boolean): Corrida? {
        // Sem corrida a decorrer, ou ainda sem nenhum ponto bom.
        if (!_aGravar.value || inicio == 0L) return null

        return Corrida(
            inicio = data,
            duracao = SystemClock.elapsedRealtime() - inicio,
            distancia = _distancia.value,
            percurso = PolyUtil.encode(_percurso.value),
            terminada = terminada
        )
    }
    // Chamado pelo serviço ao parar. O percurso fica, para se ver no mapa.
    fun parar() {
        _aGravar.value = false
    }
}
