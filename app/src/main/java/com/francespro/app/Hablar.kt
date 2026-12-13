package com.francespro.app

// ============================================================ SITUACIONES

/** Una idea en español y varias formas correctas de decirla en francés. */
data class Situacion(val lugar: String, val idea: String, val respuestas: List<String>)

object Situaciones {
    val todas = listOf(
        // Escuela
        Situacion("École", "Dile a la maestra que tu hijo estuvo enfermo ayer y que por eso no vino.",
            listOf("Mon fils était malade hier, c'est pour ça qu'il n'est pas venu.", "Mon fils n'est pas venu hier parce qu'il était malade.")),
        Situacion("École", "Pregunta a qué hora termina la reunión de padres.",
            listOf("À quelle heure se termine la réunion des parents ?", "La réunion des parents finit à quelle heure ?")),
        Situacion("École", "Pide que te expliquen cómo va tu hija en matemáticas.",
            listOf("Pourriez-vous m'expliquer comment ça se passe pour ma fille en maths ?", "Comment ça se passe pour ma fille en mathématiques ?")),
        // Médico
        Situacion("Médecin", "Di que te duele la espalda desde hace una semana.",
            listOf("J'ai mal au dos depuis une semaine.", "Ça fait une semaine que j'ai mal au dos.")),
        Situacion("Médecin", "Pide una cita lo antes posible.",
            listOf("Je voudrais prendre rendez-vous le plus tôt possible.", "Est-ce que je pourrais avoir un rendez-vous dès que possible ?")),
        Situacion("Médecin", "Pregunta si tienes que tomar la medicina antes o después de comer.",
            listOf("Est-ce que je dois prendre le médicament avant ou après le repas ?", "Je dois le prendre avant ou après manger ?")),
        // Trabajo
        Situacion("Travail", "Avisa a tu jefe de que vas a llegar 15 minutos tarde por un problema con el tren.",
            listOf("Je vais arriver avec quinze minutes de retard à cause d'un problème de train.", "Je vais avoir un quart d'heure de retard, il y a un problème avec le train.")),
        Situacion("Travail", "Pide a un compañero que te ayude con un pedido urgente.",
            listOf("Est-ce que tu pourrais m'aider avec une commande urgente ?", "Tu peux me donner un coup de main pour une commande urgente ?")),
        Situacion("Travail", "Di con educación que no estás de acuerdo.",
            listOf("Je comprends votre point de vue, mais je ne suis pas tout à fait d'accord.", "Je vois ce que vous voulez dire, mais je ne suis pas d'accord.")),
        Situacion("Travail", "Pregunta si puedes tomar tus vacaciones en agosto.",
            listOf("Est-ce que je pourrais prendre mes congés en août ?", "Je voudrais savoir si je peux poser mes congés en août.")),
        // Administración
        Situacion("Administration", "Di que vienes a renovar tu permiso de residencia.",
            listOf("Je viens pour renouveler mon titre de séjour.", "Je suis là pour le renouvellement de mon titre de séjour.")),
        Situacion("Administration", "Pregunta qué documentos tienes que traer.",
            listOf("Quels documents est-ce que je dois apporter ?", "Quels sont les documents à fournir ?")),
        Situacion("Administration", "Explica que enviaste el expediente hace un mes y que no te han respondido.",
            listOf("J'ai envoyé mon dossier il y a un mois et je n'ai pas encore eu de réponse.", "Ça fait un mois que j'ai envoyé mon dossier et je n'ai toujours pas de réponse.")),
        // Tienda
        Situacion("Magasin", "Di que quieres devolver un artículo porque no funciona.",
            listOf("Je voudrais rapporter cet article, il ne marche pas.", "Cet article ne fonctionne pas, je voudrais le rendre.")),
        Situacion("Magasin", "Pregunta si lo tienen en otra talla.",
            listOf("Est-ce que vous l'avez dans une autre taille ?", "Vous l'avez en plus grand ?")),
        // Vida diaria
        Situacion("Quotidien", "Pide al vecino que baje un poco la música por la noche.",
            listOf("Excusez-moi, est-ce que vous pourriez baisser un peu la musique le soir ?", "Ça vous dérangerait de mettre la musique moins fort le soir ?")),
        Situacion("Quotidien", "Propón a un amigo tomar un café el sábado.",
            listOf("Ça te dirait de prendre un café samedi ?", "Et si on prenait un café samedi ?")),
        Situacion("Quotidien", "Cuenta que ayer fuiste al mercado y compraste fruta para toda la semana.",
            listOf("Hier, je suis allé au marché et j'ai acheté des fruits pour toute la semaine.", "Hier, je suis allée au marché et j'ai acheté des fruits pour toute la semaine.")),
        // Teléfono
        Situacion("Téléphone", "Di que no entendiste y pide que repitan más despacio.",
            listOf("Pardon, je n'ai pas compris. Vous pouvez répéter plus lentement, s'il vous plaît ?", "Excusez-moi, pourriez-vous répéter plus lentement ?")),
        Situacion("Téléphone", "Pregunta quién está al teléfono.",
            listOf("Pardon, qui est à l'appareil ?", "C'est de la part de qui ?"))
    )
}

// ============================================================ MOLDES

/** Estructuras fijas para salir del paso hablando: se aprenden de memoria y solo se rellenan. */
data class Molde(val funcion: String, val icono: String, val estructuras: List<String>, val ejemplos: List<String>)

object Moldes {
    val todos = listOf(
        Molde("Pedir algo con educación", "🙏",
            listOf("Est-ce que je pourrais… ?", "Ça vous dérangerait de… ?", "Je voudrais savoir si…"),
            listOf("Est-ce que je pourrais parler au responsable ?", "Ça vous dérangerait de fermer la fenêtre ?", "Je voudrais savoir si mon colis est arrivé.")),
        Molde("Explicar un problema", "🔧",
            listOf("Le problème, c'est que…", "Il y a un souci avec…", "Ça fait [tiempo] que…"),
            listOf("Le problème, c'est que la machine ne démarre plus.", "Il y a un souci avec ma facture.", "Ça fait deux jours que le chauffage ne marche pas.")),
        Molde("Dar tu opinión", "💬",
            listOf("À mon avis,…", "Je trouve que…", "Ce qui me gêne, c'est que…"),
            listOf("À mon avis, c'est une bonne idée.", "Je trouve que c'est un peu cher.", "Ce qui me gêne, c'est qu'on ne m'a pas prévenu.")),
        Molde("Estar o no de acuerdo", "🤝",
            listOf("Je suis tout à fait d'accord.", "Je vois ce que vous voulez dire, mais…", "Je ne suis pas sûr(e) que… (+ subjuntivo)"),
            listOf("Je suis tout à fait d'accord avec vous.", "Je vois ce que vous voulez dire, mais ce n'est pas possible aujourd'hui.", "Je ne suis pas sûr que ce soit la meilleure solution.")),
        Molde("Ganar tiempo y reformular", "⏳",
            listOf("Comment dire…", "En fait, ce que je veux dire, c'est que…", "Autrement dit,…"),
            listOf("Comment dire… c'est un peu compliqué.", "En fait, ce que je veux dire, c'est que je n'ai pas assez de temps.", "Autrement dit, il faut tout recommencer.")),
        Molde("Pedir que repitan o aclaren", "👂",
            listOf("Pardon, vous pouvez répéter ?", "Qu'est-ce que vous entendez par… ?", "Si je comprends bien,…"),
            listOf("Pardon, vous pouvez répéter plus lentement ?", "Qu'est-ce que vous entendez par « urgent » ?", "Si je comprends bien, je dois revenir demain.")),
        Molde("Proponer algo", "💡",
            listOf("Et si on… (+ imperfecto) ?", "Ça te dirait de… ?", "On pourrait…"),
            listOf("Et si on allait au parc cet après-midi ?", "Ça te dirait de venir dîner samedi ?", "On pourrait en parler demain matin.")),
        Molde("Disculparse y justificarse", "😔",
            listOf("Je suis désolé(e), je n'ai pas pu…", "Excusez-moi pour…", "C'est parce que…"),
            listOf("Je suis désolée, je n'ai pas pu venir hier.", "Excusez-moi pour le retard, il y avait beaucoup de circulation.", "C'est parce que mon fils était malade.")),
        Molde("Contar algo que pasó", "📖",
            listOf("D'abord,… ensuite,… finalement,…", "Au début,… mais après,…", "Tout à coup,…"),
            listOf("D'abord, je suis allé à la mairie, ensuite à la poste, et finalement je suis rentré.", "Au début, c'était difficile, mais après, je me suis habituée.", "Tout à coup, le téléphone a sonné."))
    )
}

// ============================================================ ACUERDOS QUE SE OYEN

/** Pares masculino/femenino donde el acuerdo SÍ cambia el sonido. */
object AcuerdosOidos {
    val pares = listOf(
        "Il est petit." to "Elle est petite.",
        "C'est un grand jardin." to "C'est une grande maison.",
        "Le pain ? Je l'ai pris." to "La voiture ? Je l'ai prise.",
        "Le mail qu'il a écrit." to "La lettre qu'il a écrite.",
        "Le gâteau que j'ai fait." to "La tarte que j'ai faite.",
        "Le magasin est ouvert." to "La boutique est ouverte.",
        "Le couvert est mis." to "La table est mise.",
        "Il est assis." to "Elle est assise.",
        "Il est heureux." to "Elle est heureuse.",
        "C'est mon premier jour." to "C'est ma première semaine.",
        "Un vieux quartier." to "Une vieille ville.",
        "Un nouveau travail." to "Une nouvelle voisine."
    )

    const val explicacion =
        "Hablando, muchos acuerdos no se oyen: «mangé» y «mangée», o «content» y «contents», suenan igual. " +
            "No te bloquees por ellos. Concéntrate en los que SÍ cambian el sonido: cuando el femenino añade una consonante final " +
            "(petit → petite, pris → prise, écrit → écrite, fait → faite) o cambia la palabra (heureux → heureuse, vieux → vieille). " +
            "Esos son los que delatan un error al oído."
}
