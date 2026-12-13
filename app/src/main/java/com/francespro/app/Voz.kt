package com.francespro.app

import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.text.Normalizer
import java.util.Locale

/** Voz francesa del teléfono (síntesis). */
object Voz : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    var lista by mutableStateOf(false)
        private set
    var sinFrances by mutableStateOf(false)
        private set

    fun iniciar(ctx: Context) {
        if (tts == null) tts = TextToSpeech(ctx.applicationContext, this)
    }

    override fun onInit(status: Int) {
        val t = tts ?: return
        if (status != TextToSpeech.SUCCESS) { sinFrances = true; return }
        val r = t.setLanguage(Locale.FRANCE)
        sinFrances = r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED
        lista = !sinFrances
    }

    fun decir(texto: String, lento: Boolean = false) {
        val t = tts ?: return
        t.setSpeechRate(if (lento) 0.65f else 0.95f)
        t.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "frase")
    }

    fun parar() { tts?.stop() }

    fun intentInstalar() = Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)
}

fun intentEscuchar(prompt: String): Intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fr-FR")
    putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "fr-FR")
    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
    putExtra(RecognizerIntent.EXTRA_PROMPT, prompt)
}

/** estado: 0 bien, 1 solo falla el acento, 2 mal o falta. tuya = lo que escribiste o dijiste en ese lugar. */
data class Palabra(val texto: String, val estado: Int, val tuya: String?)

object Comparar {
    private val puntuacion = Regex("[.,;:!?«»\"()…]")

    /** El reconocedor de voz escribe cifras ("3", "2h"): se pasan a palabras para no marcarlas como error. */
    private val numeros = mapOf(
        "0" to "zéro", "1" to "un", "2" to "deux", "3" to "trois", "4" to "quatre", "5" to "cinq",
        "6" to "six", "7" to "sept", "8" to "huit", "9" to "neuf", "10" to "dix", "11" to "onze",
        "12" to "douze", "15" to "quinze", "20" to "vingt", "30" to "trente"
    )
    private val horas = Regex("(\\d+)\\s*h\\b")

    /** Separa en palabras. Los guiones cuentan como separación ("rends-moi" = "rends moi"). */
    fun tokens(s: String): List<String> =
        s.replace('’', '\'').replace(horas, "$1 heures").replace(puntuacion, " ").replace('-', ' ')
            .split(Regex("\\s+")).filter { it.isNotBlank() }.map { numeros[it] ?: it }

    fun sinAcentos(s: String): String =
        Normalizer.normalize(s, Normalizer.Form.NFD).replace(Regex("\\p{M}+"), "")

    /** Alinea la frase correcta con lo escrito/dicho (subsecuencia común más larga, ignorando acentos). */
    fun alinear(objetivo: String, tuyo: String): List<Palabra> {
        val a = tokens(objetivo)
        val b = tokens(tuyo)
        val ca = a.map { sinAcentos(it.lowercase(Locale.FRENCH)) }
        val cb = b.map { sinAcentos(it.lowercase(Locale.FRENCH)) }
        val n = ca.size
        val m = cb.size
        val l = Array(n + 1) { IntArray(m + 1) }
        for (i in n - 1 downTo 0) for (j in m - 1 downTo 0) {
            l[i][j] = if (ca[i] == cb[j]) l[i + 1][j + 1] + 1 else maxOf(l[i + 1][j], l[i][j + 1])
        }
        val pares = ArrayList<Pair<Int, Int>>()
        var i = 0
        var j = 0
        while (i < n && j < m) {
            when {
                ca[i] == cb[j] -> { pares += i to j; i++; j++ }
                l[i + 1][j] >= l[i][j + 1] -> i++
                else -> j++
            }
        }
        val res = arrayOfNulls<Palabra>(n)
        var pi0 = -1
        var pj0 = -1
        for ((pi, pj) in pares + (n to m)) {
            val huecoA = (pi0 + 1 until pi).toList()
            val huecoB = (pj0 + 1 until pj).toList()
            huecoA.forEachIndexed { k, ti -> res[ti] = Palabra(a[ti], 2, huecoB.getOrNull(k)?.let { b[it] }) }
            if (pi < n) {
                val exacto = a[pi].lowercase(Locale.FRENCH) == b[pj].lowercase(Locale.FRENCH)
                res[pi] = Palabra(a[pi], if (exacto) 0 else 1, b[pj])
            }
            pi0 = pi
            pj0 = pj
        }
        return res.map { it ?: Palabra("", 2, null) }
    }

    /** Puntuación de 0 a 100. Si [acentoCuenta] es falso, los fallos de acento cuentan como bien (para la voz). */
    fun puntos(p: List<Palabra>, acentoCuenta: Boolean = true): Int {
        if (p.isEmpty()) return 0
        val s = p.sumOf { when (it.estado) { 0 -> 1.0; 1 -> if (acentoCuenta) 0.5 else 1.0; else -> 0.0 } }
        return (s * 100 / p.size).toInt()
    }

    /** Resultado de comparar lo dicho con varias respuestas válidas. */
    data class Mejor(val modelo: String, val oido: String, val palabras: List<Palabra>, val puntos: Int)

    /** Entre varias respuestas correctas y varias transcripciones del reconocedor, elige la pareja más parecida. */
    fun mejorModelo(modelos: List<String>, alternativas: List<String>): Mejor? {
        var mejor: Mejor? = null
        for (m in modelos) for (a in alternativas) {
            val p = alinear(m, a)
            val pts = puntos(p, false)
            if (mejor == null || pts > mejor.puntos) mejor = Mejor(m, a, p, pts)
        }
        return mejor
    }

    /** Elige, entre las alternativas del reconocedor, la que más se parece a la frase. */
    fun mejor(objetivo: String, alternativas: List<String>): Pair<String, List<Palabra>>? =
        alternativas.map { it to alinear(objetivo, it) }.maxByOrNull { puntos(it.second, false) }
}
