# Grilling · Session 1 — Réservation de salles

18 décembre 2026 · OpenCode · DeepSeek V4.1 Flash · Temps écoulé jusqu'à la Q11 (min:s) : 14:46

**Point de reprise : Q11 sur les réservations multiples et les quotas.** La question est posée. Aucune réponse ni décision sur les quotas à ce stade.

Les dix premières décisions sont consignées dans les ADR ci-dessous et les termes métier dans le [glossaire](../../GLOSSARY.md). Le texte des messages visibles provient de l'export OpenCode. Les traces techniques sont exclues.

## Demande initiale

Utilise le skill grill-with-docs de Matt Pocock.

Nous commençons la phase de clarification des besoins
de notre application Campus Room Booking.

Lis docs/brief.md et AGENTS.md.

Interroge-moi sur l'ensemble des besoins fonctionnels
et des règles métier.

Pose une seule question à la fois.
Pour chaque question, propose une réponse recommandée
et explique brièvement sa justification.
Attends systématiquement ma validation.

Ne considère aucune décision du prototype Warm-up
comme une exigence validée.

Documente progressivement les termes validés dans
GLOSSARY.md et les décisions importantes sous forme
d'ADR dans docs/adr/.

Nous devons obtenir au minimum 10 termes métier
et 3 ADR contenant les alternatives considérées.

Ne développe aucun code applicatif.
Ne crée aucune spécification ni aucun ticket.
Ne réalise aucun commit ni push.

Communique avec moi en français.

Commence par ta première question.

## Q1 — Identification

[0001-identification-utilisateurs-simules](../adr/0001-identification-utilisateurs-simules.md)

**OpenCode**

J'ai lu `docs/brief.md`, `AGENTS.md`, `docs/warmup.md` et les skills `grilling` / `domain-modeling`. Aucune décision du prototype n'est reprise comme acquise : je vais construire le modèle métier question par question et documenter les termes dans `GLOSSARY.md` et les décisions dans `docs/adr/` au fur et à mesure de tes validations.

Voici ma première question.

---

❓ **Q1 — Utilisateurs et identification** : quels acteurs l'application doit-elle distinguer, et comment sont-ils identifiés au moment de réserver, d'annuler ou de consulter le planning ?

Options possibles :
- **A.** Des utilisateurs simulés prédéfinis (nom, courriel, rôle : Étudiant, Personnel, Administrateur), choisis dans l'application sans mot de passe.
- **B.** Une saisie libre du nom et du courriel à chaque réservation, avec un rôle auto-déclaré.
- **C.** De vrais comptes avec authentification (mot de passe ou annuaire du campus).

➡️ **Réponse recommandée : A.** Le brief exige de savoir « qui a une salle » et de restreindre certaines salles à certaines personnes. La saisie libre (B) permettrait à n'importe qui de se déclarer Personnel, et l'authentification réelle (C) sort du cadre d'une application simple. Des comptes simulés prédéfinis rendent les rôles contrôlables côté serveur et les tests déterministes.

**Justification** : cela pose un vocabulaire précis (Utilisateur, Rôle) sur lequel reposent la propriété des réservations et les restrictions d'accès aux salles spéciales.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec quelques précisions.

Je souhaite utiliser des utilisateurs simulés
prédéfinis, sélectionnables depuis une liste déroulante
dans l'interface de l'application, sans authentification
réelle ni mot de passe.

Nous retenons uniquement deux rôles :

- STUDENT : étudiant de l'établissement.
- STAFF : membre du personnel de l'établissement.

Je ne souhaite pas introduire de rôle Administrateur
pour le moment, afin de respecter le périmètre initial
du projet.

Chaque utilisateur possède les attributs suivants :

- id : identifiant unique.
- name : nom complet.
- email : adresse électronique unique.
- role : rôle prédéfini.

Le rôle est associé à l'utilisateur et ne peut pas
être modifié directement dans le formulaire de réservation.

L'utilisateur sélectionné reste actif dans la session
jusqu'à ce qu'un autre utilisateur soit sélectionné
ou que la session expire.

Cette identité sera utilisée pour les opérations
de réservation, d'annulation et de consultation
du planning.

Je propose de préparer au minimum quatre utilisateurs
de démonstration : deux étudiants et deux membres
du personnel, afin de faciliter les tests des règles
métier et des droits d'accès.

Le système reste une simulation pédagogique.
Aucune authentification réelle, inscription ou gestion
de mots de passe ne sera développée.

Les permissions précises de chaque rôle seront
déterminées dans les prochaines questions.

Documente les termes User, Role, Student et Staff
dans GLOSSARY.md.

Enregistre cette décision dans un premier ADR
concernant la stratégie d'identification des
utilisateurs, en précisant les alternatives rejetées
et les conséquences de notre choix.

Passe ensuite à la question suivante.

## Q2 — Salles spéciales

[0002-restrictions-acces-salles](../adr/0002-restrictions-acces-salles.md)

**OpenCode**

J'ai créé `GLOSSARY.md` avec les termes **User**, **Role**, **Student** et **Staff**, ainsi que `docs/adr/0001-identification-utilisateurs-simules.md` avec les alternatives rejetées et les conséquences.

---

❓ **Q2 — Salles spéciales et accès** : qu'est-ce qui caractérise une salle « spéciale », et qui peut la réserver ?

Options possibles :
- **A.** Chaque salle porte un attribut explicite « spéciale » (vrai/faux) ; seuls les **Staff** peuvent réserver une salle spéciale, les **Student** peuvent en voir les disponibilités mais pas la réserver.
- **B.** Une salle est « spéciale » au-delà d'un seuil de capacité (par exemple plus de 20 places), et seuls les **Staff** peuvent la réserver.
- **C.** Chaque salle spéciale porte sa propre liste de rôles autorisés.

➡️ **Réponse recommandée : A.** Le brief dit « certaines salles sont spéciales et tout le monde ne peut pas les réserver », sans parler de capacité. Un attribut explicite « spéciale » rend la règle lisible et testable, et correspond aux deux seuls rôles retenus : **Staff** peut réserver, **Student** ne peut pas. La liste de rôles par salle (C) est une généralisation inutile tant qu'il n'existe que deux rôles ; le seuil de capacité (B) mélange deux notions (taille et droit d'accès).

**Justification** : cela introduit le terme **Special Room** (salle spéciale) et fixe la première permission concrète du rôle **Staff**, sans dépendre de la capacité des salles.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

Chaque salle possède un attribut booléen nommé
"restricted" qui indique si son accès à la
réservation est restreint.

Nous distinguons deux catégories de salles :

- Standard Room : salle accessible à la réservation
  par les Student et les Staff.

- Special Room : salle dont la réservation est
  exclusivement réservée aux Staff.

Le caractère spécial d'une salle est défini
explicitement lors de son initialisation et reste
indépendant de sa capacité, de son emplacement
ou de ses équipements.

Les règles d'accès sont les suivantes :

1. Tous les utilisateurs peuvent consulter la liste
   des salles et leurs disponibilités.

2. Les Student peuvent réserver uniquement les
   salles standards.

3. Les Staff peuvent réserver les salles standards
   et les salles spéciales.

4. Les salles spéciales doivent être clairement
   identifiées dans l'interface avec une indication
   "Staff Only".

5. Pour un Student, l'action de réservation d'une
   salle spéciale doit être désactivée ou inaccessible
   dans l'interface, avec un message explicatif.

6. La restriction doit également être vérifiée
   côté serveur, indépendamment de l'interface.

7. Toute tentative non autorisée doit être refusée
   sans enregistrer de réservation.

8. Le rôle Staff ne permet pas de contourner les
   autres règles métier, notamment les conflits
   de réservation.

Nous utiliserons des salles prédéfinies pour
la démonstration, comprenant au minimum une salle
standard et une salle spéciale.

La gestion administrative des salles reste hors
du périmètre initial.

Documente les termes Room, Standard Room et
Special Room dans GLOSSARY.md.

Enregistre cette décision dans un deuxième ADR
concernant les restrictions d'accès aux salles,
avec les alternatives rejetées, les justifications
et les conséquences.

Passe ensuite à la question suivante.

## Q3 — Conflits de réservation

[0003-definition-reservations-conflits](../adr/0003-definition-reservations-conflits.md)

**OpenCode**

J'ai ajouté **Room**, **Standard Room** et **Special Room** dans `GLOSSARY.md`, et créé `docs/adr/0002-restrictions-acces-salles.md` avec les alternatives rejetées et les conséquences.

---

❓ **Q3 — Définition et conflit de réservation** : qu'est-ce qu'une réservation, et à partir de quand deux réservations sont-elles en conflit ?

Options possibles :
- **A.** Une **Booking** associe un **User**, une **Room**, une date, une heure de début et une heure de fin. Il y a conflit dès que deux **Booking** portent sur la même **Room** et que leurs intervalles se chevauchent, même partiellement. Deux réservations qui se touchent (10 h–11 h puis 11 h–12 h) ne sont pas en conflit, et réserver deux salles différentes au même moment est permis.
- **B.** Même définition, mais une **Room** ne peut être réservée qu'une fois par jour, quelle que soit l'heure.
- **C.** Même définition que A, avec en plus l'interdiction pour un même **User** d'avoir deux **Booking** qui se chevauchent, même dans des salles différentes.

➡️ **Réponse recommandée : A.** Le problème central du brief est le double-bookage d'une salle. Le chevauchement d'intervalles pour une même **Room** est la règle minimale qui le garantit, autorise les créneaux consécutifs (usage courant) et ne bloque pas quelqu'un qui réserve deux salles distinctes en parallèle (par exemple pour un événement). La règle par jour (B) est trop grossière, et l'interdiction par utilisateur (C) ajoute une contrainte non demandée.

**Justification** : cela introduit les termes **Booking** et **Booking Conflict**, qui serviront de base aux règles d'horaires, d'annulation et d'affichage des disponibilités.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

Une Booking représente la réservation d'une salle
par un utilisateur pour un intervalle horaire déterminé.

Chaque Booking possède les informations suivantes :

- id : identifiant unique.
- user : utilisateur propriétaire de la réservation.
- room : salle réservée.
- date : date de réservation.
- startTime : heure de début.
- endTime : heure de fin.

Une réservation doit commencer et se terminer
le même jour.

L'heure de fin doit être strictement supérieure
à l'heure de début.

Concernant les conflits de réservation :

1. Deux réservations actives sont en conflit
   lorsqu'elles concernent la même salle,
   à la même date, et que leurs intervalles
   horaires se chevauchent, même partiellement.

2. Les réservations consécutives sont autorisées.
   Par exemple, une réservation de 10h à 11h
   suivie d'une réservation de 11h à 12h est valide.

3. Les réservations simultanées de salles différentes
   sont autorisées, y compris pour un même utilisateur.

4. Les réservations annulées ne doivent plus bloquer
   la disponibilité d'une salle.

5. Les règles de conflit s'appliquent à tous les
   utilisateurs, Student comme Staff, sans exception.

6. En cas de conflit, la nouvelle réservation doit
   être refusée avec un message explicite, sans
   modifier la réservation existante.

7. Si deux utilisateurs tentent simultanément de
   réserver la même salle sur des créneaux incompatibles,
   le système doit garantir qu'une seule réservation
   est acceptée.

Nous retenons des intervalles semi-ouverts
[startTime, endTime), où l'heure de début est incluse
et l'heure de fin est exclue.

La condition métier de chevauchement est :

newStart < existingEnd
AND
newEnd > existingStart

Les règles concernant les horaires d'ouverture,
les durées minimales et maximales ainsi que les
modalités d'annulation seront précisées dans
les prochaines questions.

Documente les termes Booking, Booking Conflict
et Time Slot dans GLOSSARY.md.

Enregistre cette décision dans un troisième ADR
concernant la définition des réservations et la
gestion des conflits, avec les alternatives rejetées,
les justifications, les conséquences et des exemples
de chevauchement.

La stratégie technique de gestion des accès concurrents
sera déterminée pendant la conception technique.

Passe ensuite à la question suivante.

## Q4 — Horaires et granularité

[0004-horaires-ouverture-granularite](../adr/0004-horaires-ouverture-granularite.md)

**OpenCode**

J'ai ajouté **Time Slot**, **Booking** et **Booking Conflict** dans `GLOSSARY.md`, et créé `docs/adr/0003-definition-reservations-conflits.md` avec les alternatives rejetées, les conséquences et des exemples de chevauchement.

---

❓ **Q4 — Horaires d'ouverture et granularité des créneaux** : à quelles heures une **Room** peut-elle être réservée, et avec quelle précision ?

Options possibles :
- **A.** Toutes les salles partagent les mêmes horaires : tous les jours de 08 h 00 à 20 h 00, avec des débuts et fins alignés sur des pas de 30 minutes.
- **B.** Aucune limite horaire : réservation possible à toute heure de la journée (00 h–24 h), à la minute près.
- **C.** Chaque salle possède ses propres horaires d'ouverture.

➡️ **Réponse recommandée : A.** Des horaires communs de journée (08 h–20 h) évitent les réservations nocturnes absurdes et permettent un formulaire simple avec des créneaux sélectionnables par pas de 30 minutes. Les horaires propres à chaque salle (C) ajoutent des données et des règles hors périmètre, et l'absence totale de limite (B) laisse réapparaître des créneaux peu réalistes (comme le 12:00 AM du prototype).

**Justification** : cette règle encadre les **Time Slot** valides avant de trancher les dates passées et les durées minimales/maximales.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec quelques adaptations
pour tenir compte du contexte universitaire.

Toutes les salles, standards et spéciales, partagent
les mêmes horaires d'ouverture.

1. Jours d'ouverture

- Du lundi au samedi inclus.
- Le dimanche, aucune réservation n'est autorisée.
- La gestion des jours fériés et des vacances
  universitaires est exclue du périmètre initial.

2. Horaires d'ouverture

- Heure d'ouverture : 08h00.
- Heure de fermeture : 20h00.
- Une réservation peut commencer à 08h00.
- Une réservation peut se terminer à 20h00.
- Aucun créneau ne peut dépasser ces limites.

3. Granularité des créneaux

Les heures de début et de fin doivent être
alignées sur des intervalles de 30 minutes.

Exemples d'horaires valides :
08h00, 08h30, 09h00, 09h30, etc.

Exemples d'horaires invalides :
08h15, 09h10, 10h45, etc.

4. Fuseau horaire

Toutes les dates et heures sont interprétées selon
le fuseau horaire local du campus :
Africa/Casablanca.

5. Interface utilisateur

- Utiliser un affichage horaire au format 24 heures.
- Proposer des horaires sélectionnables par pas
  de 30 minutes.
- Empêcher la sélection des créneaux invalides
  lorsque cela est possible.
- Afficher un message explicatif en cas de refus.

6. Validation métier

Toutes ces règles doivent également être vérifiées
côté serveur et s'appliquer aux Student et aux Staff,
sans exception.

Les horaires doivent être définis de manière
centralisée afin de faciliter une éventuelle
évolution des exigences.

Les durées minimales et maximales, les réservations
dans le passé et la limite d'anticipation seront
déterminées dans les prochaines questions.

Documente les termes Opening Hours et
Time Slot Granularity dans GLOSSARY.md.

Enregistre cette décision dans un quatrième ADR
concernant les horaires d'ouverture et la granularité
des créneaux, avec les alternatives rejetées,
les justifications et les conséquences.

Passe ensuite à la question suivante.

## Q5 — Réservations dans le passé

[0005-validation-temporelle-reservations](../adr/0005-validation-temporelle-reservations.md)

**OpenCode**

J'ai ajouté **Opening Hours** et **Time Slot Granularity** dans `GLOSSARY.md`, et créé `docs/adr/0004-horaires-ouverture-granularite.md` avec les alternatives rejetées et les conséquences.

---

❓ **Q5 — Réservations dans le passé** : à quelles conditions une **Booking** peut-elle être créée par rapport à la date et à l'heure actuelles ?

Options possibles :
- **A.** La **Booking** est refusée si son **Time Slot** a déjà commencé ou est passé, en comparant la date et l'heure complètes dans `Africa/Casablanca` (par exemple, à 15 h, un créneau 09 h–10 h le même jour est refusé, comme un créneau 14 h 30–15 h 30).
- **B.** Seule la date est comparée : une **Booking** pour aujourd'hui est acceptée à toute heure, même si le créneau est déjà terminé (comportement du prototype).
- **C.** La **Booking** est acceptée dès que l'heure de fin est encore future, même si le créneau a déjà commencé.

➡️ **Réponse recommandée : A.** C'est la règle la plus simple à comprendre et elle corrige la faille du prototype, qui n'examinait que le jour et laissait réserver un créneau matinal à 15 h. Comparer date et heure complètes empêche de réserver un créneau déjà entamé, ce qui est cohérent avec l'objectif d'un planning fiable. L'option C autoriserait une réservation à cheval sur le présent, et B laisse passer des créneaux totalement passés.

**Justification** : cette règle s'appuie sur les **Opening Hours** et le fuseau `Africa/Casablanca` déjà validés, et sera vérifiée côté serveur comme les autres.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

Une Booking ne peut être créée que si la date
et l'heure de début du Time Slot sont strictement
postérieures à la date et à l'heure actuelles.

1. Règles de réservation

- Toute réservation concernant une date passée
  est refusée.
- Toute réservation concernant un créneau déjà
  terminé aujourd'hui est refusée.
- Toute réservation concernant un créneau ayant
  déjà commencé est refusée.
- Une réservation dont l'heure de début correspond
  exactement à l'heure actuelle est refusée.
- Les réservations pour des créneaux futurs sont
  autorisées sous réserve des autres règles métier.

2. Référence temporelle

La comparaison doit utiliser la date et l'heure
complètes du serveur dans le fuseau horaire
Africa/Casablanca.

L'heure fournie par le navigateur de l'utilisateur
ne doit pas servir de référence pour cette validation.

3. Interface utilisateur

- Les dates passées doivent être désactivées dans
  le calendrier lorsque cela est possible.
- Les créneaux déjà commencés ou terminés doivent
  être indisponibles à la réservation.
- Un message explicite doit être affiché lorsqu'un
  utilisateur tente de réserver un créneau passé.

4. Validation côté serveur

La validité temporelle doit être vérifiée au moment
de la soumission de la réservation, même si le
formulaire a été ouvert auparavant.

Par exemple, si un utilisateur ouvre le formulaire
à 14h55 pour réserver à 15h00 mais valide sa demande
à 15h02, la réservation doit être refusée.

5. Égalité des règles

Cette règle s'applique aux Student et aux Staff,
sans exception.

Aucun délai minimum supplémentaire avant le début
d'une réservation n'est imposé pour le moment.

Les règles concernant la durée minimale, la durée
maximale et la limite d'anticipation seront précisées
dans les prochaines questions.

Lors de l'implémentation future, la gestion du temps
devra permettre des tests automatisés déterministes,
notamment grâce à une horloge contrôlable (Java Clock).

Complète la documentation métier existante avec
cette règle.

Enregistre cette décision dans un cinquième ADR
concernant la validation temporelle des réservations,
en mentionnant notamment la faiblesse observée
pendant le Warm-up, les alternatives rejetées
et les conséquences.

Passe ensuite à la question suivante.

## Q6 — Durées

[0006-limites-duree-reservations](../adr/0006-limites-duree-reservations.md)

**OpenCode**

J'ai créé `docs/adr/0005-validation-temporelle-reservations.md` avec la règle, la faiblesse observée pendant le Warm-up, les alternatives rejetées et les conséquences (dont l'horloge contrôlable pour les tests). Le glossaire reste centré sur les définitions de termes ; aucune règle de validation n'y est mélangée.

---

❓ **Q6 — Durées minimale et maximale d'une réservation** : quelle durée minimale et quelle durée maximale faut-il imposer à une **Booking** ?

Options possibles :
- **A.** Durée minimale de 30 minutes (un pas de granularité) et durée maximale de 4 heures.
- **B.** Durée minimale d'une heure et durée maximale de 2 heures.
- **C.** Aucune durée minimale ni maximale, seule la limite des **Opening Hours** (08 h–20 h) s'applique.
- **D.** Durée minimale de 30 minutes et durée maximale correspondant à toute l'amplitude d'ouverture (12 heures).

➡️ **Réponse recommandée : A.** Une durée minimale de 30 minutes correspond exactement à la **Time Slot Granularity** et interdit les réservations dégénérées. Une durée maximale de 4 heures laisse place aux cours de 1 à 2 heures et à des événements plus longs, tout en empêchant qu'une seule personne bloque une salle sur toute la journée. Les options B et D sont trop rigides ou trop permissives, et l'absence de limite (C) favorise l'accaparement des salles.

**Justification** : ces bornes sont simples à vérifier côté serveur et côté interface, et elles complètent cohéremment les règles horaires déjà validées.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

1. Durée minimale et maximale

Chaque Booking doit respecter les limites suivantes :

- Durée minimale : 30 minutes.
- Durée maximale : 4 heures (240 minutes).
- Les deux limites sont inclusives.

La durée correspond à la différence entre endTime
et startTime du Time Slot.

2. Granularité

Conformément à la décision prise en Q4 concernant
la Time Slot Granularity, la durée doit être
un multiple de 30 minutes.

Les durées autorisées sont donc :

- 30 minutes
- 1 heure
- 1 heure 30 minutes
- 2 heures
- 2 heures 30 minutes
- 3 heures
- 3 heures 30 minutes
- 4 heures

3. Application des règles

Ces limites s'appliquent de manière identique :

- Aux Student et aux Staff.
- Aux Standard Room et aux Special Room.

Aucune exception liée au rôle ou au type de salle
n'est prévue dans le périmètre initial.

4. Respect des autres règles métier

Une durée valide ne dispense pas du respect
des autres contraintes déjà définies :

- Opening Hours.
- Time Slot Granularity.
- Absence de Booking Conflict.
- Date et heure de début strictement futures.
- Autorisation de réservation de la salle.

5. Interface utilisateur

L'interface doit proposer uniquement des heures
de fin compatibles avec l'heure de début sélectionnée,
la durée maximale et les horaires de fermeture.

Un message explicite doit informer l'utilisateur
lorsque la durée demandée est invalide.

6. Validation côté serveur

Le serveur doit systématiquement vérifier la durée
avant d'enregistrer une réservation.

Toute demande ne respectant pas ces limites doit
être refusée sans modification des données existantes.

7. Périmètre de la décision

La limite de 4 heures s'applique à chaque réservation
individuelle.

La question des réservations multiples, des quotas
journaliers et du cumul de réservations consécutives
par un même utilisateur devra être traitée séparément.

Enregistre cette décision dans un sixième ADR
concernant les limites de durée des réservations,
avec les alternatives rejetées, les justifications,
les conséquences et les cas limites.

Conserve le glossaire centré sur les définitions
métier, sans y dupliquer les règles de validation.

Passe ensuite à la question suivante.

## Q7 — Anticipation

[0007-limite-anticipation-reservations](../adr/0007-limite-anticipation-reservations.md)

**OpenCode**

J'ai créé `docs/adr/0006-limites-duree-reservations.md` avec les alternatives rejetées, les justifications, les conséquences et les cas limites (30 min et 4 h incluses, 4 h 30 refusée, 17 h–21 h refusée malgré une durée de 4 h, etc.). Le glossaire est resté inchangé, centré sur les définitions.

---

❓ **Q7 — Limite d'anticipation** : jusqu'à combien de temps à l'avance une **Booking** peut-elle être créée ?

Options possibles :
- **A.** Au plus 30 jours calendaires à l'avance : la date de la **Booking** ne peut pas dépasser la date actuelle (dans `Africa/Casablanca`) plus 30 jours.
- **B.** Au plus 14 jours calendaires à l'avance.
- **C.** Au plus 7 jours calendaires à l'avance.
- **D.** Aucune limite d'anticipation, seule la règle du début strictement futur s'applique.

➡️ **Réponse recommandée : A.** Un horizon de 30 jours laisse aux étudiants et au personnel le temps de planifier leurs cours et événements sur le mois, tout en évitant qu'une salle soit réservée des mois à l'avance et bloquée pour les autres. C'est une règle simple à afficher, à vérifier côté serveur et à tester de façon déterministe avec l'horloge contrôlable. Les horizons de 14 ou 7 jours (B, C) sont plus restrictifs pour les besoins semestriels, et l'absence de limite (D) favorise l'accaparement à long terme.

**Justification** : cette borne complète la validation temporelle déjà définie (passé interdit, futur borné) et reste cohérente avec les autres limites validées.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

1. Limite d'anticipation

Une Booking peut être créée au maximum 30 jours
calendaires à l'avance, limite incluse.

La date maximale autorisée correspond à la date
actuelle du campus augmentée de 30 jours.

Cette limite est calculée en jours calendaires
et non en jours ouvrables.

2. Référence temporelle

La date actuelle doit être déterminée côté serveur
dans le fuseau horaire Africa/Casablanca,
conformément à la décision prise en Q5.

La comparaison porte sur les dates calendaires,
indépendamment de l'heure actuelle pour le calcul
de la limite maximale.

3. Règles d'application

- Une réservation pour aujourd'hui est autorisée
  si son heure de début est strictement future.
- Une réservation à J+30 est autorisée.
- Une réservation à J+31 ou au-delà est refusée.
- Les dimanches restent interdits conformément
  aux Opening Hours.
- Si J+30 tombe un dimanche, la limite ne sera
  pas automatiquement prolongée au lundi suivant.

4. Égalité des règles

Cette limite s'applique aux Student et aux Staff,
ainsi qu'aux Standard Room et aux Special Room,
sans exception.

5. Interface utilisateur

Le calendrier doit permettre de sélectionner
uniquement les dates comprises entre aujourd'hui
et J+30 inclus, en tenant compte des jours de fermeture.

L'utilisateur doit être informé de la limite
d'anticipation de 30 jours.

Un message explicite doit être affiché en cas
de dépassement de cette limite.

6. Validation côté serveur

La limite d'anticipation doit être vérifiée au
moment de la soumission de chaque réservation.

Toute demande hors de la période autorisée doit
être refusée sans enregistrer de réservation.

7. Évolutivité et tests

La valeur de 30 jours doit être centralisée afin
de faciliter une future modification des exigences.

Les tests automatisés devront notamment couvrir
les cas limites J+30, J+31, les changements de mois
et les changements d'année, avec une horloge
contrôlable.

Enregistre cette décision dans un septième ADR
concernant la limite d'anticipation des réservations,
avec les alternatives rejetées, les justifications,
les conséquences et les cas limites.

Conserve le glossaire centré sur les définitions métier.

Passe ensuite à la question suivante.

## Q8 — Annulation

[0008-autorisations-conditions-annulation](../adr/0008-autorisations-conditions-annulation.md)

**OpenCode**

J'ai créé `docs/adr/0007-limite-anticipation-reservations.md` avec la règle (J+30 inclus, jours calendaires, `Africa/Casablanca`), les alternatives rejetées et les cas limites (dont un J+30 tombant un dimanche, non reporté au lundi). Le glossaire reste centré sur les définitions.

---

❓ **Q8 — Annulation : qui peut annuler et jusqu'à quand** : qui est autorisé à annuler une **Booking**, et à quel moment l'annulation cesse-t-elle d'être possible ?

Options possibles :
- **A.** Seul le **User** propriétaire de la **Booking** peut l'annuler, et uniquement tant que le **Time Slot** n'a pas commencé (heure de début strictement future dans `Africa/Casablanca`). Un **Staff** ne peut pas annuler la **Booking** d'un autre **User**.
- **B.** Seul le **User** propriétaire peut annuler, mais jusqu'à la fin du **Time Slot**, même après le début.
- **C.** Le propriétaire peut annuler, et tout **Staff** peut annuler n'importe quelle **Booking**.
- **D.** N'importe quel **User** peut annuler n'importe quelle **Booking** (comportement du prototype).

➡️ **Réponse recommandée : A.** Le brief dit que chacun peut annuler « si ses plans changent », et la propriété de la **Booking** appartient à son **User** ; sans rôle administrateur, un **Staff** qui annulerait la réservation d'un autre créerait une confusion et nuirait à la traçabilité de « qui a la salle ». Refuser l'annulation une fois le créneau commencé évite de libérer rétroactivement une salle déjà occupée et reste cohérent avec la règle du début strictement futur. Les options B et D ouvrent la porte à des abus, et C introduit un privilège non demandé.

**Justification** : cette règle s'appuie sur les termes **Booking**, **User** et **Staff** déjà validés et sur la validation temporelle de l'ADR-0005. La question de la conservation de la réservation annulée (statut, historique) sera traitée ensuite.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

1. Autorisation d'annulation

Seul le User propriétaire d'une Booking est
autorisé à l'annuler.

Le propriétaire correspond à l'utilisateur ayant
initialement effectué la réservation.

La vérification doit reposer sur l'identifiant
unique de l'utilisateur actif dans la session.

Un Student ne peut pas annuler la réservation
d'un autre utilisateur.

Un Staff ne dispose d'aucun privilège supplémentaire
concernant l'annulation des réservations des autres
utilisateurs.

2. Conditions temporelles

Une Booking peut être annulée uniquement si son
heure de début est strictement future.

L'annulation est donc interdite :
- Lorsque le créneau a déjà commencé.
- Lorsque l'heure de début est exactement atteinte.
- Lorsque le créneau est terminé.
- Lorsque la réservation est déjà annulée.

Aucun délai minimum supplémentaire avant le début
de la réservation n'est imposé.

La comparaison temporelle doit utiliser la date
et l'heure du serveur dans Africa/Casablanca,
conformément à l'ADR-0005.

3. Conséquences de l'annulation

Une annulation réussie doit immédiatement libérer
le créneau concerné.

La réservation annulée ne doit plus provoquer
de Booking Conflict.

Un autre utilisateur autorisé doit pouvoir réserver
ce créneau si toutes les autres règles métier
sont respectées.

4. Interface utilisateur

Le bouton d'annulation doit être proposé uniquement
au propriétaire d'une réservation encore annulable.

Une confirmation doit être demandée avant
l'annulation afin d'éviter les erreurs de manipulation.

Un message de confirmation doit être affiché
après une annulation réussie.

5. Validation côté serveur

Les droits de propriété et les conditions temporelles
doivent être systématiquement vérifiés côté serveur,
même en cas de requête directe.

Toute tentative d'annulation non autorisée doit
être refusée avec un message explicite, sans
modification des données existantes.

6. Traçabilité

La stratégie de conservation des réservations
annulées, leur statut et leur historique sera
déterminée dans la prochaine question.

Documente le terme Cancellation dans GLOSSARY.md.

Enregistre cette décision dans un huitième ADR
concernant les autorisations et les conditions
temporelles d'annulation.

Mentionne les alternatives rejetées, les conséquences,
les cas limites et la faiblesse identifiée pendant
l'expérience Warm-up.

Passe ensuite à la question suivante.

## Q9 — Conservation

[0009-cycle-vie-conservation-reservations-annulees](../adr/0009-cycle-vie-conservation-reservations-annulees.md)

**OpenCode**

J'ai ajouté **Cancellation** dans `GLOSSARY.md` et créé `docs/adr/0008-autorisations-conditions-annulation.md` avec la faiblesse du Warm-up (annulation sans vérification du propriétaire), les alternatives rejetées, les conséquences et les cas limites.

---

❓ **Q9 — Conservation des réservations annulées** : que devient une **Booking** après une **Cancellation** ?

Options possibles :
- **A.** La **Booking** est conservée avec un statut `ACTIVE` ou `CANCELLED` (et la date/heure de l'annulation), sans suppression physique ; seules les **Booking** actives apparaissent dans le planning des disponibilités, mais les annulées restent dans l'historique.
- **B.** La **Booking** est supprimée définitivement de la base (comportement du prototype).
- **C.** La **Booking** est retirée de la table des réservations et copiée dans un journal d'archive séparé.

➡️ **Réponse recommandée : A.** Conserver la **Booking** avec un statut explicite permet de savoir qui avait réservé, quand et pourquoi la salle s'est libérée, ce qui sert la traçabilité recherchée par le brief (« savoir qui a une salle »). Cela s'accorde avec l'ADR-0003, qui parle déjà de **Booking** actives et annulées. La suppression (B) efface toute trace et la table d'archive séparée (C) ajoute une complexité inutile pour un si petit domaine.

**Justification** : cette décision fixe la représentation persistante de la **Cancellation** avant de préciser qui peut consulter l'historique et le planning.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

1. Gestion du statut des réservations

Chaque Booking possède un statut représenté par
un BookingStatus avec deux valeurs possibles :

- ACTIVE : réservation enregistrée et non annulée.
- CANCELLED : réservation annulée par son propriétaire.

Toute nouvelle réservation est créée avec
le statut ACTIVE.

2. Conservation des données

Lorsqu'une réservation est annulée, elle ne doit
pas être supprimée physiquement de la base de données.

Son statut passe de ACTIVE à CANCELLED.

Les informations initiales de la réservation
doivent être conservées :

- Identifiant de la réservation.
- Utilisateur propriétaire.
- Salle réservée.
- Date de réservation.
- Heure de début.
- Heure de fin.

Nous ajoutons également deux informations
de traçabilité :

- createdAt : date et heure de création.
- cancelledAt : date et heure d'annulation,
  renseignée uniquement lorsque la réservation
  est annulée.

Aucun motif d'annulation n'est exigé dans
le périmètre initial.

3. Gestion des disponibilités

Seules les Booking ayant le statut ACTIVE
doivent être prises en compte dans la détection
des Booking Conflict et le calcul des disponibilités.

Une Booking CANCELLED doit immédiatement libérer
le créneau correspondant.

Une nouvelle réservation sur ce créneau doit créer
une nouvelle Booking avec son propre identifiant.

4. Cycle de vie d'une réservation

La transition ACTIVE vers CANCELLED est autorisée
uniquement lorsque les conditions définies dans
l'ADR-0008 sont respectées.

Une réservation CANCELLED ne peut pas être
réactivée ni annulée une seconde fois.

Une réservation terminée naturellement conserve
son statut ACTIVE, qui signifie ici non annulée.

Son caractère passé, en cours ou futur est déduit
dynamiquement de ses dates et heures.

Nous n'introduisons pas de statut COMPLETED
supplémentaire pour le moment.

5. Historique

Les réservations annulées doivent rester disponibles
dans l'historique avec une indication visuelle
claire de leur statut.

Elles ne doivent pas apparaître comme des créneaux
occupés dans le planning des disponibilités.

Les règles de visibilité et d'accès à l'historique
seront déterminées dans la prochaine question.

6. Validation et cohérence

La modification du statut et l'enregistrement
de cancelledAt doivent être réalisés dans une
même transaction.

Une tentative d'annulation refusée ne doit
modifier aucune donnée.

Documente le terme Booking Status dans GLOSSARY.md
et complète la définition de Cancellation si nécessaire.

Enregistre cette décision dans un neuvième ADR
concernant le cycle de vie et la conservation
des réservations annulées.

Mentionne les alternatives rejetées, les conséquences,
les cas limites et la différence avec la suppression
physique utilisée pendant le Warm-up.

Passe ensuite à la question suivante.

## Q10 — Visibilité

[0010-visibilite-planning-confidentialite-historique](../adr/0010-visibilite-planning-confidentialite-historique.md)

**OpenCode**

J'ai ajouté **Booking Status** dans `GLOSSARY.md`, complété **Booking** et **Cancellation**, et créé `docs/adr/0009-cycle-vie-conservation-reservations-annulees.md` avec la différence par rapport à la suppression physique du Warm-up, les alternatives rejetées, les conséquences et les cas limites.

---

❓ **Q10 — Visibilité du planning et de l'historique** : qui peut consulter le planning des salles, le nom des utilisateurs qui ont réservé, et l'historique des réservations annulées ?

Options possibles :
- **A.** Tout **User** actif (**Student** comme **Staff**) voit le planning de toutes les **Room** avec les **Booking** `ACTIVE` et le nom de leur propriétaire. Chaque **User** dispose de son propre historique de réservations (actives et annulées) avec le statut visible ; il n'y a pas d'historique global des annulations d'autrui.
- **B.** Tout **User** actif voit le planning avec les noms des propriétaires, et un historique global de toutes les **Booking** (actives et annulées) est consultable par tous.
- **C.** Seuls les **Staff** voient le nom des propriétaires et l'historique ; les **Student** ne voient que la disponibilité des salles.

➡️ **Réponse recommandée : A.** Le brief veut que « tout le monde sache qui a une salle » : le planning doit donc montrer le propriétaire à tous les **User**, sans distinction de rôle. En revanche, exposer à tous l'historique complet des annulations n'apporte rien au besoin et alourdit l'interface ; chacun consulte ses propres réservations, ce qui suffit pour suivre ses annulations. L'option C prive les **Student** de l'information recherchée par le brief, et B expose inutilement les annulations de chacun.

**Justification** : cette règle s'appuie sur **Booking**, **Booking Status** et **User** déjà définis, et précise ce que le planning et l'historique affichent concrètement.

Valides-tu la réponse A, ou souhaites-tu une autre option ?

**Réponse de l'équipe**

Je valide l'option A avec les précisions suivantes.

1. Visibilité du planning collectif

Tous les utilisateurs actifs, Student comme Staff,
peuvent consulter le planning de toutes les salles,
y compris les Special Room.

Le planning doit afficher pour chaque réservation
ayant le statut ACTIVE :

- Le nom de la salle.
- La date de réservation.
- L'heure de début.
- L'heure de fin.
- Le nom du propriétaire de la réservation.

Les réservations CANCELLED ne doivent pas apparaître
dans le planning collectif.

Les créneaux disponibles et occupés doivent être
facilement distinguables.

2. Confidentialité des informations personnelles

Le nom du propriétaire est visible afin de répondre
au besoin du client de savoir qui a réservé une salle.

En revanche, les informations suivantes ne doivent
pas être affichées dans le planning collectif :

- Adresse électronique.
- Identifiant technique de l'utilisateur.
- Historique personnel.
- Informations relatives aux annulations.

Le rôle du propriétaire n'a pas besoin d'être
affiché dans le planning collectif.

3. Espace personnel — My Bookings

Chaque utilisateur dispose d'un espace personnel
lui permettant de consulter ses propres réservations.

Cet espace doit permettre de distinguer :

- Les réservations à venir.
- Les réservations en cours.
- Les réservations passées.
- Les réservations annulées.

Les réservations CANCELLED doivent rester visibles
dans cet espace conformément à l'ADR-0009.

Chaque réservation personnelle doit afficher :

- Le nom de la salle.
- La date.
- L'heure de début et de fin.
- Le Booking Status.
- La date de création.
- La date d'annulation, lorsqu'elle existe.

4. Droits d'accès

Un utilisateur ne peut consulter que son propre
historique personnel.

Un Staff ne dispose d'aucun privilège supplémentaire
concernant l'historique des autres utilisateurs.

Aucun historique global des annulations n'est
prévu dans le périmètre initial.

L'accès aux réservations personnelles doit être
déterminé côté serveur à partir de l'utilisateur
actif dans la session.

Lors d'un changement d'utilisateur simulé,
l'espace personnel doit être actualisé pour
correspondre au nouvel utilisateur actif.

Nous reconnaissons que cette séparation reste
une simulation pédagogique sans authentification réelle.

5. Annulation depuis l'espace personnel

Le bouton d'annulation doit être disponible
uniquement pour les réservations personnelles
respectant les conditions définies dans l'ADR-0008.

6. Organisation de l'interface

Nous distinguons deux fonctionnalités principales :

- Room Schedule : consultation du planning collectif
  et des disponibilités des salles.

- My Bookings : consultation et gestion des
  réservations personnelles.

Les détails de présentation, de navigation
et de filtrage seront précisés dans les prochaines
questions.

Documente les termes Room Schedule et
Booking History dans GLOSSARY.md.

Enregistre cette décision dans un dixième ADR
concernant la visibilité du planning, la confidentialité
des données et l'accès à l'historique personnel.

Mentionne les alternatives rejetées, les justifications,
les conséquences et les règles de visibilité.

Passe ensuite à la question suivante.

## Q11 — Cumul et quotas

**OpenCode**

J'ai ajouté **Room Schedule** et **Booking History** dans `GLOSSARY.md`, et créé `docs/adr/0010-visibilite-planning-confidentialite-historique.md` avec les règles de visibilité, la confidentialité, les alternatives rejetées et les conséquences.

---

❓ **Q11 — Réservations multiples et quotas par utilisateur** : un même **User** peut-il cumuler plusieurs **Booking** sur une même journée, y compris des créneaux consécutifs, et faut-il un quota ?

Options possibles :
- **A.** Aucun quota journalier ni restriction sur le cumul : un même **User** peut créer plusieurs **Booking** le même jour, y compris des créneaux consécutifs dans la même **Room** ou dans des **Room** différentes. Seules continuent de s'appliquer la limite de 4 heures par **Booking**, l'interdiction des **Booking Conflict** sur une même **Room** et les autres règles déjà validées.
- **B.** Quota journalier maximal de 8 heures cumulées par **User**, tous créneaux `ACTIVE` confondus, les créneaux consécutifs restant autorisés dans cette limite.
- **C.** Interdiction pour un même **User** d'enchaîner deux **Booking** consécutives dans la même **Room** (un délai entre les deux serait exigé).

➡️ **Réponse recommandée : A.** Le brief ne demande aucun quota ; il veut simplement consulter les disponibilités, réserver et annuler. La limite de 4 heures par **Booking**, déjà validée, et les règles de **Booking Conflict** suffisent à éviter les abus les plus évidents. Ajouter un quota journalier (B) ou interdire l'enchaînement (C) introduirait des règles et des messages d'erreur supplémentaires sans besoin exprimé, et pourrait gêner des usages légitimes (journée d'examen, événement). Si un abus apparaît plus tard, un quota pourra être décidé séparément.

**Justification** : cela clôt le point laissé ouvert par l'ADR-0006 en restant dans le périmètre initial de l'application.

Valides-tu la réponse A, ou souhaites-tu une autre option ?
