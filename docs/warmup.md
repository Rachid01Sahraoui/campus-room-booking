# Warm-up — Ce que l’agent a décidé seul

Le 18/12/2026, nous avons testé la demande « Build a page to book a room. » sur la branche [`experiment/warmup`](https://github.com/Rachid01Sahraoui/campus-room-booking/tree/experiment/warmup), à partir du commit `007fe42`. OpenCode a utilisé DeepSeek V4.1 Flash 1214 Free. La durée affichée est de 4 min 1 s.

## Conditions de l’expérience

Le dépôt contenait déjà le brief, les instructions de développement et les skills. L’agent a exploré les fichiers et les bibliothèques disponibles. Il n’a posé aucune question métier avant de coder. La trace ne permet pas de confirmer chaque fichier lu ni l’activation d’un skill particulier.

## Décisions à discuter pendant le Grilling

| Sujet | Choix du prototype | Question à trancher |
| --- | --- | --- |
| Identité | Saisie du nom et de l’adresse électronique à chaque réservation. | Quelles données faut-il demander si on simule des utilisateurs ? |
| Salles spéciales | Le rôle Staff autorise la réservation. Chacun peut le sélectionner dans le formulaire. | Quels rôles et quelles salles faut-il associer aux utilisateurs simulés ? |
| Catalogue | Cinq salles de démonstration avec bâtiment et capacité. | Quelles informations faut-il afficher et la capacité doit-elle limiter les réservations ? |
| Disponibilités | La page montre les réservations du jour. Il faut en déduire les créneaux libres. | Faut-il afficher directement les créneaux disponibles pour une salle donnée ? |
| Horaires | Les créneaux consécutifs sont autorisés. Le service ne fixe ni horaires d’ouverture ni durée maximale. | Quelles limites appliquer et faut-il un délai entre deux réservations ? |
| Annulation | Chaque réservation possède un bouton Cancel. Le service supprime la ligne sans vérifier le propriétaire. | Qui peut annuler, jusqu’à quand et faut-il conserver l’historique ? |
| Visibilité | Le planning affiche le nom de la personne qui a réservé. L’interface est en anglais. | Qui peut consulter ces noms et quelle langue privilégier ? |

## Vérification et limites

OpenCode rapporte avoir écrit les tests en premier et observé un échec de compilation lié aux classes absentes. Les rapports Maven Surefire confirment 16 tests réussis, dont 8 tests du service, 7 tests web et le test de démarrage déjà présent. Aucun échec, aucune erreur, aucun test ignoré.

La lecture de `BookingService.java` révèle deux limites à tester dans la future application.

- Le service compare la date au jour courant. À 15 h, son contrôle du passé ne rejette pas un créneau de 9 h à 10 h le même jour.
- La vérification des conflits précède l’enregistrement sans verrouillage explicite. Deux demandes simultanées pourraient passer le contrôle. Ce risque n’a pas été reproduit.

OpenCode signale aussi une liste de salles vide lors de la première requête, puis remplie au rechargement. Son explication liée au démarrage reste à confirmer.

## Essais manuels du 18 décembre 2026

Le testeur rapporte cinq essais réussis. Les captures montrent le refus d’un conflit dans une même salle et la possibilité de réserver deux salles différentes aux mêmes heures. Elles ne documentent ni l’annulation ni le traitement des heures passées.

### 1. Première réservation

Le planning est vide. Le formulaire affiche 12:00 AM (minuit). La confirmation suivante fait foi pour l’heure enregistrée.

![Formulaire initial](images/warmup/01-formulaire.png)

Rachid Test obtient Study Room 3 de 10 h à 12 h.

![Confirmation du créneau](images/warmup/02-confirmation.png)

### 2. Refus du chevauchement

Ahmed Test prépare une demande de 11 h à 13 h. La salle reste à sélectionner.

![Deuxième demande](images/warmup/03-seconde-demande.png)

Le serveur refuse Study Room 3, déjà occupée entre 11 h et 12 h. Le formulaire conserve les valeurs saisies. Cette vérification concerne deux demandes successives.

![Conflit dans Study Room 3](images/warmup/04-conflit.png)

### 3. Accès à une salle restreinte

La demande pour Boardroom est refusée avec le rôle Student. Le message invite à choisir Staff.

![Refus pour le rôle Student](images/warmup/05-restriction.png)

Boardroom est ensuite confirmée pour Ahmed Test de 11 h à 13 h. Les deux salles sont occupées entre 11 h et 12 h. Le formulaire réinitialisé ne révèle pas le rôle soumis.

![Confirmation et planning des deux salles](images/warmup/06-planning.png)

Le [prototype et ses tests](https://github.com/Rachid01Sahraoui/campus-room-booking/tree/af3c4f8e29a5c608e903c8c6b6b779d63dcc39c2) restent consultables séparément pour la soutenance. Seuls les documents et captures rejoignent `main`.

## Conclusion pour le rapport

La demande initiale a produit une page utilisable et 15 nouveaux tests. Pourtant, aucun échange ne nous a permis de choisir qui pouvait annuler une réservation. Les tests valident donc aussi des choix faits par l’agent. Après le Grilling, nous comparerons ces choix aux règles retenues en citant le glossaire, les ADR et les tests correspondants.
