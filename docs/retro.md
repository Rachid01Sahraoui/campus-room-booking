# Rétrospective · 18 décembre 2026

Lors de la session OpenCode « Retro Campus », trois pistes ont été proposées. Codex a appliqué les deux premières ci-dessous. La validation de ces choix par l’équipe reste à faire.

1. **Stabiliser le temps.** La [PR #14](https://github.com/Rachid01Sahraoui/campus-room-booking/pull/14) a échoué lorsque la date d’annulation affichée suivait l’horloge système. Une première correction a importé FixedCampus. L’annotation commune CampusWebTest rassemble maintenant Spring, MockMvc et cette horloge. Le test de démarrage conserve la configuration réelle.
2. **Relier les documents.** AGENTS.md renvoie à la spécification, au découpage et au journal. Les durées absentes restent identifiées. À la prochaine séance, noter les noms et la durée humaine dès la fin du travail.
3. **À étudier.** OpenCode proposait aussi des contrôles d’architecture et de style. Le projet garde le build Maven actuel, avec des tests fonctionnels de non-régression.

## Retour sur la méthode

La première version de la vérification PowerShell a tronqué le flux Maven avant sa fin. La CI a bloqué la fusion. La commande de livraison attend désormais la fin de Maven et contrôle son code de sortie. Les tests du planning comparent aussi l’état des cases car un nom correct pouvait apparaître avec un lien encore actif.

Les scripts d’accompagnement ne remplacent ni le travail en binôme ni le contrôle du plan par l’enseignant. Les sessions T1 à T6 d’OpenCode ont servi de conseil sur les tests. Codex a écrit les tests et les implémentations. Aucun entretien, temps humain, passage oral ou accord externe supplémentaire n’est présumé.
