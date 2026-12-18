# Spécification — Campus Room Booking

## Problème et solution
Les salles sont doublement réservées et personne ne sait qui les occupe. L'application web permet à des **User** simulés de choisir leur identité en session, consulter les disponibilités, réserver une **Room** et annuler. Simulation pédagogique sans authentification réelle ; règles vérifiées côté serveur. Interface et messages en anglais, heures au format 24 h (hypothèse Q13 à relire).

## Glossaire de référence
Le vocabulaire de `GLOSSARY.md` fait foi : **User** (`STUDENT`/`STAFF`), **Room** (**Standard Room** ou **Special Room** selon `restricted`), **Time Slot** semi-ouvert `[startTime, endTime)`, **Opening Hours**, **Time Slot Granularity**, **Booking**, **Booking Conflict**, **Booking Status** (`ACTIVE`/`CANCELLED`), **Cancellation**, **Room Schedule**, **Booking History**.

## User stories
1. En tant que **User**, je veux sélectionner une identité simulée active en session, afin d'agir sous mon identité et mon **Role**.
2. En tant que **User**, je veux consulter le **Room Schedule** de toutes les **Room**, y compris les **Special Room**, afin de voir les créneaux libres ou occupés et qui a réservé.
3. En tant que **User**, je veux créer une **Booking** valide, afin d'occuper une salle sans conflit.
4. En tant que **Student** ou **Staff**, je veux que restrictions et validations soient contrôlées par le serveur, afin que les règles s'appliquent à tous sans contournement.
5. En tant que **User** propriétaire, je veux annuler ma **Booking** avant son début, afin de libérer le créneau tout en conservant la trace.
6. En tant que **User**, je veux consulter uniquement ma **Booking History**, afin de suivre mes réservations à venir, en cours, passées et annulées.

## Critères vérifiables
- **Données fictives** : au moins deux **Student**, deux **Staff**, une **Standard Room** et une **Special Room** ; noms, courriels et libellés ne sont pas imposés. Catalogue Q12 (nom, bâtiment, capacité indicative jamais contrôlée) à relire.
- **Session** : l'identité active en session seule fait foi ; le propriétaire n'est jamais transmis dans la requête de création ; changer de **User** actualise **My Bookings** ; aucun mot de passe ni inscription.
- **Planning** : date entre aujourd'hui et J+30 inclus, dimanches désactivés ; grille 08 h 00–20 h 00 par pas de 30 min dans `Africa/Casablanca`, filtre facultatif par **Room** ; clic sur créneau libre ouvrant un formulaire prérempli ; aucune modification directe d'une **Booking** (Q14 à relire).
- **Création refusée sans écriture** si : **Special Room** demandée par un **Student** ; date passée ou début non strictement futur ; J+31 ; dimanche ; hors **Opening Hours** ou non aligné sur 30 min ; durée inférieure à 30 min ou supérieure à 4 h ; **Booking Conflict** actif même partiel sur la même **Room** et date. Créneaux consécutifs et **Room** différentes simultanées acceptés. Deux demandes concurrentes incompatibles : une seule acceptée.
- **Cycle de vie** : création `ACTIVE` avec `createdAt` ; annulation par le propriétaire seul, début strictement futur et statut `ACTIVE` ; passage atomique à `CANCELLED` avec `cancelledAt` ; ni suppression ni réactivation ; créneau immédiatement libre.
- **Visibilité** : **Room Schedule** affiche les seules **Booking** `ACTIVE` avec **Room**, date, début, fin et nom du propriétaire ; masque `CANCELLED`, courriel, identifiant technique et rôle. **Booking History** personnelle uniquement : **Room**, date, horaires, statut, `createdAt`, `cancelledAt` ; catégories à venir, en cours, passée, annulée ; aucun historique global.

## Tests et périmètre
Tests JUnit du métier (règles, bornes, horloge injectable) et tests web MockMvc avec H2 en mémoire ; seuls les comportements observables sont testés. Base H2 recréée à chaque démarrage. Hors périmètre : authentification réelle, administration des salles, équipements, jours fériés et vacances, quotas.

## Points à relire (Q11–Q14)
- **Q11** : aucun quota journalier ni plafond cumulé ; réservations multiples et consécutives autorisées.
- **Q12–Q14 et H2 en mémoire** : hypothèses de l'ADR-0011.

## Évolution simulée après la première version
US2 inclut le [filtre facultatif de capacité minimale](change-request.md). Le nombre de participants reste hors du formulaire de réservation.
