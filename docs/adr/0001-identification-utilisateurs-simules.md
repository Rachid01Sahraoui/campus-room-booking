# Identification par des utilisateurs simulés prédéfinis

L'application est une simulation pédagogique qui doit savoir qui occupe une salle et restreindre certaines salles selon le rôle, sans mettre en place d'authentification réelle. Nous avons décidé de fournir une liste prédéfinie de **User** simulés — identifiant unique, nom complet, adresse électronique unique et **Role** parmi **Student** (`STUDENT`) et **Staff** (`STAFF`) — sélectionnables dans une liste déroulante. L'utilisateur choisi reste actif dans la session jusqu'à ce qu'un autre soit sélectionné ou que la session expire ; son rôle ne peut pas être modifié depuis le formulaire de réservation. Au moins quatre utilisateurs de démonstration (deux **Student** et deux **Staff**) sont fournis pour tester les règles métier et les droits d'accès.

## Considered Options

- **Saisie libre du nom, du courriel et d'un rôle auto-déclaré à chaque réservation** : rejetée, car n'importe qui pourrait se déclarer **Staff** et la propriété d'une réservation ne serait pas fiable.
- **Authentification réelle avec comptes, inscription et mots de passe** : rejetée, car hors du périmètre de la simulation pédagogique et porteuse de complexité inutile.
- **Ajout d'un rôle Administrateur** : rejeté afin de respecter le périmètre initial ; seuls `STUDENT` et `STAFF` existent.

## Consequences

- Le **Role** est fixé par les données de démonstration et ne peut pas être changé dans le formulaire de réservation.
- L'identité active dans la session sert de base aux règles de propriété des réservations, d'annulation et de consultation du planning.
- Aucune inscription, aucun mot de passe et aucune gestion de comptes réels ne sont développés.
- Les permissions précises de chaque **Role** restent à définir dans les décisions ultérieures.
