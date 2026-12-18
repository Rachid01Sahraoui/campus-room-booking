# Validation temporelle des réservations

## Contexte

Le brief exige un planning fiable. Pendant le Warm-up, le service comparait seulement la date au jour courant : à 15 h, il acceptait encore un créneau de 09 h à 10 h le même jour. Nous avons décidé qu'une **Booking** ne peut être créée que si la date et l'heure de début de son **Time Slot** sont strictement postérieures à la date et à l'heure actuelles. Sont donc refusés : toute date passée, tout créneau déjà commencé ou terminé aujourd'hui, et toute réservation dont l'heure de début est exactement l'heure actuelle. Aucun délai minimum supplémentaire avant le début n'est imposé pour le moment. La comparaison utilise la date et l'heure complètes du serveur dans le fuseau `Africa/Casablanca`, jamais l'horloge du navigateur. La validité temporelle est vérifiée côté serveur au moment de chaque soumission, même si le formulaire a été ouvert auparavant : par exemple, une demande préparée à 14 h 55 pour 15 h 00 mais soumise à 15 h 02 est refusée. Les dates passées sont désactivées dans le calendrier lorsque c'est possible, les créneaux déjà commencés ou terminés sont indisponibles à la réservation et un message explicite est affiché en cas de tentative. La règle s'applique aux **Student** comme aux **Staff**, sans exception.

## Considered Options

- **Comparer uniquement la date (comportement du Warm-up)** : rejeté, car à 15 h un créneau de 09 h à 10 h le même jour restait acceptable ; la faiblesse observée pendant le Warm-up motive précisément cette décision.
- **Accepter un créneau déjà commencé tant que son heure de fin est future** : rejeté, car cela autorise une réservation à cheval sur le présent.
- **Utiliser l'horloge du navigateur comme référence** : rejeté, car elle peut être fausse ou manipulée ; seule l'horloge serveur fait foi.
- **Valider uniquement à l'ouverture du formulaire** : rejeté, car un formulaire laissé ouvert devient obsolète, comme le montre l'exemple 14 h 55 / 15 h 02.
- **Imposer dès maintenant un délai de prévenance avant le début du créneau** : rejeté pour l'instant, car aucun délai minimum supplémentaire n'est retenu à ce stade.

## Consequences

- Toute la validation temporelle repose sur le fuseau `Africa/Casablanca` et sur l'heure serveur.
- Les tests automatisés devront être déterministes : l'implémentation future devra s'appuyer sur une horloge contrôlable (par exemple `java.time.Clock` injectable) plutôt que sur l'heure système implicite.
- L'interface aide l'utilisateur en désactivant les dates passées et les créneaux indisponibles, mais le serveur reste l'arbitre.
- Les règles de durée minimale, de durée maximale et de limite d'anticipation restent à préciser.
