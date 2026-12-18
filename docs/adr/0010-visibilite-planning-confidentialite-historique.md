# Visibilité du planning, confidentialité et accès à l'historique personnel

Le brief veut que chacun puisse voir ce qui est libre et « qui a une salle », sans transformer l'application en annuaire. Nous avons décidé que tout **User** actif, **Student** comme **Staff**, consulte le **Room Schedule** de toutes les **Room**, y compris les **Special Room**. Pour chaque **Booking** `ACTIVE`, le planning affiche le nom de la **Room**, la date, l'heure de début, l'heure de fin et le nom du propriétaire ; les créneaux disponibles et occupés y sont facilement distinguables. Les **Booking** `CANCELLED` n'y apparaissent pas, pas plus que l'adresse électronique, l'identifiant technique, le rôle du propriétaire ou toute information d'annulation. Chaque **User** dispose d'un espace **Booking History** (« My Bookings ») qui ne montre que ses propres **Booking**, réparties entre à venir, en cours, passées et annulées, avec nom de la **Room**, date, début et fin, **Booking Status**, date de création et date d'annulation lorsqu'elle existe. Un **User** ne peut consulter que son propre historique ; un **Staff** n'a aucun privilège supplémentaire et aucun historique global des annulations n'existe. L'accès est déterminé côté serveur à partir du **User** actif dans la session, et changer d'utilisateur simulé actualise l'espace personnel. Le bouton d'annulation n'apparaît que pour les **Booking** personnelles encore annulables au sens de l'ADR-0008. L'interface distingue deux fonctionnalités principales : **Room Schedule** (planning collectif et disponibilités) et **My Bookings** (réservations personnelles) ; navigation, filtrage et présentation seront précisés ensuite. Cette séparation reste une simulation pédagogique sans authentification réelle.

## Considered Options

- **Réserver le nom du propriétaire et l'historique aux Staff** : rejeté, car le brief exige que tout le monde puisse savoir qui a une salle.
- **Historique global des réservations annulées visible par tous** : rejeté, car non nécessaire au besoin et contraire à la confidentialité des informations personnelles.
- **Afficher l'adresse électronique, l'identifiant technique ou le rôle dans le planning** : rejeté, car le nom du propriétaire suffit et le rôle n'est pas utile à la consultation.
- **Afficher les réservations annulées dans le planning collectif** : rejeté, car elles n'occupent plus le créneau et brouilleraient la lecture des disponibilités.
- **Historique personnel en mémoire côté client uniquement** : rejeté, car les droits d'accès et le filtrage par utilisateur actif doivent être contrôlés côté serveur.

## Consequences

- Tous les **User** voient le même planning collectif, limité aux **Booking** `ACTIVE` et aux informations autorisées.
- Chaque **User** ne voit que son propre **Booking History** ; changer d'utilisateur change l'historique affiché.
- Les **Booking** `CANCELLED` restent visibles uniquement dans l'historique personnel, avec un marquage clair de leur statut.
- Le planning met en évidence la différence entre créneaux disponibles et occupés.
- Les informations personnelles non nécessaires (courriel, identifiant technique, rôle, annulations) ne sont jamais exposées dans le planning collectif.
