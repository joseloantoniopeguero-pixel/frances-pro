package com.francespro.app

// ============================================================ PRONUNCIACIÓN

data class Sonido(
    val id: String,
    val titulo: String,
    val explicacion: String,
    val pares: List<Pair<String, String>>,
    val frases: List<String>
)

object Sonidos {
    val todos = listOf(
        Sonido("u", "u / ou",
            "El sonido «u» francés (tu, rue) no existe en español. Pon la boca para decir «i», sin mover la lengua redondea mucho los labios como para silbar. El «ou» (tout, roue) es nuestra «u». Confundirlos cambia el sentido: «dessus» (encima) y «dessous» (debajo).",
            listOf("tu" to "tout", "rue" to "roue", "vu" to "vous", "dessus" to "dessous", "pur" to "pour", "lu" to "loup"),
            listOf("Tu as vu tout le monde dans la rue ?", "Le dossier est dessous, pas dessus.", "Je voudrais une purée pour mon fils.")),
        Sonido("nasales", "Nasales: an / on / in",
            "Tres vocales nasales distintas, sin pronunciar la «n» final. «an/en» (vent): boca abierta. «on» (vont): labios redondeados. «in/ain» (vin): sonrisa ligera. El error típico es decir «vin» como «van».",
            listOf("vent" to "vont", "vent" to "vin", "lent" to "long", "sans" to "son", "blanc" to "blond", "temps" to "thon"),
            listOf("Un bon vin blanc sans glaçon.", "Ils vont prendre le train dans cinq minutes.", "Le temps est long quand on attend.")),
        Sonido("e", "é / è / e mudo (le / les)",
            "«é» (été) es cerrada, con sonrisa. «è/ai/ê» (était, fête) es más abierta. La «e» de «le, de, ce» es una vocal relajada con labios redondeados, distinta de «les, des, ces» (que suenan «é»). Confundir «le» y «les» cambia singular y plural.",
            listOf("le" to "les", "de" to "des", "ce" to "ces", "été" to "était", "fée" to "fait", "j'ai" to "jeu"),
            listOf("Je ne le savais pas, mais les élèves étaient déjà partis.", "Ce matin, ces enfants ont fait la fête.", "J'ai acheté des fleurs pour le professeur.")),
        Sonido("bv", "b / v",
            "En español «b» y «v» suenan igual; en francés no. La «v» se hace apoyando los dientes de arriba sobre el labio de abajo, como una «f» con voz. «Bain» (baño) no es «vin» (vino).",
            listOf("bain" to "vin", "boire" to "voir", "bol" to "vol", "beau" to "veau", "bas" to "va", "bon" to "vont"),
            listOf("Je vais voir si le vin est bon.", "Il veut boire un verre avant de voter.", "Vous avez vu le bébé de Valérie ?")),
        Sonido("sz", "s / z",
            "Entre vocales, una sola «s» suena «z» (poison, rose) y «ss» suena «s» (poisson). En la liaison también aparece la «z»: «ils_ont» (tienen) frente a «ils sont» (son). El español casi no tiene «z» sonora: siente la vibración en la garganta.",
            listOf("poisson" to "poison", "dessert" to "désert", "russe" to "ruse", "ils sont" to "ils ont", "nous savons" to "nous avons", "cousin" to "coussin"),
            listOf("Ils ont deux poissons dans le désert.", "Mon cousin a choisi un coussin rose.", "Nous avons une maison avec des oiseaux.")),
        Sonido("chj", "ch / j",
            "«ch» (chat) es como el «sh» inglés. «j» y «g» delante de e/i (jour, gens) son la misma posición pero con voz, como la «y» argentina de «yo». No la pronuncies como la «j» española.",
            listOf("chou" to "joue", "bouche" to "bouge", "chant" to "gens", "cache" to "cage", "chez" to "j'ai", "manche" to "mange"),
            listOf("Je cherche un joli chat jaune.", "Les gens chantent toujours le jeudi.", "Il mange une pêche sur la plage.")),
        Sonido("r", "La r francesa",
            "La «r» francesa se hace atrás, en la garganta, como una «j» española muy suave y con voz. Nunca vibra la punta de la lengua. Practica primero «gr» y «tr»: très, prendre, mercredi.",
            emptyList(),
            listOf("Rends-moi mes trois livres mercredi.", "Le restaurant ouvre à trois heures.", "Mon frère travaille près de la gare.", "Il faut prendre rendez-vous rapidement.")),
        Sonido("liaison", "Liaisons y enlaces",
            "Las palabras se unen: «les_amis» (lezami), «nous_avons» (nuzavon), «deux_heures» (dözör), «un grand_homme» (t). Algunas están prohibidas: después de «et» (et / un) y antes de h aspirada (les / héros). Hacerlas bien es lo que más acerca a un acento natural.",
            emptyList(),
            listOf("Nous avons invité nos amis à deux heures.", "C'est un ancien élève très intelligent.", "Les enfants ont eu un grand avantage.", "Ils arrivent et ils repartent.")),
        Sonido("ritmo", "Ritmo y e caída",
            "El francés hablado se come muchas «e»: «samedi» suena «samdi», «petit» suena «ptit», «je ne sais pas» suena «j'sais pas» en lo familiar. El acento cae siempre al final del grupo de palabras, no en cada palabra. Habla en bloques.",
            emptyList(),
            listOf("Je ne sais pas ce que tu veux dire.", "On se voit samedi devant la boulangerie ?", "Est-ce que tu peux me le redire, s'il te plaît ?"))
    )
}

// ============================================================ DICTADOS

data class Dictado(val nivel: String, val frase: String, val regla: String)

object Dictados {
    val todos = listOf(
        Dictado("B1", "Nous habitons en France depuis trois ans.",
            "«depuis» + presente para algo que empezó en el pasado y sigue: «Nous habitons… depuis…», no «Nous avons habité»."),
        Dictado("B1", "Il faut que vous preniez rendez-vous avant vendredi.",
            "«il faut que» va siempre con subjuntivo: que vous preniez (no «prenez»)."),
        Dictado("B1", "Les pommes, je les ai mangées hier soir.",
            "Con «avoir», el participio concuerda con el complemento directo si va ANTES: «les» = les pommes (femenino plural) → mangées."),
        Dictado("B1", "J'en ai mangé trois.",
            "Con «en», el participio NO concuerda: «j'en ai mangé», aunque hable de varias cosas."),
        Dictado("B2", "Les lettres que j'ai écrites hier sont restées sur la table.",
            "«que» = les lettres (femenino plural), colocado antes de «j'ai écrit» → écrites. «sont restées»: con «être», concuerda con el sujeto."),
        Dictado("B2", "Bien qu'il soit fatigué, il continue de travailler.",
            "«bien que» exige subjuntivo: qu'il soit. Lo mismo con «pour que», «avant que», «à moins que»."),
        Dictado("B2", "Voici le dossier dont je vous ai parlé.",
            "«dont» sustituye a un complemento con «de»: parler DE quelque chose → le dossier dont je vous ai parlé."),
        Dictado("B2", "C'est la raison pour laquelle je vous écris.",
            "Después de preposición se usa «lequel / laquelle / lesquels / lesquelles», concordando con el sustantivo: la raison → laquelle."),
        Dictado("B2", "Si j'avais su, je serais venu plus tôt.",
            "Hipótesis sobre el pasado: si + pluscuamperfecto (j'avais su) → condicional pasado (je serais venu). Nunca condicional después de «si»."),
        Dictado("B2", "Elle s'est rendu compte de son erreur.",
            "«se rendre compte» es invariable: el participio no concuerda porque «compte» es el complemento directo (s'est rendu compte)."),
        Dictado("B2", "Les enfants se sont lavé les mains avant de manger.",
            "Pronominal con complemento directo DESPUÉS del verbo (les mains): no hay concordancia → lavé. Pero «Les enfants se sont lavés» sí concuerda."),
        Dictado("B2", "Ils se sont téléphoné toute la soirée.",
            "«téléphoner À quelqu'un»: «se» es complemento indirecto → no hay concordancia. Igual con «se parler», «se sourire», «se succéder»."),
        Dictado("C1", "Quelle que soit votre décision, nous la respecterons.",
            "«quel que soit» concuerda con el sustantivo que sigue: quelle que soit la décision, quels que soient vos besoins. Va en dos palabras."),
        Dictado("C1", "Ma fille, que j'ai vue grandir, entre au collège en septembre.",
            "Participio + infinitivo: concuerda si el complemento hace la acción del infinitivo. Mi hija crece → «vue». Compara: «la chanson que j'ai entendu chanter» (la canción no canta)."),
        Dictado("C1", "Je vous saurais gré de bien vouloir me répondre dans les meilleurs délais.",
            "Fórmula muy formal (cartas a la administración): «je vous saurais gré de» = le agradecería que. «dans les meilleurs délais» = lo antes posible."),
        Dictado("C1", "Après qu'il est parti, nous avons fermé la boutique.",
            "La norma pide INDICATIVO después de «après que» (hecho ya ocurrido), aunque en la calle se oye mucho el subjuntivo. Lo contrario de «avant que», que va con subjuntivo.")
    )
}

// ============================================================ GRAMÁTICA

data class Pregunta(val enunciado: String, val opciones: List<String>, val correcta: Int, val porQue: String)

data class Ficha(val titulo: String, val resumen: String, val ejemplos: List<String>, val preguntas: List<Pregunta>)

object Gramatica {
    val fichas = listOf(
        Ficha("Subjuntivo: cuándo sí y cuándo no",
            "Va con subjuntivo: obligación y deseo (il faut que, je veux que, je souhaite que), sentimientos (je suis content que, j'ai peur que), duda (je doute que, je ne pense pas que) y conjunciones como bien que, pour que, avant que, à moins que, sans que.\n\nVa con indicativo: je pense que / je crois que (en afirmativo), il est sûr que, parce que, pendant que, après que.",
            listOf("Je veux que tu viennes.", "Je pense qu'il viendra.", "Je ne pense pas qu'il vienne.", "Il est parti avant que je puisse lui parler."),
            listOf(
                Pregunta("Je suis content que tu ___ là.", listOf("es", "sois", "seras"), 1, "Sentimiento (être content que) → subjuntivo: sois."),
                Pregunta("Je crois qu'il ___ raison.", listOf("ait", "a", "avoir"), 1, "«croire que» en afirmativo → indicativo: a."),
                Pregunta("Il faut que nous ___ avant midi.", listOf("partons", "partions", "partirons"), 1, "«il faut que» → subjuntivo: partions."),
                Pregunta("Parce qu'il ___ malade, il n'est pas venu.", listOf("soit", "était", "serait"), 1, "«parce que» introduce un hecho → indicativo.")
            )),
        Ficha("Concordancia del participio pasado",
            "Con «être»: concuerda con el sujeto (elles sont parties).\n\nCon «avoir»: solo concuerda con el complemento directo si va ANTES del verbo (la lettre que j'ai écrite; je les ai vus). Nunca concuerda con el sujeto ni con «en».\n\nPronominales: normalmente como con «être», salvo que haya un complemento directo detrás (elle s'est lavé les mains) o que «se» sea indirecto (ils se sont parlé).",
            listOf("Elles sont arrivées.", "Les photos que tu as prises sont belles.", "Ils ont mangé des pommes.", "Elle s'est coupée. / Elle s'est coupé le doigt."),
            listOf(
                Pregunta("Les clés ? Je les ai ___ sur la table.", listOf("laissé", "laissées", "laissés"), 1, "«les» = les clés (fem. plural) va antes → laissées."),
                Pregunta("Elles ont ___ toute la nuit.", listOf("dansé", "dansées", "dansés"), 0, "Con «avoir» nunca concuerda con el sujeto → dansé."),
                Pregunta("Ils se sont ___ au téléphone.", listOf("parlés", "parlé", "parlées"), 1, "«parler à» → «se» es indirecto → parlé."),
                Pregunta("Des gâteaux ? J'en ai ___ deux.", listOf("mangés", "mangé", "mangées"), 1, "Con «en» no hay concordancia.")
            )),
        Ficha("Pronombres «y» y «en»",
            "«en» sustituye a algo introducido por «de» o a una cantidad: Tu veux du café ? Oui, j'en veux. J'en ai trois.\n\n«y» sustituye a un lugar o a algo introducido por «à» (cosa, no persona): Tu vas à Paris ? Oui, j'y vais. Tu penses à ton examen ? Oui, j'y pense.\n\nPara personas con «à» se usa lui/leur o «à lui / à elle»: Je pense à ma mère → je pense à elle.",
            listOf("Il y en a beaucoup.", "J'y suis allé hier.", "Parle-m'en.", "Vas-y !"),
            listOf(
                Pregunta("Tu as des enfants ? Oui, j'___ ai deux.", listOf("y", "en", "les"), 1, "Cantidad → en."),
                Pregunta("Tu vas au marché ? Oui, j'___ vais.", listOf("en", "y", "le"), 1, "Lugar → y."),
                Pregunta("Tu te souviens de ce voyage ? Oui, je m'___ souviens.", listOf("y", "en", "le"), 1, "se souvenir DE → en."),
                Pregunta("Tu penses à ton frère ? Oui, je pense ___.", listOf("y", "à lui", "en"), 1, "Persona con «à» → à lui.")
            )),
        Ficha("Relativos: qui, que, dont, où, lequel",
            "qui = sujeto (l'homme qui parle). que = complemento directo (l'homme que je vois). dont = complemento con «de» (le livre dont j'ai besoin; avoir besoin DE). où = lugar o tiempo (le jour où je suis arrivé). Después de preposición: lequel/laquelle… (la table sur laquelle; les amis avec lesquels; à + lequel = auquel).",
            listOf("C'est le film dont tout le monde parle.", "La ville où je suis né.", "Le projet auquel je travaille.", "La personne avec qui je travaille."),
            listOf(
                Pregunta("C'est l'outil ___ j'ai besoin.", listOf("que", "dont", "où"), 1, "avoir besoin DE → dont."),
                Pregunta("Le jour ___ nous nous sommes rencontrés…", listOf("que", "où", "dont"), 1, "Tiempo → où (no «que» como en español)."),
                Pregunta("La raison pour ___ je pars…", listOf("laquelle", "lequel", "quoi"), 0, "la raison (femenino) → laquelle."),
                Pregunta("Le collègue ___ je t'ai parlé…", listOf("que", "qui", "dont"), 2, "parler DE quelqu'un → dont.")
            )),
        Ficha("Hipótesis con «si»",
            "Nunca futuro ni condicional justo después de «si».\n• Real: si + presente → futuro (S'il pleut, je resterai).\n• Irreal presente: si + imperfecto → condicional (Si j'avais le temps, je viendrais).\n• Irreal pasado: si + pluscuamperfecto → condicional pasado (Si j'avais su, je serais venu).",
            listOf("Si tu veux, on y va.", "Si j'étais toi, je refuserais.", "S'il avait étudié, il aurait réussi."),
            listOf(
                Pregunta("Si j'___ plus d'argent, j'achèterais une maison.", listOf("aurais", "avais", "ai"), 1, "Irreal presente → imperfecto: avais."),
                Pregunta("S'il pleut demain, nous ___ à la maison.", listOf("restons", "resterons", "resterions"), 1, "Real futuro → futuro simple."),
                Pregunta("Si tu m'avais appelé, je ___ venu.", listOf("serais", "suis", "serai"), 0, "Irreal pasado → condicional pasado: je serais venu.")
            )),
        Ficha("C'est / Il est",
            "«C'est» + determinante o nombre (c'est un médecin, c'est Marie, c'est le mien) y para comentar algo en general (c'est difficile). «Il/Elle est» + adjetivo o profesión SIN artículo cuando hablas de una persona concreta (il est médecin, elle est gentille).",
            listOf("Il est infirmier. C'est un bon infirmier.", "Paris ? C'est beau.", "Elle est intelligente."),
            listOf(
                Pregunta("Mon frère ? ___ avocat.", listOf("C'est", "Il est", "Il est un"), 1, "Profesión sin artículo → il est."),
                Pregunta("___ un excellent cuisinier.", listOf("Il est", "C'est", "Elle est"), 1, "Con artículo → c'est."),
                Pregunta("Apprendre le français ? ___ passionnant !", listOf("Il est", "C'est", "Elle est"), 1, "Comentario general → c'est.")
            )),
        Ficha("Depuis, il y a, pendant, dans",
            "depuis + duración: acción que sigue (je travaille ici depuis deux ans). il y a + duración: momento del pasado (je suis arrivé il y a deux ans = hace). pendant: duración cerrada (j'ai attendu pendant une heure). dans: en el futuro (je pars dans trois jours = dentro de).",
            listOf("Je l'attends depuis une heure.", "Il est parti il y a dix minutes.", "J'ai vécu à Lyon pendant cinq ans.", "On se voit dans une semaine."),
            listOf(
                Pregunta("Je suis en France ___ 2019.", listOf("il y a", "depuis", "pendant"), 1, "Situación que continúa → depuis."),
                Pregunta("Il a téléphoné ___ une heure.", listOf("il y a", "depuis", "dans"), 0, "«hace una hora» → il y a."),
                Pregunta("Le train part ___ cinq minutes.", listOf("depuis", "il y a", "dans"), 2, "Futuro → dans.")
            ))
    )
}

// ============================================================ TRAMPAS DEL ESPAÑOL

data class Trampa(val frances: String, val significa: String, val ojo: String)

object Trampas {
    val falsosAmigos = listOf(
        Trampa("embarrassé(e)", "incómodo, apurado", "«Embarazada» se dice enceinte. ¡Cuidado en el médico!"),
        Trampa("constipé(e)", "estreñido", "«Resfriado» es enrhumé (j'ai un rhume)."),
        Trampa("excité(e)", "muy alterado; a menudo tiene sentido sexual", "Para «emocionado» usa enthousiaste, impatient o ému."),
        Trampa("la librairie", "la librería", "«Biblioteca» es la bibliothèque."),
        Trampa("le collège", "el colegio de 11 a 15 años (secundaria baja)", "La primaria es l'école élémentaire; luego le lycée."),
        Trampa("la carte", "la tarjeta / el mapa / la carta del restaurante", "Una carta que se envía es une lettre."),
        Trampa("rester", "quedarse", "«Restar» (matemáticas) es soustraire o enlever."),
        Trampa("attendre", "esperar", "«Atender» a alguien es s'occuper de, recevoir o servir."),
        Trampa("large", "ancho", "«Largo» es long."),
        Trampa("demander", "pedir / preguntar", "«Demandar» (a la justicia) es porter plainte contre o poursuivre."),
        Trampa("le bureau", "la oficina / el escritorio", "No es «buró» (mesita de noche = la table de chevet)."),
        Trampa("la nouvelle", "la noticia (o el relato corto)", "«Novela» es le roman."),
        Trampa("sauter", "saltar", "No es «saltear»; «saltarse algo» es sauter o ignorer."),
        Trampa("la tasse", "la taza", "«Tasa» (impuesto) es la taxe; «tasa» (índice) es le taux."),
        Trampa("le vase", "el florero", "«Vaso» es le verre."),
        Trampa("la salle", "la sala", "«Salir» es sortir; «la sal» es le sel."),
        Trampa("éventuel(le)", "posible, que puede ocurrir", "No significa «temporal». Contrato eventual = un CDD (contrat à durée déterminée).")
    )

    /** Sustantivos que cambian de género entre español y francés. */
    val generos = listOf(
        "la mer" to "el mar", "le lait" to "la leche", "la dent" to "el diente", "le nez" to "la nariz",
        "le sang" to "la sangre", "la couleur" to "el color", "la douleur" to "el dolor", "l'équipe (f)" to "el equipo",
        "le sel" to "la sal", "le miel" to "la miel", "la valeur" to "el valor", "l'analyse (f)" to "el análisis",
        "la méthode" to "el método", "le doute" to "la duda", "le front" to "la frente", "la fin" to "el fin",
        "la planète" to "el planeta", "le sourire" to "la sonrisa", "la peur" to "el miedo", "le mensonge" to "la mentira"
    )

    val errores = listOf(
        Trampa("J'ai trente ans.", "Tengo treinta años.", "Nunca «je suis trente ans»: la edad va con avoir."),
        Trampa("J'ai chaud / J'ai froid.", "Tengo calor / frío.", "«Je suis chaud» tiene sentido sexual."),
        Trampa("Je suis d'accord.", "Estoy de acuerdo.", "No «je suis en accord»."),
        Trampa("Je vais chez le médecin.", "Voy al médico.", "Con personas se usa chez, no «au médecin»."),
        Trampa("Ça me plaît / J'aime ça.", "Me gusta.", "«Je me plais» significa «me siento a gusto (en un sitio)»."),
        Trampa("Il a épousé Marie / Il s'est marié avec Marie.", "Se casó con María.", "No «il a marié Marie» (eso lo hace el alcalde)."),
        Trampa("Je viens de manger.", "Acabo de comer.", "«acabar de» = venir de + infinitivo."),
        Trampa("Il y a beaucoup de monde.", "Hay mucha gente.", "«gens» casi nunca va solo con «beaucoup»: se dice beaucoup de monde o beaucoup de gens."),
        Trampa("Je te le dis.", "Te lo digo.", "Orden: me/te/se/nous/vous + le/la/les + lui/leur. «Je le lui dis»."),
        Trampa("Assieds-toi / Asseyez-vous.", "Siéntate / Siéntese.", "En imperativo afirmativo el pronombre va detrás con guion.")
    )
}

// ============================================================ ESCRIBIR

data class Modelo(val categoria: String, val titulo: String, val texto: String)

object Modelos {
    val todos = listOf(
        Modelo("École", "Justificar la ausencia de un hijo",
            "Madame, Monsieur,\n\nJe vous informe que mon fils / ma fille [Prénom NOM], élève en classe de [classe], n'a pas pu assister aux cours le [date] en raison de [motif : maladie / rendez-vous médical].\n\nJe vous prie de bien vouloir excuser son absence.\n\nCordialement,\n[Prénom NOM]"),
        Modelo("École", "Pedir una cita con el profesor",
            "Madame, Monsieur,\n\nJe suis le père / la mère de [Prénom NOM], élève de votre classe. Je souhaiterais vous rencontrer afin de faire le point sur sa scolarité.\n\nJe suis disponible [jours et horaires]. Pourriez-vous m'indiquer le moment qui vous conviendrait ?\n\nJe vous remercie par avance.\n\nCordialement,\n[Prénom NOM]\n[Téléphone]"),
        Modelo("Santé", "Anular o cambiar una cita médica",
            "Bonjour,\n\nJ'avais rendez-vous avec le docteur [Nom] le [date] à [heure]. Malheureusement, je ne pourrai pas être présent(e).\n\nSerait-il possible de reporter ce rendez-vous à une autre date ?\n\nMerci d'avance et bonne journée,\n[Prénom NOM]\n[Téléphone]"),
        Modelo("Travail", "Pedir un día libre",
            "Bonjour [Prénom / Madame, Monsieur],\n\nJe souhaiterais poser un jour de congé le [date] pour des raisons personnelles. Je me suis organisé(e) pour que mes tâches en cours soient terminées avant cette date.\n\nPourriez-vous me confirmer si cela est possible ?\n\nJe vous remercie.\n\nCordialement,\n[Prénom NOM]"),
        Modelo("Travail", "Correo de seguimiento profesional",
            "Bonjour [Prénom],\n\nSuite à notre échange du [date], je me permets de revenir vers vous concernant [sujet].\n\nVous trouverez ci-joint [document]. N'hésitez pas à me faire part de vos remarques.\n\nJe reste à votre disposition pour tout complément d'information.\n\nBien cordialement,\n[Prénom NOM]"),
        Modelo("Administration", "Pedir información sobre un expediente",
            "Madame, Monsieur,\n\nJ'ai déposé le [date] une demande de [type de demande], enregistrée sous le numéro [numéro de dossier].\n\nN'ayant pas reçu de réponse à ce jour, je me permets de vous solliciter afin de connaître l'état d'avancement de mon dossier.\n\nJe vous saurais gré de bien vouloir me répondre dans les meilleurs délais.\n\nJe vous prie d'agréer, Madame, Monsieur, l'expression de mes salutations distinguées.\n\n[Prénom NOM]\n[Adresse]\n[Téléphone]"),
        Modelo("Logement", "Avisar al casero de un problema",
            "Madame, Monsieur,\n\nJe vous informe que [description du problème : fuite d'eau, chauffage en panne…] est constaté(e) dans le logement que je loue au [adresse] depuis le [date].\n\nCette réparation étant à la charge du propriétaire, je vous remercie de bien vouloir faire intervenir un professionnel rapidement.\n\nDans l'attente de votre réponse, je vous prie d'agréer, Madame, Monsieur, mes salutations distinguées.\n\n[Prénom NOM]"),
        Modelo("Réclamation", "Reclamar a una empresa",
            "Madame, Monsieur,\n\nLe [date], j'ai acheté / commandé [produit ou service] (référence : [numéro]). Or, [description du problème].\n\nPar conséquent, je vous demande de bien vouloir [remboursement / échange / réparation] dans un délai de [nombre] jours.\n\nVous trouverez ci-joint une copie de [facture / bon de commande].\n\nJe vous prie d'agréer, Madame, Monsieur, mes salutations distinguées.\n\n[Prénom NOM]")
    )

    val formulas = listOf(
        "Cordialement" to "Correo normal, trabajo o escuela.",
        "Bien cordialement" to "Un poco más cálido; muy usado en el trabajo.",
        "Je vous prie d'agréer, Madame, Monsieur, l'expression de mes salutations distinguées." to "Carta formal: administración, reclamaciones, empleo.",
        "Je reste à votre disposition pour tout renseignement complémentaire." to "Cerrar ofreciendo ayuda.",
        "Je vous remercie par avance de votre réponse." to "Agradecer antes de la respuesta.",
        "Bonne journée / Belle journée" to "Cierre amable en correos cortos."
    )

    val conectores = listOf(
        "Para empezar" to "Tout d'abord, D'une part, Premièrement",
        "Para añadir" to "De plus, En outre, Par ailleurs, D'autre part",
        "Para oponer" to "Cependant, Néanmoins, Toutefois, En revanche, Pourtant",
        "Para conceder" to "Bien que (+ subj.), Même si, Certes… mais",
        "Causa" to "En effet, Car, Puisque, Étant donné que",
        "Consecuencia" to "Donc, Ainsi, C'est pourquoi, Par conséquent",
        "Ejemplo" to "Par exemple, Notamment, C'est le cas de",
        "Para concluir" to "En conclusion, Pour conclure, En définitive"
    )
}
