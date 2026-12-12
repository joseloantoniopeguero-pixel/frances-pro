package com.francespro.app

import android.app.Activity
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ------------------------------------------------------------------ PRONUNCIAR

@Composable
fun PantallaPronunciar() {
    val ctx = LocalContext.current
    var sel by remember { mutableStateOf(Sonidos.todos[0]) }
    // Quiz de pares mínimos
    var objetivo by remember(sel.id) { mutableStateOf<String?>(null) }
    var respuesta by remember(sel.id) { mutableStateOf<String?>(null) }
    var aciertos by remember(sel.id) { mutableIntStateOf(0) }
    var intentos by remember(sel.id) { mutableIntStateOf(0) }
    var parActual by remember(sel.id) { mutableStateOf<Pair<String, String>?>(null) }
    // Repetir frases
    var fraseGrabando by remember { mutableStateOf<String?>(null) }
    val resultados = remember { mutableStateMapOf<String, Pair<String, List<Palabra>>>() }

    val escuchar = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        val f = fraseGrabando ?: return@rememberLauncherForActivityResult
        if (r.resultCode == Activity.RESULT_OK) {
            val alts = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS).orEmpty()
            Comparar.mejor(f, alts)?.let { resultados[f] = it }
        }
        fraseGrabando = null
    }

    fun nuevaPregunta() {
        if (sel.pares.isEmpty()) return
        val par = sel.pares.random()
        val palabra = if (Math.random() < 0.5) par.first else par.second
        parActual = par
        objetivo = palabra
        respuesta = null
        Voz.decir(palabra)
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Cabecera("Pronunciación", "Los sonidos que más cuestan a los hispanohablantes")
        FilaChips { Sonidos.todos.forEach { s -> Chip(s.titulo, s.id == sel.id) { sel = s } } }
        Column(Modifier.padding(horizontal = 16.dp)) {
            AvisoVoz()
            Tarjeta {
                Text(sel.titulo, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Azul)
                Text(sel.explicacion, fontSize = 15.sp, color = Tinta, lineHeight = 21.sp, modifier = Modifier.padding(top = 6.dp))
            }

            if (sel.pares.isNotEmpty()) {
                Text("👂 ¿Cuál oíste?", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 10.dp))
                Tarjeta {
                    if (objetivo == null) {
                        Boton("▶ Empezar", Modifier.fillMaxWidth()) { nuevaPregunta() }
                    } else {
                        val par = parActual!!
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Altavoz(objetivo!!)
                            listOf(par.first, par.second).forEach { op ->
                                val color = when {
                                    respuesta == null -> Azul
                                    op == objetivo -> Verde
                                    op == respuesta -> Rojo
                                    else -> Gris
                                }
                                Boton(op, Modifier.weight(1f), color) {
                                    if (respuesta == null) {
                                        respuesta = op
                                        intentos++
                                        if (op == objetivo) aciertos++
                                    }
                                }
                            }
                        }
                        Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Aciertos: $aciertos / $intentos", color = Gris, modifier = Modifier.weight(1f))
                            if (respuesta != null) BotonSec("Siguiente ▶") { nuevaPregunta() }
                        }
                    }
                }
                Text("Pares para practicar (toca para oír)", color = Gris, fontSize = 13.sp, modifier = Modifier.padding(top = 6.dp))
                sel.pares.forEach { (a, b) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BotonSec("🔊 $a", Modifier.weight(1f)) { Voz.decir(a) }
                        BotonSec("🔊 $b", Modifier.weight(1f)) { Voz.decir(b) }
                    }
                }
            }

            Text("🎙️ Escucha y repite", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 14.dp))
            Text("Pulsa 🎙️ y lee la frase en voz alta. Te marco en rojo las palabras que el teléfono no reconoció.", color = Gris, fontSize = 13.sp)
            sel.frases.forEach { f ->
                Tarjeta {
                    Text(f, fontSize = 17.sp, color = Tinta, fontWeight = FontWeight.SemiBold)
                    Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Altavoz(f)
                        Altavoz(f, lento = true)
                        Boton("🎙️ Repetir", Modifier.weight(1f), Rojo) {
                            fraseGrabando = f
                            try { escuchar.launch(intentEscuchar("Lis la phrase à voix haute")) } catch (e: Exception) {
                                fraseGrabando = null
                                Toast.makeText(ctx, "Tu teléfono no tiene reconocimiento de voz", Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                    resultados[f]?.let { (oido, palabras) ->
                        Spacer(Modifier.height(8.dp))
                        Puntos(Comparar.puntos(palabras, false))
                        FraseCorregida(palabras, mostrarTuya = false)
                        Text("Entendí: «$oido»", color = Gris, fontSize = 13.sp, fontStyle = FontStyle.Italic, modifier = Modifier.padding(top = 6.dp))
                    }
                }
            }
            Text(
                "El reconocimiento de voz es una ayuda, no un juez perfecto: a veces acierta aunque la pronunciación no sea ideal, o falla por ruido. Si una palabra sale en rojo varias veces, ahí está tu sonido a trabajar.",
                color = Gris, fontSize = 12.sp, modifier = Modifier.padding(vertical = 14.dp)
            )
        }
    }
}

// ------------------------------------------------------------------ DICTADO

private val ACENTOS = listOf("é", "è", "ê", "à", "â", "ù", "û", "ç", "ô", "î", "ï", "ë", "œ", "«", "»")

@Composable
fun PantallaDictado() {
    var nivel by remember { mutableStateOf<String?>(null) }
    val lista = Dictados.todos.filter { nivel == null || it.nivel == nivel }
    var idx by remember(nivel) { mutableIntStateOf(0) }
    var texto by remember(nivel, idx) { mutableStateOf(TextFieldValue("")) }
    var corregido by remember(nivel, idx) { mutableStateOf<List<Palabra>?>(null) }
    var verFrase by remember(nivel, idx) { mutableStateOf(false) }
    val d = lista[idx.coerceIn(0, lista.size - 1)]

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Cabecera("Dictado", "Escucha, escribe y aprende la regla")
        FilaChips {
            Chip("Todos", nivel == null) { nivel = null }
            listOf("B1", "B2", "C1").forEach { n -> Chip(n, nivel == n) { nivel = n } }
        }
        Column(Modifier.padding(horizontal = 16.dp)) {
            AvisoVoz()
            Tarjeta {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Dictado ${idx + 1} de ${lista.size} · ${d.nivel}", color = Gris, fontSize = 13.sp, modifier = Modifier.weight(1f))
                }
                Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Boton("🔊 Escuchar", Modifier.weight(1f)) { Voz.decir(d.frase) }
                    Boton("🐢 Lento", Modifier.weight(1f), Color(0xFF3B5BDB)) { Voz.decir(d.frase, lento = true) }
                }
                OutlinedTextField(
                    value = texto, onValueChange = { texto = it },
                    label = { Text("Escribe lo que oyes") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
                )
                Row(Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    ACENTOS.forEach { a ->
                        Box(
                            Modifier.size(38.dp).clip(RoundedCornerShape(8.dp)).background(AzulClaro).clickable {
                                val t = texto.text
                                val ini = texto.selection.start.coerceIn(0, t.length)
                                val fin = texto.selection.end.coerceIn(0, t.length)
                                val nuevo = t.substring(0, ini) + a + t.substring(fin)
                                texto = TextFieldValue(nuevo, TextRange(ini + a.length))
                            },
                            contentAlignment = Alignment.Center
                        ) { Text(a, fontSize = 17.sp, color = Azul, fontWeight = FontWeight.Bold) }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Boton("✓ Corregir", Modifier.weight(1f), Verde) { corregido = Comparar.alinear(d.frase, texto.text) }
                    BotonSec("👁 Ver") { verFrase = !verFrase }
                }
                if (verFrase && corregido == null) Text(d.frase, fontSize = 17.sp, color = Azul, modifier = Modifier.padding(top = 8.dp))
            }
            corregido?.let { c ->
                Tarjeta {
                    Puntos(Comparar.puntos(c))
                    FraseCorregida(c, mostrarTuya = true)
                    Text("📘 La regla", fontWeight = FontWeight.Bold, color = Azul, modifier = Modifier.padding(top = 12.dp))
                    Text(d.regla, fontSize = 15.sp, color = Tinta, lineHeight = 21.sp)
                }
            }
            Row(Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotonSec("◀ Anterior", Modifier.weight(1f)) { if (idx > 0) idx-- }
                Boton("Siguiente ▶", Modifier.weight(1f)) { if (idx < lista.size - 1) idx++ }
            }
            Text("Consejo: para los acentos también puedes mantener pulsada una letra en el teclado (por ejemplo «e» → é è ê ë).", color = Gris, fontSize = 12.sp, modifier = Modifier.padding(bottom = 16.dp))
        }
    }
}

// ------------------------------------------------------------------ GRAMÁTICA

@Composable
fun PantallaGramatica() {
    var abierta by remember { mutableStateOf<String?>(null) }
    val respuestas = remember { mutableStateMapOf<String, Int>() }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Cabecera("Gramática avanzada", "Lo que más falla a los hispanohablantes en B2–C1")
        Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Gramatica.fichas.forEach { f ->
                val ab = abierta == f.titulo
                Tarjeta(onClick = { abierta = if (ab) null else f.titulo }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(f.titulo, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Azul, modifier = Modifier.weight(1f))
                        val hechas = f.preguntas.indices.count { "${f.titulo}#$it" in respuestas }
                        val bien = f.preguntas.indices.count { respuestas["${f.titulo}#$it"] == f.preguntas[it].correcta }
                        if (hechas > 0) Text("$bien/${f.preguntas.size}", color = if (bien == f.preguntas.size) Verde else Gris, fontWeight = FontWeight.Bold)
                        Text(if (ab) "  ▲" else "  ▼", color = Gris)
                    }
                    if (ab) {
                        Text(f.resumen, fontSize = 15.sp, color = Tinta, lineHeight = 21.sp, modifier = Modifier.padding(top = 8.dp))
                        Text("Ejemplos", fontWeight = FontWeight.Bold, color = Azul, modifier = Modifier.padding(top = 10.dp))
                        f.ejemplos.forEach { e ->
                            Row(Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                                Altavoz(e)
                                Text(e, fontSize = 15.sp, color = Tinta, fontStyle = FontStyle.Italic, modifier = Modifier.padding(start = 8.dp))
                            }
                        }
                        Text("Practica", fontWeight = FontWeight.Bold, color = Azul, modifier = Modifier.padding(top = 12.dp))
                        f.preguntas.forEachIndexed { qi, q ->
                            val k = "${f.titulo}#$qi"
                            val elegida = respuestas[k]
                            Text(q.enunciado, fontSize = 16.sp, color = Tinta, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 10.dp))
                            Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                q.opciones.forEachIndexed { oi, op ->
                                    val color = when {
                                        elegida == null -> Color(0xFF3B5BDB)
                                        oi == q.correcta -> Verde
                                        oi == elegida -> Rojo
                                        else -> Gris
                                    }
                                    Boton(op, Modifier.weight(1f), color) { if (elegida == null) respuestas[k] = oi }
                                }
                            }
                            if (elegida != null) {
                                Text(
                                    (if (elegida == q.correcta) "✓ " else "✗ ") + q.porQue,
                                    color = if (elegida == q.correcta) Verde else Rojo, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                        Box(Modifier.padding(top = 10.dp)) {
                            BotonSec("↺ Repetir ejercicios") { f.preguntas.indices.forEach { respuestas.remove("${f.titulo}#$it") } }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

// ------------------------------------------------------------------ TRAMPAS

@Composable
fun PantallaTrampas() {
    var seccion by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Cabecera("Trampas del español", "Lo que delata a un hispanohablante")
        FilaChips {
            listOf("Falsos amigos", "Género", "Errores típicos").forEachIndexed { i, t -> Chip(t, seccion == i) { seccion = i } }
        }
        Column(Modifier.padding(horizontal = 16.dp)) {
            when (seccion) {
                0 -> Trampas.falsosAmigos.forEach { TarjetaTrampa(it) }
                1 -> SeccionGenero()
                else -> Trampas.errores.forEach { TarjetaTrampa(it) }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun TarjetaTrampa(t: Trampa) {
    Tarjeta {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(t.frances, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Azul, modifier = Modifier.weight(1f))
            Altavoz(t.frances)
        }
        Text("= ${t.significa}", fontSize = 15.sp, color = Tinta, modifier = Modifier.padding(top = 4.dp))
        Text("⚠️ ${t.ojo}", fontSize = 14.sp, color = Rojo, modifier = Modifier.padding(top = 4.dp))
    }
}

/** Separa "la mer" → (la, mer), "l'équipe (f)" → (la, équipe). */
private fun genero(fr: String): Pair<String, String> {
    val limpio = fr.replace(" (f)", "").replace(" (m)", "")
    return when {
        fr.endsWith("(f)") -> "la" to limpio.removePrefix("l'")
        fr.endsWith("(m)") -> "le" to limpio.removePrefix("l'")
        limpio.startsWith("la ") -> "la" to limpio.removePrefix("la ")
        else -> "le" to limpio.removePrefix("le ")
    }
}

@Composable
fun SeccionGenero() {
    var actual by remember { mutableStateOf(Trampas.generos.random()) }
    var elegido by remember { mutableStateOf<String?>(null) }
    var puntos by remember { mutableIntStateOf(0) }
    var total by remember { mutableIntStateOf(0) }
    val (art, palabra) = genero(actual.first)

    Tarjeta {
        Text("¿«le» o «la»?", fontWeight = FontWeight.Bold, color = Azul)
        Text(palabra, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Tinta, modifier = Modifier.padding(top = 6.dp))
        Text("(en español: ${actual.second})", color = Gris, fontSize = 14.sp)
        Row(Modifier.padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("le", "la").forEach { op ->
                val color = when {
                    elegido == null -> Azul
                    op == art -> Verde
                    op == elegido -> Rojo
                    else -> Gris
                }
                Boton(op, Modifier.weight(1f), color) {
                    if (elegido == null) { elegido = op; total++; if (op == art) puntos++ }
                }
            }
        }
        Row(Modifier.padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Aciertos: $puntos / $total", color = Gris, modifier = Modifier.weight(1f))
            if (elegido != null) BotonSec("Siguiente ▶") { actual = Trampas.generos.random(); elegido = null }
        }
    }
    Text("Lista completa", fontWeight = FontWeight.Bold, color = Tinta, fontSize = 16.sp, modifier = Modifier.padding(top = 10.dp))
    Trampas.generos.forEach { (fr, es) ->
        Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(fr, fontWeight = FontWeight.SemiBold, color = Azul, fontSize = 16.sp, modifier = Modifier.weight(1f))
            Text(es, color = Gris, fontSize = 15.sp, modifier = Modifier.weight(1f))
        }
    }
}

// ------------------------------------------------------------------ ESCRIBIR

@Composable
fun PantallaEscribir() {
    val ctx = LocalContext.current
    var cat by remember { mutableStateOf<String?>(null) }
    var abierto by remember { mutableStateOf<String?>(null) }
    val categorias = Modelos.todos.map { it.categoria }.distinct()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Cabecera("Escribir en francés", "Modelos de correos y cartas, y exámenes")
        Text("✉️ Modelos listos para usar", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(start = 16.dp, top = 12.dp))
        Text("Cambia lo que va entre [corchetes] y envíalo.", color = Gris, fontSize = 13.sp, modifier = Modifier.padding(horizontal = 16.dp))
        FilaChips {
            Chip("Todos", cat == null) { cat = null }
            categorias.forEach { c -> Chip(c, cat == c) { cat = c } }
        }
        Column(Modifier.padding(horizontal = 16.dp)) {
            Modelos.todos.filter { cat == null || it.categoria == cat }.forEach { m ->
                val ab = abierto == m.titulo
                Tarjeta(onClick = { abierto = if (ab) null else m.titulo }) {
                    Text(m.categoria.uppercase(), color = Rojo, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(m.titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Azul)
                    if (ab) {
                        Text(m.texto, fontSize = 14.sp, color = Tinta, lineHeight = 20.sp, modifier = Modifier.padding(top = 8.dp)
                            .clip(RoundedCornerShape(10.dp)).background(Color(0xFFF3F4F6)).padding(10.dp))
                        Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Boton("📋 Copiar", Modifier.weight(1f)) { copiar(ctx, m.texto) }
                            BotonSec("📤 Compartir", Modifier.weight(1f)) { compartir(ctx, m.texto) }
                        }
                    }
                }
            }

            Text("🖋️ Fórmulas de cortesía", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 14.dp))
            Modelos.formulas.forEach { (f, uso) ->
                Tarjeta(onClick = { copiar(ctx, f) }) {
                    Text(f, fontSize = 15.sp, color = Azul, fontWeight = FontWeight.SemiBold)
                    Text(uso, fontSize = 13.sp, color = Gris)
                }
            }

            Text("🔗 Conectores para redactar", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 14.dp))
            Tarjeta {
                Modelos.conectores.forEach { (para, cuales) ->
                    Text(para, fontWeight = FontWeight.Bold, color = Azul, fontSize = 14.sp, modifier = Modifier.padding(top = 6.dp))
                    Text(cuales, color = Tinta, fontSize = 15.sp)
                }
            }

            Text("🎓 Exámenes oficiales en Francia", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Tinta, modifier = Modifier.padding(top = 14.dp))
            Tarjeta {
                Text("Nivel exigido desde el 1 de enero de 2026", fontWeight = FontWeight.Bold, color = Azul)
                listOf(
                    "A2" to "Tarjeta de residencia plurianual (2 a 4 años)",
                    "B1" to "Tarjeta de residente (10 años)",
                    "B2" to "Nacionalidad francesa"
                ).forEach { (n, para) ->
                    Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(n, color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(Rojo).padding(horizontal = 8.dp, vertical = 2.dp))
                        Text(para, color = Tinta, fontSize = 15.sp, modifier = Modifier.padding(start = 8.dp))
                    }
                }
                Text(
                    "Además hay un examen cívico obligatorio. Pruebas de idioma habituales: TCF IRN, DELF o TEF. Antes de presentar tu expediente, confirma siempre los requisitos en service-public.fr o en tu prefectura: las normas cambian.",
                    color = Tinta, fontSize = 14.sp, modifier = Modifier.padding(top = 10.dp)
                )
            }
            Tarjeta {
                Text("Redacción B2: estructura que funciona", fontWeight = FontWeight.Bold, color = Azul)
                Text(
                    "1. Introducción: presenta el tema y plantea la pregunta (problématique).\n" +
                        "2. Desarrollo: 2 o 3 argumentos, cada uno en su párrafo, con un ejemplo concreto.\n" +
                        "3. Matiz: reconoce el punto de vista contrario (Certes… mais…).\n" +
                        "4. Conclusión: responde a la pregunta y abre el tema.\n\n" +
                        "Cuenta las palabras exigidas, usa conectores variados y reserva 5 minutos para releer: acuerdos, acentos y subjuntivos.",
                    color = Tinta, fontSize = 14.sp, lineHeight = 20.sp, modifier = Modifier.padding(top = 6.dp)
                )
            }
            Tarjeta {
                Text("Oral: trucos para ganar fluidez", fontWeight = FontWeight.Bold, color = Azul)
                Text(
                    "• Gana tiempo con naturalidad: «C'est une bonne question…», «Disons que…», «Si je comprends bien…».\n" +
                        "• Da tu opinión con variedad: «À mon avis», «Il me semble que», «Je suis convaincu(e) que».\n" +
                        "• Si no entiendes: «Pourriez-vous reformuler, s'il vous plaît ?»\n" +
                        "• Practica en voz alta cada día 5 minutos con la pestaña 🎙️.",
                    color = Tinta, fontSize = 14.sp, lineHeight = 20.sp, modifier = Modifier.padding(top = 6.dp)
                )
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
