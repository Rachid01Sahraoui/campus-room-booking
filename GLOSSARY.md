# Campus Room Booking

Application de réservation de salles sur un campus : les étudiants et le personnel consultent les disponibilités, réservent une salle, annulent une réservation et savent qui occupe une salle. Le système est une simulation pédagogique sans authentification réelle.

## Language

**User** :
Personne simulée par l'application, identifiée par un identifiant unique, un nom complet, une adresse électronique unique et un **Role**. L'identité active est choisie dans une liste prédéfinie et reste en vigueur jusqu'à ce qu'un autre **User** soit sélectionné ou que la session expire.
_Avoid_: Account, compte, utilisateur réel

**Role** :
Rôle prédéfini attribué à un **User**, qui détermine ses permissions. Il est fixé par l'application, ne peut pas être modifié dans le formulaire de réservation, et prend uniquement les valeurs **Student** ou **Staff**.
_Avoid_: Statut, type d'utilisateur, profil

**Student** :
**User** représentant un étudiant de l'établissement, porteur du **Role** `STUDENT`.
_Avoid_: Élève, participant, Administrateur

**Staff** :
**User** représentant un membre du personnel de l'établissement, porteur du **Role** `STAFF`.
_Avoid_: Administrateur, enseignant, professeur

**Room** :
Salle du campus, caractérisée par son nom et par l'attribut booléen `restricted` qui indique si sa réservation est restreinte. Une **Room** est soit une **Standard Room**, soit une **Special Room** ; son caractère restreint est fixé à son initialisation et indépendant de sa capacité, de son emplacement et de ses équipements.
_Avoid_: Local, espace

**Standard Room** :
**Room** dont l'attribut `restricted` est faux, réservable par les **Student** comme par les **Staff**.
_Avoid_: Salle normale, salle publique

**Special Room** :
**Room** dont l'attribut `restricted` est vrai, réservable exclusivement par les **Staff** et signalée « Staff Only » dans l'interface.
_Avoid_: Salle VIP, salle privée, salle réservée

**Time Slot** :
Intervalle horaire semi-ouvert `[startTime, endTime)` d'une même journée, où `startTime` est inclus, `endTime` est exclu et `endTime` est strictement supérieure à `startTime`.
_Avoid_: Créneau, plage horaire, time range

**Opening Hours** :
Plage d'ouverture commune à toutes les **Room** : du lundi au samedi inclus, de 08 h 00 à 20 h 00, sans réservation le dimanche. Les dates et heures sont interprétées dans le fuseau horaire local du campus, `Africa/Casablanca` ; les jours fériés et les vacances universitaires ne sont pas gérés.
_Avoid_: Horaires de la salle, business hours

**Time Slot Granularity** :
Pas de 30 minutes auquel sont alignées l'heure de début et l'heure de fin d'un **Time Slot** (08 h 00, 08 h 30, 09 h 00, etc.).
_Avoid_: Intervalle, précision horaire

**Booking** :
Réservation d'une **Room** par un **User** pour une date et un **Time Slot** donnés, identifiée de façon unique et portant un **Booking Status**. Une **Booking** commence et se termine le même jour et conserve ses informations initiales ainsi que la trace de sa création et, le cas échéant, de son annulation.
_Avoid_: Reservation, booking record

**Booking Conflict** :
Situation où deux **Booking** actives portent sur la même **Room**, à la même date, et dont les **Time Slot** se chevauchent, même partiellement. Deux **Booking** consécutives ou portant sur des **Room** différentes ne sont pas en conflit.
_Avoid_: Double booking, chevauchement

**Booking Status** :
Statut d'une **Booking** : `ACTIVE` lorsqu'elle est enregistrée et non annulée, `CANCELLED` lorsqu'elle a été annulée par son propriétaire. Seules les **Booking** `ACTIVE` occupent un créneau ; leur caractère passé, en cours ou futur est déduit dynamiquement de leurs dates et heures, sans statut supplémentaire.
_Avoid_: Statut de réservation, état, COMPLETED

**Cancellation** :
Action par laquelle le **User** propriétaire d'une **Booking** encore annulable y met fin. Elle n'est possible que si l'heure de début du **Time Slot** est strictement future et que la **Booking** n'est pas déjà annulée ; elle fait passer son **Booking Status** de `ACTIVE` à `CANCELLED` sans supprimer la **Booking** et libère immédiatement le créneau.
_Avoid_: Suppression, suppression définitive, résiliation

**Room Schedule** :
Vue de planning collectif où tout **User** actif consulte, pour chaque **Room** y compris les **Special Room**, les **Booking** `ACTIVE` avec le nom de la **Room**, la date, le **Time Slot** et le nom du propriétaire, ainsi que les créneaux disponibles et occupés. Les **Booking** `CANCELLED`, les adresses électroniques, les identifiants techniques, les rôles et l'historique personnel n'y figurent pas.
_Avoid_: Planning, calendrier global

**Booking History** :
Espace personnel (« My Bookings ») où un **User** consulte uniquement ses propres **Booking**, réparties entre à venir, en cours, passées et annulées, avec **Room**, date, **Time Slot**, **Booking Status**, date de création et date d'annulation lorsqu'elle existe. Seul le **User** propriétaire y a accès ; aucun historique global des annulations n'existe.
_Avoid_: Historique global, journal des annulations
