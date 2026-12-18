# Limite d'anticipation des réservations

## Contexte

Sans borne future, une **Room** pourrait être réservée des mois à l'avance et bloquée pour les autres usagers. Nous avons décidé qu'une **Booking** peut être créée au maximum 30 jours calendaires à l'avance, limite incluse : la date maximale autorisée est la date actuelle du campus augmentée de 30 jours. Le calcul se fait en jours calendaires, pas en jours ouvrables, et la comparaison porte sur les dates calendaires indépendamment de l'heure pour le calcul de la limite maximale. La date actuelle est déterminée côté serveur dans le fuseau `Africa/Casablanca`, conformément à l'ADR-0005. Une réservation pour aujourd'hui reste possible si son heure de début est strictement future ; une réservation à J+30 est autorisée ; une réservation à J+31 ou au-delà est refusée. Un dimanche reste interdit conformément aux **Opening Hours**, et si J+30 tombe un dimanche, la limite n'est pas prolongée au lundi suivant. La règle s'applique aux **Student** et aux **Staff**, pour les **Standard Room** comme pour les **Special Room**, sans exception. Le calendrier ne permet de sélectionner que les dates entre aujourd'hui et J+30 inclus, en tenant compte des jours de fermeture ; l'utilisateur est informé de la limite de 30 jours et un message explicite est affiché en cas de dépassement. Le serveur vérifie la limite au moment de chaque soumission et refuse toute demande hors période sans enregistrer de réservation. La valeur de 30 jours est centralisée pour faciliter son évolution ; les tests automatisés devront couvrir J+30, J+31, les changements de mois et d'année avec une horloge contrôlable.

## Considered Options

- **Horizon de 14 jours ou de 7 jours** : rejetés, car trop restrictifs pour planifier des besoins semestriels.
- **Aucune limite d'anticipation** : rejetée, car elle favorise l'accaparement des salles à long terme.
- **Compter en jours ouvrables** : rejeté, car la règle retenue est exprimée en jours calendaires, simples à comprendre et à tester.
- **Étendre automatiquement la limite au lundi si J+30 tombe un dimanche** : rejeté, car cela compliquerait la règle sans besoin exprimé ; le dimanche reste simplement interdit.
- **Calculer la limite à partir de l'horloge du navigateur** : rejeté, car seule l'horloge serveur dans `Africa/Casablanca` fait foi.

## Consequences

- Les réservations sont possibles de la date actuelle à J+30 inclus, hors dimanches et autres règles déjà définies.
- La limite de 30 jours est une constante métier centralisée, modifiable en un seul endroit.
- Les tests devront intégrer des bornes de mois et d'année (par exemple fin décembre, fin février, année bissextile) avec une horloge contrôlable.

## Cas limites

| Date actuelle du campus | Date demandée | Valide ? | Explication |
| --- | --- | --- | --- |
| 18/12/2026 | 18/12/2026 | Oui si début futur | Aujourd'hui accepté sous réserve de l'heure de début strictement future (ADR-0005) |
| 18/12/2026 | 17/12/2026 | Non | Date passée |
| 14/12/2026 | 13/01/2027 (J+30) | Oui | Borne supérieure incluse, changement d'année traversé ; J+30 est un mercredi |
| 14/12/2026 | 14/01/2027 (J+31) | Non | Dépasse J+30 |
| 31/12/2026 | 30/01/2027 (J+30) | Oui | Changement d'année traversé ; J+30 est un samedi |
| 18/12/2026 | 17/01/2027 (J+30) | Non | J+30 est un dimanche : les **Opening Hours** l'interdisent et la limite n'est pas reportée au lundi 18/01 |
