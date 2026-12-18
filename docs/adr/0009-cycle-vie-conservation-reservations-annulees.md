# Cycle de vie et conservation des réservations annulées

Une **Cancellation** ne doit pas effacer l'information utile au planning et à la traçabilité. Nous avons décidé que chaque **Booking** porte un **Booking Status** à deux valeurs : `ACTIVE` (enregistrée et non annulée) et `CANCELLED` (annulée par son propriétaire). Toute nouvelle **Booking** est créée `ACTIVE`. Lors d'une annulation, la **Booking** n'est jamais supprimée physiquement : son statut passe de `ACTIVE` à `CANCELLED`, ses informations initiales sont conservées (identifiant, **User** propriétaire, **Room**, date, heure de début, heure de fin) et deux informations de traçabilité sont ajoutées : `createdAt` (date et heure de création) et `cancelledAt` (date et heure d'annulation, renseignée uniquement si la **Booking** est annulée). Aucun motif d'annulation n'est exigé. Seules les **Booking** `ACTIVE` comptent pour la détection des **Booking Conflict** et le calcul des disponibilités ; une **Booking** `CANCELLED` libère immédiatement son créneau et une nouvelle réservation sur ce créneau crée une nouvelle **Booking** avec son propre identifiant. La transition `ACTIVE` → `CANCELLED` n'est autorisée que dans les conditions de l'ADR-0008 ; une **Booking** `CANCELLED` ne peut être ni réactivée ni annulée une seconde fois. Il n'existe pas de statut `COMPLETED` : une réservation terminée naturellement reste `ACTIVE`, et son caractère passé, en cours ou futur est déduit dynamiquement de ses dates et heures. Les **Booking** annulées restent dans l'historique avec une indication visuelle claire de leur statut et n'apparaissent pas comme des créneaux occupés dans le planning des disponibilités ; leurs règles de visibilité seront précisées ensuite. La modification du statut et l'enregistrement de `cancelledAt` se font dans une même transaction, et une annulation refusée ne modifie aucune donnée.

## Différence avec le Warm-up

Le prototype supprimait physiquement la ligne de la réservation lors de l'annulation. Cette approche effaçait toute trace de la réservation et de son annulation. La présente décision la remplace par une suppression logique via le **Booking Status** `CANCELLED`, sans effacement des données.

## Considered Options

- **Suppression physique de la ligne (Warm-up)** : rejetée, car elle détruit l'historique et la traçabilité de qui avait réservé.
- **Ajout d'un statut `COMPLETED`** : rejeté, car le caractère passé, en cours ou futur se déduit des dates et heures ; un statut supplémentaire créerait des transitions à maintenir sans besoin.
- **Réactivation d'une réservation annulée** : rejetée, car une nouvelle réservation sur le même créneau doit avoir son propre identifiant et ne pas réécrire l'historique.
- **Archivage dans une table séparée** : rejeté, car il complique le modèle sans bénéfice pour ce domaine.
- **Suppression différée après quelques jours** : rejetée, car elle contredit la conservation de l'historique.

## Consequences

- Le statut `ACTIVE` signifie « non annulée », pas « en cours » : une **Booking** passée reste `ACTIVE`.
- Seules les **Booking** `ACTIVE` bloquent un créneau ; les `CANCELLED` restent consultables dans l'historique avec un marquage visuel.
- Une nouvelle réservation sur un créneau libéré possède un nouvel identifiant distinct de la **Booking** annulée.
- L'atomicité statut + `cancelledAt` doit être garantie ; en cas d'échec ou de refus, aucune donnée n'est modifiée.

## Cas limites

| Situation | Résultat |
| --- | --- |
| Annulation réussie d'une **Booking** `ACTIVE` dont le début est futur | Statut `CANCELLED`, `cancelledAt` renseignée, créneau immédiatement libre |
| Deuxième annulation sur une **Booking** `CANCELLED` | Refusée, aucune donnée modifiée |
| Tentative de réactivation d'une **Booking** `CANCELLED` | Impossible, aucun statut `ACTIVE` restauré |
| **Booking** `ACTIVE` dont le créneau est terminé | Reste `ACTIVE`, statut inchangé, considérée passée dynamiquement |
| Nouvelle réservation sur le créneau d'une **Booking** `CANCELLED` | Nouvelle **Booking** avec nouvel identifiant, statut `ACTIVE` |
| Annulation refusée (non-propriétaire, créneau commencé, etc.) | Aucune modification du statut ni de `cancelledAt` |
