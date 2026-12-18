# Catalogue des salles, langue de l'interface et organisation du planning

## Statut

Hypothèses de conception proposées (Codex) à relire par l'équipe. Elles complètent les règles métier validées dans les ADR-0001 à ADR-0010.

## Catalogue des salles et capacité (Q12)

Chaque **Room** porte et affiche son nom, son bâtiment, sa capacité et son type (**Standard Room** ou **Special Room**, via l'attribut `restricted`). La capacité est purement indicative : elle n'est jamais contrôlée lors d'une réservation, aucun nombre de participants n'est demandé et elle ne restreint l'accès ni ne crée de conflit. Les équipements sont hors périmètre. Des salles prédéfinies fictives comprennent au minimum une **Standard Room** et une **Special Room** (décision Q2).

### Alternatives rejetées

- **Catalogue minimal (nom et type uniquement)** : trop pauvre pour une interface facile à utiliser.
- **Catalogue enrichi avec équipements et contrôle de la capacité** : ajoute une règle et une saisie absentes du brief.

## Langue et format horaire (Q13)

L'interface et les messages sont rédigés en anglais, cohérent avec le brief et les libellés déjà validés (**Room Schedule**, **My Bookings**, « Staff Only »). Les heures sont affichées au format 24 heures, conformément à l'ADR-0004.

### Alternatives rejetées

- **Interface en français** : libellés mixtes avec les termes anglais déjà retenus.
- **Interface bilingue français/anglais** : complexité hors périmètre.

## Navigation, filtrage et création d'une réservation (Q14)

Le **Room Schedule** est organisé par journée : l'utilisateur sélectionne une date entre aujourd'hui et J+30 inclus, les dimanches étant désactivés. Le planning présente une grille des **Room** (lignes) par créneaux de 08 h 00 à 20 h 00 alignés sur 30 minutes (colonnes), avec une distinction visuelle claire entre créneaux libres et occupés, et un filtre facultatif par salle. Un clic sur un créneau libre ouvre le formulaire prérempli avec la **Room**, la date et l'heure de début, l'utilisateur choisissant l'heure de fin dans les limites déjà validées (durée de 30 min à 4 h, fermeture à 20 h 00). **My Bookings** reste une fonctionnalité séparée.

L'utilisateur actif est choisi dans la session avant la réservation ; il n'est jamais transmis dans la requête de création d'une **Booking**, celle-ci s'appuyant uniquement sur l'utilisateur actif de la session (conforme à l'ADR-0001 et à l'ADR-0010).

Une **Booking** existante ne peut pas être modifiée directement : toute modification passe par une **Cancellation** (ADR-0008) suivie d'une nouvelle réservation, ce qui préserve l'historique et l'identité de chaque **Booking**.

### Alternatives rejetées

- **Vue hebdomadaire du planning** : plus dense et moins simple pour un petit périmètre.
- **Liste des réservations du jour avec formulaire séparé** : oblige à déduire les disponibilités, comme dans le prototype.
- **Utilisateur propriétaire fourni dans la requête de création** : permettrait d'usurper un autre utilisateur ; la session seule fait foi.
- **Modification directe d'une Booking existante** : contournerait le cycle de vie et la traçabilité définis par l'ADR-0009.

## Persistance et données

La persistance repose sur une base H2 en mémoire, alimentée par des données fictives de démonstration (au moins deux **Student**, deux **Staff**, une **Standard Room** et une **Special Room**). Aucune base persistante ni gestion administrative des salles n'est prévue dans le périmètre initial.

### Alternatives rejetées

- **Base de données persistante** : hors périmètre de la simulation pédagogique.

## Conséquences

- Le jeu de données fictif est recréé à chaque démarrage ; aucune donnée n'est conservée entre deux exécutions.
- Le formulaire de réservation ne comporte aucun champ permettant de choisir ou de modifier le propriétaire ou le rôle : ils proviennent de l'utilisateur actif en session.
- Toute correction d'une réservation se fait en deux étapes (annulation puis nouvelle réservation), avec un nouvel identifiant.
- Le planning journalier affiche directement les disponibilités sans calcul à la charge de l'utilisateur.
- Les noms et courriels exacts des utilisateurs fictifs, le nombre et les noms des salles prédéfinies ainsi que la formulation des messages d'erreur restent à fixer dans la spécification, dans le respect des décisions existantes.
