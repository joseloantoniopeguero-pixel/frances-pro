package com.francespro.app

import android.app.Activity
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun PantallaHablar() {
    var seccion by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Cabecera("Hablar", "Formular frases rápido, en el momento")
        FilaChips {
            listOf("🔀 Orden de la frase", "💬 Situaciones", "🧱 Moldes", "👂 Acuerdos que se oyen").forEachIndexed { i, t -> Chip(t, seccion == i) { seccion = i } }
        }
        Column(Modifier.padding(horizontal = 16.dp)) {
            AvisoVoz()
            when (seccion) {
                0 -> SeccionOrden()
                1 -> SeccionSituaciones()
                2 -> SeccionMoldes()
                else -> SeccionAcuerdos()
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

// ------------------------------------------------------------------ situaciones

@Composable
fun SeccionSituaciones() {
    val ctx = LocalContext.current
    var lugar by remember { mutableStateOf<String?>(null) }
    val lista = Situaciones.todas.filter { lugar == null || it.lugar == lugar }
    var idx by remember(lugar) { mutableIntStateOf(0) }
    val s = lista[idx.coerceIn(0, lista.size - 1)]
    var resultado by remember(lugar, idx) { mutableStateOf<Comparar.Mejor?>(null) }
    var pista by remember(lugar, idx) { mutableStateOf(false) }
    var verRespuestas by remember(lugar, idx) { mutableStateOf(false) }
    var reloj by remember(lugar, idx) { mutableIntStateOf(10) }
    var relojActivo by remember(lugar, idx) { mutableStateOf(false) }

    val escuchar = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        relojActivo = false
        if (r.resultCode == Activity.RESULT_OK) {
            val alts = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS).orEmpty()
            resultado = Comparar.mejorModelo(s.respuestas, alts)
            verRespuestas = true
        }
    }

    LaunchedEffect(relojActivo) {
        while (relojActivo && reloj > 0) { delay(1000); reloj-- }
    }

    Text(
        "Lee la idea en español y dila en francés en voz alta, sin escribirla. Hay varias formas correctas: te comparo con la más parecida a la tuya.",
        color = Gris, fontSize = 13.sp, modifier = Modifier.padding(vertical = 4.dp)
    )
    Row(Modifier.padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Chip("Todas", lugar == null) { lugar = null }
    }
    Row(Modifier.padding(bottom = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Situaciones.todas.map { it.lugar }.distinct().take(4).forEach { l -> Chip(l, lugar == l) { lugar = l } }
    }
    Row(Modifier.padding(bottom = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Situaciones.todas.map { it.lugar }.distinct().drop(4).forEach { l -> Chip(l, lugar == l) { lugar = l } }
    }

    Tarjeta {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${s.lugar.uppercase()} · ${idx + 1}/${lista.size}", color = Rojo, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            if (relojActivo) Text("⏱ $reloj s", color = if (reloj <= 3) Rojo else Azul, fontWeight = FontWeight.Bold)
        }
        Text(s.idea, fontSize = 19.sp, color = Tinta, fontWeight = FontWeight.SemiBold, lineHeight = 26.sp, modifier = Modifier.padding(vertical = 8.dp))
        if (pista && resultado == null) {
            val inicio = s.respuestas.first().split(" ").take(3).joinToString(" ")
            Text("💡 Empieza así: «$inicio…»", color = Azul, fontSize = 15.sp, fontStyle = FontStyle.Italic)
        }
        Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Boton("🎙️ Responder", Modifier.weight(1f), Rojo) {
                try { escuchar.launch(intentEscuchar("Parle en français")) } catch (e: Exception) {
                    Toast.makeText(ctx, "Tu teléfono no tiene reconocimiento de voz", Toast.LENGTH_LONG).show()
                }
            }
            BotonSec("⏱ Reto") { reloj = 10; relojActivo = true }
            BotonSec("💡") { pista = true }
        }
        if (relojActivo) Text("Tienes 10 segundos para empezar a hablar, como en una conversación real.", color = Gris, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
        if (!relojActivo && reloj == 0 && resultado == null) Text("Se acabó el tiempo. No pasa nada: pulsa 🎙️ e inténtalo igual.", color = Naranja, fontSize = 13.sp, modifier = Modifier.padding(top = 4.dp))

        resultado?.let { r ->
            Spacer(Modifier.height(10.dp))
            Puntos(r.puntos)
            Text("Entendí: «${r.oido}»", color = Gris, fontSize = 14.sp, fontStyle = FontStyle.Italic)
            Text("Comparado con:", color = Gris, fontSize = 13.sp, modifier = Modifier.padding(top = 6.dp))
            FraseCorregida(r.palabras, mostrarTuya = false)
            if (r.puntos < 60) {
                Text(
                    "Puede que tu frase sea correcta pero distinta de las del modelo. Compárala con las respuestas de abajo: si dice lo mismo, ¡vale!",
                    color = Naranja, fontSize = 13.sp, modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
        if (verRespuestas || resultado != null) {
            Text("Formas de decirlo", fontWeight = FontWeight.Bold, color = Azul, modifier = Modifier.padding(top = 12.dp))
            s.respuestas.forEach { rsp ->
                Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Altavoz(rsp)
                    Text(rsp, fontSize = 15.sp, color = Tinta, modifier = Modifier.padding(start = 8.dp))
                }
            }
        } else {
            Box(Modifier.padding(top = 8.dp)) { BotonSec("👁 Ver cómo se dice") { verRespuestas = true } }
        }
    }
    Row(Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        BotonSec("◀ Anterior", Modifier.weight(1f)) { if (idx > 0) idx-- }
        Boton("Siguiente ▶", Modifier.weight(1f)) { if (idx < lista.size - 1) idx++ else idx = 0 }
    }
}

// ------------------------------------------------------------------ moldes

@Composable
fun SeccionMoldes() {
    val ctx = LocalContext.current
    var abierto by remember { mutableStateOf<String?>(Moldes.todos.first().funcion) }
    var grabando by remember { mutableStateOf<String?>(null) }
    val resultados = remember { mutableStateMapOf<String, Pair<String, List<Palabra>>>() }
    val escuchar = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        val f = grabando ?: return@rememberLauncherForActivityResult
        if (r.resultCode == Activity.RESULT_OK) {
            val alts = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS).orEmpty()
            Comparar.mejor(f, alts)?.let { resultados[f] = it }
        }
        grabando = null
    }

    Text(
        "Los nativos no construyen cada frase desde cero: usan bloques fijos. Apréndete estos moldes de memoria repitiéndolos en voz alta, y solo tendrás que rellenar el final.",
        color = Gris, fontSize = 13.sp, modifier = Modifier.padding(vertical = 4.dp)
    )
    Moldes.todos.forEach { m ->
        val ab = abierto == m.funcion
        Tarjeta(onClick = { abierto = if (ab) null else m.funcion }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("${m.icono}  ${m.funcion}", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Azul, modifier = Modifier.weight(1f))
                Text(if (ab) "▲" else "▼", color = Gris)
            }
            if (ab) {
                m.estructuras.forEach { e ->
                    Text("▸ $e", fontSize = 16.sp, color = Rojo, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 6.dp))
                }
                Text("Repite en voz alta", color = Gris, fontSize = 13.sp, modifier = Modifier.padding(top = 10.dp))
                m.ejemplos.forEach { ej ->
                    Column(Modifier.padding(top = 8.dp)) {
                        Text(ej, fontSize = 15.sp, color = Tinta)
                        Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Altavoz(ej)
                            Altavoz(ej, lento = true)
                            BotonSec("🎙️ Repetir", Modifier.weight(1f)) {
                                grabando = ej
                                try { escuchar.launch(intentEscuchar("Répète la phrase")) } catch (e: Exception) {
                                    grabando = null
                                    Toast.makeText(ctx, "Tu teléfono no tiene reconocimiento de voz", Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                        resultados[ej]?.let { (oido, palabras) ->
                            Puntos(Comparar.puntos(palabras, false))
                            FraseCorregida(palabras, mostrarTuya = false)
                            Text("Entendí: «$oido»", color = Gris, fontSize = 13.sp, fontStyle = FontStyle.Italic)
                        }
                    }
                }
            }
        }
    }
}

// ------------------------------------------------------------------ acuerdos que se oyen

@Composable
fun SeccionAcuerdos() {
    var par by remember { mutableStateOf(AcuerdosOidos.pares.random()) }
    var oida by remember { mutableStateOf<String?>(null) }
    var elegida by remember { mutableStateOf<String?>(null) }
    var bien by remember { mutableIntStateOf(0) }
    var total by remember { mutableIntStateOf(0) }

    fun nueva() {
        par = AcuerdosOidos.pares.random()
        val f = if (Math.random() < 0.5) par.first else par.second
        oida = f
        elegida = null
        Voz.decir(f)
    }

    Tarjeta {
        Text("👂 Lo importante al hablar", fontWeight = FontWeight.Bold, color = Azul)
        Text(AcuerdosOidos.explicacion, fontSize = 14.sp, color = Tinta, lineHeight = 20.sp, modifier = Modifier.padding(top = 6.dp))
    }
    Text("¿Cuál oíste?", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 10.dp))
    Tarjeta {
        if (oida == null) {
            Boton("▶ Empezar", Modifier.fillMaxWidth()) { nueva() }
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Altavoz(oida!!)
                Text("  Escucha y elige", color = Gris)
            }
            listOf(par.first, par.second).forEach { op ->
                val color = when {
                    elegida == null -> Azul
                    op == oida -> Verde
                    op == elegida -> Rojo
                    else -> Gris
                }
                Boton(op, Modifier.fillMaxWidth().padding(top = 8.dp), color) {
                    if (elegida == null) { elegida = op; total++; if (op == oida) bien++ }
                }
            }
            Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Aciertos: $bien / $total", color = Gris, modifier = Modifier.weight(1f))
                if (elegida != null) BotonSec("Siguiente ▶") { nueva() }
            }
        }
    }
    Text("Escucha la diferencia", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 10.dp))
    AcuerdosOidos.pares.forEach { (m, f) ->
        Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            BotonSec("🔊 $m", Modifier.weight(1f)) { Voz.decir(m) }
            BotonSec("🔊 $f", Modifier.weight(1f)) { Voz.decir(f) }
        }
    }
}


// ------------------------------------------------------------------ orden de la frase

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun SeccionOrden() {
    val ctx = LocalContext.current
    var idx by remember { mutableIntStateOf(0) }
    val (es, fr) = Orden.ejercicios[idx]
    val piezas = remember(idx) { Orden.piezas(fr) }
    val barajadas = remember(idx) {
        var b = piezas.indices.shuffled()
        if (piezas.size > 1) while (b == piezas.indices.toList()) b = piezas.indices.shuffled()
        b
    }
    val elegidas = remember(idx) { androidx.compose.runtime.mutableStateListOf<Int>() }
    var comprobado by remember(idx) { mutableStateOf<Boolean?>(null) }
    var verSolucion by remember(idx) { mutableStateOf(false) }
    var reglaAbierta by remember { mutableStateOf<String?>(null) }
    var dicho by remember(idx) { mutableStateOf<Comparar.Mejor?>(null) }
    val escuchar = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK) {
            val alts = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS).orEmpty()
            dicho = Comparar.mejorModelo(listOf(fr), alts)
        }
    }

    Text(
        "Si piensas en español y traduces palabra por palabra, el orden sale mal. Estas son las 6 diferencias que más cuentan. Luego practica ordenando frases.",
        color = Gris, fontSize = 13.sp, modifier = Modifier.padding(vertical = 4.dp)
    )

    // Ejercicio de ordenar
    Tarjeta {
        Text("ORDENA LA FRASE · ${idx + 1}/${Orden.ejercicios.size}", color = Rojo, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text("🇪🇸 $es", fontSize = 18.sp, color = Tinta, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(vertical = 8.dp))

        // Frase construida
        androidx.compose.foundation.layout.FlowRow(
            Modifier.fillMaxWidth().padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (elegidas.isEmpty()) Text("Toca las palabras en orden…", color = Gris, fontSize = 14.sp, fontStyle = FontStyle.Italic)
            elegidas.toList().forEach { i ->
                val c = when (comprobado) { true -> Verde; false -> Rojo; null -> Azul }
                Boton(piezas[i], color = c) { if (comprobado != true) { elegidas.remove(i); comprobado = null } }
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).padding(vertical = 0.dp))
        // Piezas disponibles
        androidx.compose.foundation.layout.FlowRow(
            Modifier.fillMaxWidth().padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            barajadas.filter { it !in elegidas }.forEach { i ->
                BotonSec(piezas[i]) { if (comprobado != true) { elegidas.add(i); comprobado = null } }
            }
        }
        Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Boton("✓ Comprobar", Modifier.weight(1f), Verde) {
                comprobado = elegidas.map { piezas[it] } == piezas
            }
            BotonSec("↺") { elegidas.clear(); comprobado = null }
            BotonSec("👁") { verSolucion = true }
        }
        when (comprobado) {
            true -> Text("✓ ¡Correcto!", color = Verde, fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.padding(top = 8.dp))
            false -> Text("Casi. Revisa el orden: pronombres, negación o adjetivos.", color = Rojo, fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp))
            null -> {}
        }
        if (comprobado == true || verSolucion) {
            Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Altavoz(fr)
                Text(fr, fontSize = 17.sp, color = Azul, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
            }
            Text("Ahora dila en voz alta, sin mirar:", color = Gris, fontSize = 13.sp, modifier = Modifier.padding(top = 8.dp))
            Box(Modifier.padding(top = 4.dp)) {
                Boton("🎙️ Decirla", color = Rojo) {
                    try { escuchar.launch(intentEscuchar("Dis la phrase")) } catch (e: Exception) {
                        Toast.makeText(ctx, "Tu teléfono no tiene reconocimiento de voz", Toast.LENGTH_LONG).show()
                    }
                }
            }
            dicho?.let { d ->
                Puntos(d.puntos)
                FraseCorregida(d.palabras, mostrarTuya = false)
                Text("Entendí: «${d.oido}»", color = Gris, fontSize = 13.sp, fontStyle = FontStyle.Italic)
            }
        }
    }
    Row(Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        BotonSec("◀ Anterior", Modifier.weight(1f)) { if (idx > 0) idx-- }
        Boton("Siguiente ▶", Modifier.weight(1f)) { idx = (idx + 1) % Orden.ejercicios.size }
    }

    // Reglas
    Text("Las 6 diferencias de orden", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 8.dp))
    Orden.reglas.forEach { r ->
        val ab = reglaAbierta == r.titulo
        Tarjeta(onClick = { reglaAbierta = if (ab) null else r.titulo }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(r.titulo, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Azul, modifier = Modifier.weight(1f))
                Text(if (ab) "▲" else "▼", color = Gris)
            }
            if (ab) {
                Text(r.explicacion, fontSize = 14.sp, color = Tinta, lineHeight = 20.sp, modifier = Modifier.padding(top = 6.dp))
                r.ejemplos.forEach { (e, f) ->
                    Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Altavoz(f)
                        Column(Modifier.padding(start = 8.dp)) {
                            Text(e, fontSize = 13.sp, color = Gris)
                            Text(f, fontSize = 16.sp, color = Tinta, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}
