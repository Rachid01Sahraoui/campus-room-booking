# Limites de durée des réservations

## Contexte

Sans borne de durée, une même **Booking** pourrait accaparer une **Room** sur toute l'amplitude d'ouverture, ou être d'une longueur dégénérée. Nous avons décidé que la durée d'une **Booking** — différence entre `endTime` et `startTime` de son **Time Slot** — est comprise entre 30 minutes et 4 heures (240 minutes), bornes incluses, et qu'elle est un multiple de 30 minutes conformément à la **Time Slot Granularity**. Les durées autorisées sont donc 30 min, 1 h, 1 h 30, 2 h, 2 h 30, 3 h, 3 h 30 et 4 h. Ces limites s'appliquent de manière identique aux **Student** et aux **Staff**, ainsi qu'aux **Standard Room** et aux **Special Room**, sans exception dans le périmètre initial. Une durée valide ne dispense d'aucune autre règle : **Opening Hours**, **Time Slot Granularity**, absence de **Booking Conflict**, début strictement futur et autorisation de réserver la salle. L'interface ne propose que des heures de fin compatibles avec l'heure de début, la durée maximale et l'heure de fermeture, et affiche un message explicite lorsque la durée est invalide. Le serveur vérifie systématiquement la durée avant d'enregistrer et refuse toute demande non conforme sans modifier les données existantes. La limite de 4 heures s'applique à chaque **Booking** individuelle ; les réservations multiples, les quotas journaliers et le cumul de réservations consécutives par un même **User** sont traités dans la section « Réservations multiples et quotas » ci-dessous, retenue comme hypothèse de travail à relire par l'équipe.

## Considered Options

- **Aucune durée minimale ni maximale** : rejetée, car elle autorise des réservations dégénérées ou l'accaparement d'une salle sur toute la journée.
- **Durée minimale d'une heure et maximale de 2 heures** : rejetée, car trop restrictive pour des événements ou des cours plus longs.
- **Durée maximale égale à toute l'amplitude d'ouverture (12 heures)** : rejetée, car elle n'empêche pas un utilisateur de bloquer seul une salle toute la journée.
- **Limites différentes selon le rôle ou le type de salle** : rejetées, car aucune exception n'est prévue dans le périmètre initial.
- **Ne contrôler la durée que dans l'interface** : rejeté, car une requête directe pourrait contourner la règle ; le serveur doit vérifier systématiquement.

## Consequences

- Une durée de 30 minutes comme de 4 heures est acceptée ; une durée de 15 minutes, 45 minutes, 4 h 30 ou 0 minute est refusée.
- Les bornes de durée se combinent avec les **Opening Hours** : une réservation de 4 heures commençant à 17 h est refusée parce qu'elle dépasserait 20 h, même si sa durée est valide.
- Les **Staff** ne bénéficient d'aucune dérogation de durée, y compris dans une **Special Room**.
- Les quotas par utilisateur et le cumul de réservations sont régis par l'hypothèse de travail ci-dessous.

## Réservations multiples et quotas (hypothèse de travail, Q11)

À relire par l'équipe : aucune décision définitive n'est encore prise sur les réservations multiples. L'hypothèse de travail retenue est l'absence de quota journalier et de plafond cumulé de durée par **User**. Un même **User** peut donc créer plusieurs **Booking** le même jour, y compris des créneaux consécutifs dans la même **Room** ou dans des **Room** différentes, sous réserve des règles déjà validées : durée maximale de 4 heures par **Booking**, absence de **Booking Conflict** sur une même **Room**, **Opening Hours**, **Time Slot Granularity**, début strictement futur, limite d'anticipation de J+30 et autorisation de réserver la salle.

Alternatives rejetées à ce stade :

- **Quota journalier maximal de 8 heures cumulées par User** : rejeté faute de besoin exprimé dans le brief, et susceptible de gêner des usages légitimes.
- **Interdiction d'enchaîner deux Booking consécutives dans la même Room pour un même User** : rejetée pour la même raison, et non demandée.

Conséquences de l'hypothèse : aucun plafond cumulé n'est contrôlé côté serveur ni affiché dans l'interface ; si un abus apparaît, un quota pourra être décidé séparément.

## Cas limites

| Demande (même **Room**, même jour, sans conflit) | Durée | Valide ? | Raison |
| --- | --- | --- | --- |
| 10 h 00–10 h 30 | 30 min | Oui | Borne minimale incluse |
| 10 h 00–10 h 15 | 15 min | Non | Inférieure à 30 min et non alignée sur 30 min |
| 10 h 00–10 h 45 | 45 min | Non | Non multiple de 30 min |
| 10 h 00–12 h 00 | 2 h | Oui | Multiple de 30 min dans les bornes |
| 10 h 00–14 h 00 | 4 h | Oui | Borne maximale incluse |
| 10 h 00–14 h 30 | 4 h 30 | Non | Dépasse 4 h |
| 16 h 00–20 h 00 | 4 h | Oui | Durée valide et fermeture à 20 h 00 |
| 17 h 00–20 h 00 | 3 h | Oui | Durée valide et fermeture à 20 h 00 |
| 17 h 00–21 h 00 | 4 h | Non | Dépasse les **Opening Hours** |
| 19 h 30–20 h 00 | 30 min | Oui | Borne minimale et fermeture à 20 h 00 |
