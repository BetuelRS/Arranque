package pt.betuel.arranque.corrida

import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.Priority

// Pedido de localização da corrida: GPS de alta precisão, uma posição de 2 em 2 segundos.
// Está num só sítio porque o serviço (para gravar) e o ecrã (para ver se a localização
// do telemóvel está ligada) têm de usar exatamente o mesmo pedido.
fun criarPedidoGps(): LocationRequest =
    LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 2000L).build()
