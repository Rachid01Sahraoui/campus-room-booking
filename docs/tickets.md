# Tickets — Campus Room Booking

Six tranches verticales, dépendance linéaire. Chaque tranche est démontrable et vérifiée par MockMvc sur H2.

## T1 Catalogue

**US** : En tant que **User**, je consulte le catalogue des **Room** sur `/`.

**Critères** :
- [ ] H2 fournit au moins une **Standard Room** et une **Special Room**.
- [ ] Chaque **Room** affiche son nom, son bâtiment et sa capacité.
- [ ] Une **Special Room** est signalée « Staff Only ».

**Test MockMvc** : `GET /` répond 200 et contient les salles préchargées et le libellé « Staff Only ».

**Dépendance** : Aucune.

**Statut** : AFK.

## T2 Identités

**US** : En tant que **User**, je sélectionne une identité simulée active en session.

**Critères** :
- [ ] Deux **Student** et deux **Staff** sont proposés, sans mot de passe.
- [ ] L'identité choisie reste active pendant la session (historique traité dans T5).
- [ ] Pour un **Student**, une **Special Room** est marquée « Staff Only » et non réservable.

**Test MockMvc** : `POST /identity` sélectionne, `GET /` affiche l'identité active ; changer de **User** actualise la vue.

**Dépendance** : T1.

**Statut** : Humain — validation visuelle des restrictions.

## T3 Planning

**US** : En tant que **User**, je consulte le **Room Schedule** par date et **Room**, et sélectionne un **Time Slot**.

**Critères** :
- [ ] Date entre aujourd'hui et J+30, dimanches désactivés.
- [ ] Grille 08 h 00–20 h 00 par pas de 30 min, `Africa/Casablanca`, filtre **Room** facultatif.
- [ ] Clic sur un créneau libre : formulaire prérempli, fins valides (fin > début, même jour, ≤ 4 h, alignée 30 min, dans les **Opening Hours**).

**Test MockMvc** : `GET /schedule` avec date et **Room** rend la grille ; date ou filtre invalide refusé.

**Dépendance** : T2.

**Statut** : AFK.

## T4 Réservation

**US** : En tant que **User**, je crée une **Booking** valide.

**Critères** :
- [ ] Propriétaire issu de la session.
- [ ] Refus sans écriture : **Student** en **Special Room**, début non futur, J+31, dimanche, hors **Opening Hours**, non aligné 30 min, durée < 30 min ou > 4 h, **Booking Conflict** actif.
- [ ] Consécutifs et **Room** différentes simultanées acceptés ; concurrentes incompatibles : une seule.
- [ ] Création `ACTIVE` horodatée occupant le créneau, sans modification directe.

**Test MockMvc** : `POST /bookings` valide visible ; refus sans écriture ; concurrence en JUnit.

**Dépendance** : T3.

**Statut** : AFK.

## T5 Historique

**US** : En tant que **User**, je consulte uniquement ma **Booking History**.

**Critères** :
- [ ] Seules mes **Booking** apparaissent ; aucun historique global.
- [ ] Catégories à venir, en cours, passée, annulée.
- [ ] Chaque ligne : **Room**, date, **Time Slot**, **Booking Status**, `createdAt`, `cancelledAt` si annulée.
- [ ] Changer de **User** actualise la liste.

**Test MockMvc** : `GET /my-bookings` pour chaque **User** ne renvoie que ses **Booking** ; aucune donnée d'autrui.

**Dépendance** : T4.

**Statut** : AFK.

## T6 Annulation

**US** : En tant que **User** propriétaire, j'annule ma **Booking** après confirmation.

**Critères** :
- [ ] Propriétaire seul, début strictement futur, statut `ACTIVE`.
- [ ] Confirmation explicite avant l'annulation.
- [ ] Passage atomique à `CANCELLED` avec `cancelledAt` ; ni suppression ni réactivation.
- [ ] Créneau immédiatement libre ; **Booking** masquée du **Room Schedule**, visible dans l'historique.

**Test MockMvc** : `POST` d'annulation confirmée libère le créneau ; non-propriétaire, passée ou déjà annulée refusés sans écriture.

**Dépendance** : T5.

**Statut** : Humain — validation du parcours de confirmation.
