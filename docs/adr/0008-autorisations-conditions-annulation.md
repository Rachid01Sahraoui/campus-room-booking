# Autorisations et conditions temporelles d'annulation

Le brief permet à chacun d'annuler « si ses plans changent ». Nous avons décidé que seul le **User** propriétaire d'une **Booking** — celui qui l'a initialement effectuée, vérifié par son identifiant unique de session — peut l'annuler. Un **Student** ne peut pas annuler la **Booking** d'un autre **User**, et un **Staff** ne dispose d'aucun privilège supplémentaire pour annuler celle d'autrui. L'annulation n'est possible que si l'heure de début du **Time Slot** est strictement future, comparée à la date et l'heure du serveur dans `Africa/Casablanca` (ADR-0005) : elle est interdite si le créneau a commencé, si l'heure de début est exactement atteinte, si le créneau est terminé ou si la **Booking** est déjà annulée. Aucun délai minimum supplémentaire n'est imposé. Une annulation réussie libère immédiatement le créneau, la **Booking** annulée ne provoque plus de **Booking Conflict**, et un autre **User** autorisé peut réserver ce créneau si les autres règles sont respectées. Le bouton d'annulation n'est proposé qu'au propriétaire d'une **Booking** encore annulable ; une confirmation est demandée avant l'action et un message confirme la réussite. Les droits de propriété et les conditions temporelles sont systématiquement vérifiés côté serveur, même en cas de requête directe ; toute tentative non autorisée est refusée avec un message explicite sans modifier les données existantes. La conservation des **Booking** annulées, leur statut et leur historique sont traités dans l'ADR suivant.

## Faiblesse observée pendant le Warm-up

Dans le prototype, chaque **Booking** affichait un bouton « Cancel » et le service supprimait la ligne sans vérifier son propriétaire : n'importe quel utilisateur sélectionné pouvait donc annuler la réservation d'un autre. Cette décision corrige explicitement ce comportement.

## Considered Options

- **Annulation par tout utilisateur** : rejetée, car le prototype le faisait déjà sans contrôle et cela détruit la confiance dans le planning.
- **Annulation permise à tout Staff pour n'importe quelle Booking** : rejetée, car aucun rôle administrateur n'existe et cela donnerait un privilège non demandé.
- **Annulation possible jusqu'à la fin du créneau, même après le début** : rejetée, car elle libérerait rétroactivement une salle déjà occupée.
- **Ne contrôler les droits que dans l'interface** : rejeté, car une requête directe contournerait la protection ; le serveur doit vérifier la propriété et le temps.
- **Imposer un délai de prévenance avant le début** : rejeté pour l'instant, car aucun délai minimum supplémentaire n'est retenu.

## Consequences

- La propriété repose sur l'identifiant unique du **User** actif dans la session, jamais sur son nom ou son courriel.
- Une **Booking** annulée libère son **Time Slot** pour tous les utilisateurs autorisés.
- L'interface masque le bouton d'annulation aux non-propriétaires et aux réservations non annulables, sans se substituer au contrôle serveur.
- La conservation ou la suppression de la **Booking** annulée reste à trancher à la question suivante.

## Cas limites

| Acteur et situation | Annulation autorisée ? | Raison |
| --- | --- | --- |
| Propriétaire, début du créneau strictement futur | Oui | Seul cas autorisé |
| Autre **Student**, début futur | Non | Non-propriétaire |
| **Staff** non propriétaire, début futur | Non | Aucun privilège du **Staff** sur les réservations d'autrui |
| Propriétaire, heure de début exactement atteinte | Non | Le début doit être strictement futur |
| Propriétaire, créneau déjà commencé | Non | Créneau commencé |
| Propriétaire, créneau terminé | Non | Créneau terminé |
| Propriétaire, **Booking** déjà annulée | Non | Déjà annulée |
| Propriétaire, annulation réussie puis autre **User** sur le même créneau | Réservation possible | Le créneau est immédiatement libéré et ne bloque plus |
