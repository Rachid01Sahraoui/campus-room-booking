# Définition des réservations et gestion des conflits

Le brief dénonce les doubles réservations fréquentes. Nous avons décidé qu'une **Booking** associe un **User**, une **Room**, une date et un **Time Slot** semi-ouvert `[startTime, endTime)` commençant et se terminant le même jour, avec `endTime` strictement supérieure à `startTime`. Deux **Booking** actives sont en conflit lorsqu'elles concernent la même **Room**, à la même date, avec un chevauchement même partiel : `newStart < existingEnd AND newEnd > existingStart`. Les **Booking** consécutives et les réservations simultanées de **Room** différentes, y compris par un même **User**, sont autorisées. Les **Booking** annulées ne bloquent plus la disponibilité. En cas de **Booking Conflict**, la nouvelle demande est refusée avec un message explicite sans modifier la réservation existante ; la règle s'applique aux **Student** comme aux **Staff**. Enfin, deux demandes simultanées visant la même **Room** sur des créneaux incompatibles doivent conduire à n'en accepter qu'une seule ; la stratégie technique d'accès concurrentiel sera choisie lors de la conception technique.

## Considered Options

- **Une seule réservation par salle et par jour** : rejetée, car trop grossière et incompatible avec l'usage courant de créneaux successifs dans une journée.
- **Interdire à un même utilisateur d'avoir deux réservations qui se chevauchent, même dans des salles différentes** : rejeté, car non demandé et contraire au besoin légitime de réserver deux salles en parallèle (par exemple un événement).
- **Intervalles fermés `[startTime, endTime]`** : rejetés, car un créneau se terminant à 11 h et un autre commençant à 11 h seraient déclarés en conflit, alors que les réservations consécutives doivent être permises.
- **Vérifier les conflits uniquement à l'affichage ou côté client** : rejeté, car insuffisant pour empêcher un double-bookage ; le contrôle doit être fait au moment de l'enregistrement.

## Consequences

- Les réservations consécutives restent possibles, par exemple 10 h–11 h puis 11 h–12 h.
- Un même **User** peut réserver plusieurs **Room** différentes au même horaire.
- Une **Booking** annulée libère son **Time Slot** pour une nouvelle réservation.
- Deux requêtes concurrentes sur la même **Room** ne peuvent pas produire deux **Booking** actives en conflit ; la stratégie technique (verrouillage, contrainte, transaction) reste à définir en conception technique.
- Les **Student** et les **Staff** respectent les mêmes règles de **Booking Conflict**.

## Exemples de chevauchement

Même **Room**, même date, réservation existante active de 10 h à 12 h :

| Nouvelle demande | Conflit ? | Explication |
| --- | --- | --- |
| 11 h–13 h | Oui | `11 < 12` et `13 > 10` |
| 10 h–12 h | Oui | Chevauchement total |
| 10 h 30–11 h 30 | Oui | La nouvelle est incluse dans l'existante |
| 09 h–10 h | Non | `10 > 10` est faux : créneaux consécutifs |
| 12 h–13 h | Non | `12 < 12` est faux : créneaux consécutifs |
| 10 h–10 h 30 | Oui | Même heure de début |
| 11 h 30–12 h | Oui | La nouvelle finit à la fin de l'existante mais commence avant |

Si la réservation existante de 10 h à 12 h est annulée, une demande de 11 h à 13 h n'est plus en conflit. Une demande pour une autre **Room** le même jour de 10 h à 12 h n'est pas en conflit.
