package pt.betuel.arranque.corrida

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationAvailability
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.launch
import pt.betuel.arranque.ArranqueApp
import pt.betuel.arranque.MainActivity
import pt.betuel.arranque.R
import pt.betuel.arranque.ui.formatarTempo

// Serviço em primeiro plano que grava a corrida, mesmo com o ecrã bloqueado.
class ServicoCorrida : Service() {

    private companion object {
        const val ID_CANAL = "corrida"
        const val ID_NOTIFICACAO = 1
        // Ação do botão "Parar" da notificação (começa pelo pacote, como manda a convenção).
        const val ACAO_PARAR = "pt.betuel.arranque.PARAR_CORRIDA"
        // De quanto em quanto tempo a notificação é atualizada, em milissegundos.
        const val INTERVALO_NOTIFICACAO = 5000L

        const val INTERVALO_GRAVACAO = 10000L
    }

    // Handler: marca tarefas para correr mais tarde na thread principal.
    private val handler = Handler(Looper.getMainLooper())

    // Tarefa que atualiza a notificação e volta a marcar-se para daqui a 5 s (repete-se sozinha).
    private val atualizadorNotificacao = object : Runnable {
        override fun run() {
            atualizarNotificacao()
            handler.postDelayed(this, INTERVALO_NOTIFICACAO)
        }
    }

    private val gravador = object : Runnable {
        override fun run() {
            gravar(terminada = false)
            handler.postDelayed(this, INTERVALO_GRAVACAO)
        }
    }
    // Ficam na classe (e não dentro do onStartCommand) porque o onDestroy também os usa.
    private lateinit var cliente: FusedLocationProviderClient

    private val callback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            for (location in result.locations) {
                RepositorioCorrida.adicionar(location)
            }
        }
        // O Android avisa quando a localização fica ou deixa de estar disponível
        // (por exemplo, quando é desligada a meio da corrida).
        override fun onLocationAvailability(availability: LocationAvailability) {
            RepositorioCorrida.atualizarSinal(availability.isLocationAvailable)
        }
    }

    // Obrigatório: serve para "ligar" um ecrã ao serviço. Não usamos, por isso null.
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 0) Carregou-se em "Parar" na notificação: o serviço para-se a si próprio.
        // O stopSelf faz o Android chamar o onDestroy, que desliga o GPS e o Handler.
        if (intent?.action == ACAO_PARAR) {
            stopSelf()
            return START_NOT_STICKY
        }

        // 1) Passar a primeiro plano: tem de ser logo, senão a app vai abaixo.
        ServiceCompat.startForeground(
            this, ID_NOTIFICACAO, criarNotificacao("À procura de sinal GPS…"),
            ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
        )

        // 2) Sem permissão não há GPS: o serviço para-se a si próprio.
        val temPermissao = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        if (!temPermissao) {
            stopSelf()
            return START_NOT_STICKY
        }

        // 3) Corrida nova e pedido de posições ao GPS.
        RepositorioCorrida.iniciar()
        cliente = LocationServices.getFusedLocationProviderClient(this)
        cliente.requestLocationUpdates(criarPedidoGps(), callback, Looper.getMainLooper())

        // 4) Começa a atualizar a notificação (o Runnable volta a marcar-se de 5 em 5 s).
        // O removeCallbacks antes evita ficarem dois a correr se o serviço for iniciado outra vez.
        handler.removeCallbacks(atualizadorNotificacao)
        handler.post(atualizadorNotificacao)
        handler.removeCallbacks(gravador)
        handler.postDelayed(gravador,INTERVALO_GRAVACAO)

        // Se o Android matar o serviço, não o recria sozinho.
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        // Para de atualizar a notificação.
        handler.removeCallbacks(atualizadorNotificacao)
        // Cancela as gravações de 10 em 10 s.
        handler.removeCallbacks(gravador)
        // Última gravação, antes do parar(): depois dele já não há corrida para guardar.
        gravar(terminada = true)
        // Como no onDispose: parar o GPS. O "if" evita erro se o cliente nunca foi criado.
        if (::cliente.isInitialized) {
            cliente.removeLocationUpdates(callback)
        }


        RepositorioCorrida.parar()
        super.onDestroy()
    }

    //Gravar corrida
    private fun gravar(terminada: Boolean){
        val corrida = RepositorioCorrida.paraGuardar(terminada) ?: return
        val app = application as ArranqueApp
        app.escopo.launch {
            app.baseDados.corridaDao().guardar(corrida)
        }
    }

    // Notificação fixa que o Android obriga a mostrar enquanto o serviço corre.
    // Recebe o texto a mostrar; o resto (canal, toque, botão Parar) é sempre igual.
    private fun criarNotificacao(texto: String): Notification {
        // Canal: obrigatório desde o Android 8. LOW = sem som.
        // Criar um canal que já existe não faz nada, por isso pode ser chamado muitas vezes.
        val canal = NotificationChannel(
            ID_CANAL, "Corrida em curso", NotificationManager.IMPORTANCE_LOW
        )
        getSystemService(NotificationManager::class.java).createNotificationChannel(canal)

        // Tocar na notificação abre a app. CLEAR_TOP + SINGLE_TOP: se a app já estiver
        // aberta, volta ao ecrã que existe em vez de criar outro por cima.
        val intentAbrir = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        // PendingIntent: um Intent "guardado" que o sistema usa mais tarde, em nome da app.
        // IMMUTABLE: o sistema não o pode alterar (obrigatório desde o Android 12).
        val abrir = PendingIntent.getActivity(this, 0, intentAbrir, PendingIntent.FLAG_IMMUTABLE)

        // Botão "Parar": envia ao próprio serviço um Intent com a ação ACAO_PARAR,
        // que o onStartCommand reconhece.
        val intentParar = Intent(this, ServicoCorrida::class.java).setAction(ACAO_PARAR)
        val parar = PendingIntent.getService(this, 1, intentParar, PendingIntent.FLAG_IMMUTABLE)

        return NotificationCompat.Builder(this, ID_CANAL)
            .setContentTitle("Corrida em curso")
            .setContentText(texto)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentIntent(abrir)                                  // tocar = abrir a app
            .addAction(android.R.drawable.ic_media_pause, "Parar", parar)
            .setOngoing(true)                                         // não se apaga com o dedo
            .setOnlyAlertOnce(true)                                   // atualizar não volta a "tocar"
            .build()
    }

    // Chamado de 5 em 5 s pelo Runnable: escreve os dados atuais na notificação.
    private fun atualizarNotificacao() {
        val agora = SystemClock.elapsedRealtime()
        val inicio = RepositorioCorrida.inicio
        val tempo = if (inicio == 0L) 0L else agora - inicio
        val dados = "%.2f km · %s".format(
            RepositorioCorrida.distancia.value / 1000, formatarTempo(tempo)
        )

        // Sem sinal, o aviso vem primeiro: é o mais importante de saber.
        val texto = when (RepositorioCorrida.estadoGps(agora)) {
            EstadoGps.A_PROCURAR -> "À procura de sinal GPS…"
            EstadoGps.PERDIDO -> "Sinal GPS perdido · $dados"
            EstadoGps.BOM -> dados
        }

        // notify com o mesmo ID substitui a notificação que já existe (não cria outra).
        getSystemService(NotificationManager::class.java)
            .notify(ID_NOTIFICACAO, criarNotificacao(texto))
    }



}
