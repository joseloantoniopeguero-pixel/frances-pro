package com.francespro.app

/** Diferencias de orden entre español y francés. ejemplos = (español, francés). */
data class ReglaOrden(val titulo: String, val explicacion: String, val ejemplos: List<Pair<String, String>>)

object Orden {
    val reglas = listOf(
        ReglaOrden("1. En francés el sujeto siempre se dice",
            "En español decimos «llueve» o «es difícil» sin sujeto. En francés el verbo nunca va solo: siempre lleva je, tu, il, on, c'est…",
            listOf("Llueve." to "Il pleut.", "Es difícil." to "C'est difficile.", "Hablo francés." to "Je parle français.", "Se habla francés aquí." to "Ici, on parle français.")),
        ReglaOrden("2. La negación «abraza» al verbo",
            "«No» va delante en español; en francés son dos piezas: ne + verbo + pas. En tiempos compuestos «abrazan» al auxiliar: ne + ai + pas + participio. Los pronombres van dentro del abrazo.",
            listOf("No como carne." to "Je ne mange pas de viande.", "No lo he visto." to "Je ne l'ai pas vu.", "No quiero nada." to "Je ne veux rien.", "Nunca he ido a Lyon." to "Je ne suis jamais allé à Lyon.", "Todavía no he terminado." to "Je n'ai pas encore fini.")),
        ReglaOrden("3. Pronombres: un orden fijo antes del verbo",
            "Orden: me/te/se/nous/vous → le/la/les → lui/leur → y → en. Ojo: «se lo» en español es «le lui» en francés. En tiempos compuestos van antes del auxiliar. En imperativo afirmativo van detrás, con guion.",
            listOf("Se lo di ayer." to "Je le lui ai donné hier.", "Me lo dijo." to "Il me l'a dit.", "Les he dicho la verdad." to "Je leur ai dit la vérité.", "Dámelo." to "Donne-le-moi.", "No me lo digas." to "Ne me le dis pas.")),
        ReglaOrden("4. Preguntas: el truco de «est-ce que»",
            "Lo más seguro: «Est-ce que» + frase normal, sin cambiar nada de orden. Para «¿qué…?» usa «Qu'est-ce que…». La inversión (Pouvez-vous…?) es más formal.",
            listOf("¿Puedes ayudarme?" to "Est-ce que tu peux m'aider ?", "¿Qué has hecho hoy?" to "Qu'est-ce que tu as fait aujourd'hui ?", "¿Dónde vive usted?" to "Où est-ce que vous habitez ?", "¿Podría repetir?" to "Pourriez-vous répéter ?")),
        ReglaOrden("5. Adjetivos: casi siempre detrás… salvo los «BANGS»",
            "Como en español, la mayoría va detrás (une voiture rouge). Pero los de Belleza, Años, Número, Bondad y Tamaño (Size) van delante: beau, joli, jeune, vieux, nouveau, premier, bon, mauvais, grand, petit…",
            listOf("Una casa pequeña y bonita." to "Une jolie petite maison.", "Un buen médico." to "Un bon médecin.", "Mi primer día." to "Mon premier jour.", "Un coche rojo." to "Une voiture rouge.")),
        ReglaOrden("6. Frases que se construyen al revés",
            "Algunas expresiones no se traducen palabra por palabra: cambia quién es el sujeto o el verbo que se usa. Apréndelas como bloques.",
            listOf(
                "Me gusta esta ciudad." to "J'aime cette ville.",
                "A mi hijo le duele la cabeza." to "Mon fils a mal à la tête.",
                "Tengo frío." to "J'ai froid.",
                "Hace tres años que vivo aquí." to "Ça fait trois ans que j'habite ici.",
                "Acabo de llegar." to "Je viens d'arriver.",
                "Estoy comiendo." to "Je suis en train de manger.",
                "Hay que llamar al médico." to "Il faut appeler le médecin.",
                "Lo que quiero es descansar." to "Ce que je veux, c'est me reposer."
            ))
    )

    /** Ejercicios de ordenar palabras: (español, francés). */
    val ejercicios = listOf(
        "No lo he visto." to "Je ne l'ai pas vu.",
        "Se lo di ayer." to "Je le lui ai donné hier.",
        "Hace tres años que vivo aquí." to "Ça fait trois ans que j'habite ici.",
        "Nunca he estado en Lyon." to "Je ne suis jamais allé à Lyon.",
        "¿Puedes ayudarme?" to "Est-ce que tu peux m'aider ?",
        "Es una casa pequeña y bonita." to "C'est une jolie petite maison.",
        "Me gusta mucho esta ciudad." to "J'aime beaucoup cette ville.",
        "A mi hijo le duele la cabeza." to "Mon fils a mal à la tête.",
        "No conozco a nadie aquí." to "Je ne connais personne ici.",
        "No me lo digas." to "Ne me le dis pas.",
        "Lo que quiero es descansar." to "Ce que je veux, c'est me reposer.",
        "Acabo de llegar a casa." to "Je viens d'arriver à la maison.",
        "Hay que llamar al médico." to "Il faut appeler le médecin.",
        "¿Qué has hecho hoy?" to "Qu'est-ce que tu as fait aujourd'hui ?",
        "Les he dicho la verdad." to "Je leur ai dit la vérité.",
        "Todavía no he terminado el informe." to "Je n'ai pas encore fini le rapport.",
        "No quiero nada, gracias." to "Je ne veux rien, merci.",
        "Mi jefe me lo explicó ayer." to "Mon chef me l'a expliqué hier.",
        "¿Dónde vive usted?" to "Où est-ce que vous habitez ?",
        "Estoy preparando la cena." to "Je suis en train de préparer le dîner."
    )

    /** Piezas del ejercicio: palabras separadas por espacios, sin punto final ni comas. */
    fun piezas(fr: String): List<String> =
        fr.trimEnd('.', '!').replace(",", "").split(" ").filter { it.isNotBlank() }
}
