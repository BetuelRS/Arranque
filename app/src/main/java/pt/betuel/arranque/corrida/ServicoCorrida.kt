package pt.betuel.arranque.corrida

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import pt.betuel.arranque.R

// Serviço em primeiro plano que grava a corrida, mesmo com o ecrã bloqueado.
class ServicoCorrida : Service() {

    private companion object {
        const val ID_CANAL = "corrida"
        const val ID_NOTIFICACAO = 1
    }

    // Ficam na classe (e não dentro do onStartCommand) porque o onDestroy também os usa.
    private lateinit var cliente: FusedLocationProviderClient

    private val callback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            for (location in result.locations) {
                RepositorioCorrida.adicionar(location)
            }
        }
    }

    // Obrigatório: serve para "ligar" um ecrã ao serviço. Não usamos, por isso null.
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 1) Passar a primeiro plano: tem de ser logo, senão a app vai abaixo.
        ServiceCompat.startForeground(
            this, ID_NOTIFICACAO, criarNotificacao(), ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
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

        // Se o Android matar o serviço, não o recria sozinho.
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        // Como no onDispose: parar o GPS. O "if" evita erro se o cliente nunca foi criado.
        if (::cliente.isInitialized) {
            cliente.removeLocationUpdates(callback)
        }
        RepositorioCorrida.parar()
        super.onDestroy()
    }

    // Notificação fixa que o Android obriga a mostrar enquanto o serviço corre.
    private fun criarNotificacao(): Notification {
        // Canal: obrigatório desde o Android 8. LOW = sem som.
        val canal = NotificationChannel(
            ID_CANAL, "Corrida em curso", NotificationManager.IMPORTANCE_LOW
        )
        getSystemService(NotificationManager::class.java).createNotificationChannel(canal)

        return NotificationCompat.Builder(this, ID_CANAL)
            .setContentTitle("A gravar corrida")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setOngoing(true)
            .build()
    }
}
