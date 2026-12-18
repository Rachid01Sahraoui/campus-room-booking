# Horaires d'ouverture et granularité des créneaux

Pour encadrer les **Time Slot** réservables dans un contexte universitaire, nous avons décidé que toutes les **Room** partagent les mêmes **Opening Hours** : du lundi au samedi inclus, de 08 h 00 à 20 h 00, sans réservation le dimanche. Une **Booking** peut commencer à 08 h 00 et se terminer à 20 h 00, sans jamais dépasser ces bornes. Les heures de début et de fin respectent une **Time Slot Granularity** de 30 minutes (08 h 00, 08 h 30, 09 h 00…). Toutes les dates et heures sont interprétées dans le fuseau horaire local du campus `Africa/Casablanca`. L'interface affiche l'heure au format 24 heures, propose des horaires sélectionnables par pas de 30 minutes, empêche la sélection des créneaux invalides lorsque c'est possible et explique les refus. Les mêmes règles sont vérifiées côté serveur pour les **Student** comme pour les **Staff**, sans exception, et les horaires sont définis de manière centralisée pour faciliter leur évolution. Les jours fériés et les vacances universitaires restent hors périmètre.

## Considered Options

- **Ouverture 7 jours sur 7, dimanche compris** : rejetée, car le contexte universitaire retenu ferme le dimanche.
- **Aucune limite horaire (00 h–24 h)** : rejetée, car elle autorise des réservations nocturnes irréalistes et des créneaux par défaut absurdes.
- **Horaires propres à chaque salle** : rejetés, car ils ajoutent des données et des règles de gestion hors du périmètre initial.
- **Granularité à la minute** : rejetée, car elle complique la sélection et la saisie sans bénéfice pour l'usage visé.
- **Validation uniquement dans l'interface** : rejetée, car les règles doivent aussi être contrôlées côté serveur.
- **Fuseau horaire du serveur ou UTC** : rejeté, car les réservations doivent être interprétées selon l'heure locale du campus (`Africa/Casablanca`).

## Consequences

- Le dimanche et les créneaux hors 08 h 00–20 h 00 sont refusés.
- Les horaires non alignés sur 30 minutes (08 h 15, 09 h 10, 10 h 45…) sont refusés.
- Une réservation de 19 h 30 à 20 h 00 est valide ; une réservation finissant à 20 h 30 est refusée.
- Les règles horaires sont centralisées et testables indépendamment de l'interface.
- Les jours fériés et les vacances universitaires ne sont pas pris en compte dans cette version.
