package com.francespro.app

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Azul = Color(0xFF1E3A8A)
val AzulClaro = Color(0xFFDBE4FF)
val Rojo = Color(0xFFDC2626)
val Verde = Color(0xFF16A34A)
val Naranja = Color(0xFFEA8A00)
val Gris = Color(0xFF6B7280)
val Tinta = Color(0xFF111827)
val Fondo = Color(0xFFF5F7FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Voz.iniciar(this)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Azul, secondary = Rojo, background = Fondo, surface = Color.White)) {
                App()
            }
        }
    }
}

@Composable
fun App() {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    DisposableEffect(tab) { onDispose { Voz.parar() } }
    // systemBarsPadding + imePadding: nada queda tapado por las barras del sistema ni por el teclado.
    Column(Modifier.fillMaxSize().background(Fondo).systemBarsPadding().imePadding()) {
        Box(Modifier.weight(1f)) {
            when (tab) {
                0 -> PantallaHablar()
                1 -> PantallaPronunciar()
                2 -> PantallaDictado()
                3 -> PantallaGramaticaYTrampas()
                else -> PantallaEscribir()
            }
        }
        NavigationBar(containerColor = Color.White) {
            listOf("🗣️" to "Hablar", "🎙️" to "Pronunciar", "✍️" to "Dictado", "📘" to "Gramática", "✉️" to "Escribir").forEachIndexed { i, (ic, l) ->
                NavigationBarItem(
                    selected = tab == i, onClick = { tab = i },
                    icon = { Text(ic, fontSize = 20.sp) },
                    label = { Text(l, fontSize = 11.sp, maxLines = 1) },
                    colors = NavigationBarItemDefaults.colors(selectedTextColor = Azul, indicatorColor = AzulClaro)
                )
            }
        }
    }
}

// ------------------------------------------------------------------ componentes

@Composable
fun Cabecera(titulo: String, sub: String = "") {
    Column(Modifier.fillMaxWidth().background(Azul).padding(horizontal = 16.dp, vertical = 14.dp)) {
        Text(titulo, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        if (sub.isNotBlank()) Text(sub, color = Color(0xFFC7D2FE), fontSize = 13.sp)
    }
    Box(Modifier.fillMaxWidth().height(3.dp).background(Rojo))
}

@Composable
fun Tarjeta(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth().padding(vertical = 5.dp).let { if (onClick != null) it.clickable { onClick() } else it },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) { Column(Modifier.padding(14.dp)) { content() } }
}

@Composable
fun Chip(texto: String, sel: Boolean, onClick: () -> Unit) {
    Text(
        texto, fontSize = 13.sp, fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal,
        color = if (sel) Color.White else Tinta,
        modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(if (sel) Azul else Color(0xFFE5E7EB))
            .clickable { onClick() }.padding(horizontal = 14.dp, vertical = 8.dp)
    )
}

@Composable
fun FilaChips(content: @Composable () -> Unit) {
    Row(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) { content() }
}

@Composable
fun Boton(texto: String, modifier: Modifier = Modifier, color: Color = Azul, onClick: () -> Unit) {
    Box(
        modifier.clip(RoundedCornerShape(14.dp)).background(color).clickable { onClick() }.padding(horizontal = 14.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) { Text(texto, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp) }
}

@Composable
fun BotonSec(texto: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.clip(RoundedCornerShape(14.dp)).background(AzulClaro).clickable { onClick() }.padding(horizontal = 14.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) { Text(texto, color = Azul, fontWeight = FontWeight.SemiBold, fontSize = 14.sp) }
}

/** Botón redondo para escuchar una frase en francés. */
@Composable
fun Altavoz(texto: String, lento: Boolean = false) {
    Box(
        Modifier.size(40.dp).clip(CircleShape).background(AzulClaro).clickable { Voz.decir(texto, lento) },
        contentAlignment = Alignment.Center
    ) { Text(if (lento) "🐢" else "🔊", fontSize = 17.sp) }
}

/** Frase coloreada palabra por palabra según el resultado. */
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun FraseCorregida(palabras: List<Palabra>, mostrarTuya: Boolean) {
    Column {
        androidx.compose.foundation.layout.FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            palabras.forEach { p ->
                val c = when (p.estado) { 0 -> Verde; 1 -> Naranja; else -> Rojo }
                Text(
                    p.texto, color = c, fontWeight = FontWeight.SemiBold, fontSize = 17.sp,
                    modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(c.copy(alpha = 0.1f)).padding(horizontal = 5.dp, vertical = 2.dp)
                )
            }
        }
        if (mostrarTuya) {
            palabras.filter { it.estado != 0 }.forEach { p ->
                val detalle = when {
                    p.estado == 1 -> "«${p.tuya}» → «${p.texto}»: revisa el acento"
                    p.tuya != null -> "«${p.tuya}» → «${p.texto}»"
                    else -> "Falta «${p.texto}»"
                }
                Text("• $detalle", color = Tinta, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}

@Composable
fun Puntos(p: Int) {
    val c = when { p >= 90 -> Verde; p >= 60 -> Naranja; else -> Rojo }
    val msg = when { p >= 95 -> "Parfait !"; p >= 80 -> "Très bien !"; p >= 60 -> "Pas mal, on continue"; else -> "On réessaie" }
    Text("$p % · $msg", color = c, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(vertical = 6.dp))
}

fun copiar(ctx: Context, texto: String) {
    val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cm.setPrimaryClip(ClipData.newPlainText("texto", texto))
    Toast.makeText(ctx, "Copiado", Toast.LENGTH_SHORT).show()
}

fun compartir(ctx: Context, texto: String) {
    val i = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, texto)
    ctx.startActivity(Intent.createChooser(i, "Compartir"))
}

@Composable
fun AvisoVoz() {
    val ctx = LocalContext.current
    if (Voz.sinFrances) {
        Tarjeta(onClick = { try { ctx.startActivity(Voz.intentInstalar()) } catch (_: Exception) {} }) {
            Text("⚠️ Falta la voz francesa", color = Rojo, fontWeight = FontWeight.Bold)
            Text("Toca aquí e instala el idioma francés en la síntesis de voz de Google para escuchar las frases.", fontSize = 14.sp, color = Tinta)
        }
    }
}


/** Gramática y Trampas comparten pestaña. */
@Composable
fun PantallaGramaticaYTrampas() {
    var cual by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Chip("📘 Reglas", cual == 0) { cual = 0 }
            Chip("⚠️ Trampas del español", cual == 1) { cual = 1 }
        }
        Box(Modifier.weight(1f)) { if (cual == 0) PantallaGramatica() else PantallaTrampas() }
    }
}
