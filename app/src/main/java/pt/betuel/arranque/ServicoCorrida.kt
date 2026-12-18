package pt.betuel.arranque

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.model.LatLng

class ServicoCorrida : Service() {
    // Ficam na classe (e não dentro do onStartCommand) porque o onDestroy também os usa.

    private lateinit var cliente: FusedLocationProviderClient

    private val callback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            for (location in result.locations) {
                RepositorioCorrida.adicionar(LatLng(location.latitude, location.longitude))
            }
        }
    }

    // Obrigatório: serve para "ligar" um ecrã ao serviço. Não usamos, por isso null.
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 1) Canal: obrigatório desde o Android 8. LOW = sem som.
        val canal = NotificationChannel(
            "corrida", "Corrida em curso", NotificationManager.IMPORTANCE_LOW
        )
        getSystemService(NotificationManager::class.java).createNotificationChannel(canal)

        // 2) A notificação fixa.
        val notificacao = NotificationCompat.Builder(this, "corrida")
            .setContentTitle("A gravar corrida")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setOngoing(true)
            .build()

        // 3) Passar a primeiro plano: tem de ser logo, senão a app vai abaixo.
        ServiceCompat.startForeground(
            this, 1, notificacao, ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
        )

        // 4) Sem permissão não há GPS: o serviço para-se a si próprio.
        val temPermissao = ContextCompat.checkSelfPermission(
            this, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        if (!temPermissao) {
            stopSelf()
            return START_NOT_STICKY
        }

        RepositorioCorrida.iniciar()

        // 5) O mesmo pedido que tens no ecrã.
        cliente = LocationServices.getFusedLocationProviderClient(this)
        val pedido = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 2000L).build()
        cliente.requestLocationUpdates(pedido, callback, Looper.getMainLooper())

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

}