# Campus Room Booking

Planning universitaire local sous Spring Boot, Java 21, Thymeleaf et H2. Le planning affiche les salles, les disponibilités par demi-heure et le titulaire de chaque réservation active. Les horaires suivent Africa/Casablanca.

![Planning de démonstration](docs/images/schedule.png)

## Lancer le projet

Un JDK 21 et un accès Internet pour le premier téléchargement Maven suffisent. Le wrapper est inclus. Dans PowerShell à la racine du dépôt, vérifier les tests puis lancer le serveur.

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

Sous Linux ou macOS, utiliser `./mvnw clean verify` puis `./mvnw spring-boot:run`. Ouvrir [localhost:8080](http://localhost:8080). Arrêter le serveur avec Ctrl+C.

## Essayer en deux minutes

1. Lina et Adam sont étudiants. Ines et Sami représentent le personnel. Choisir un profil avec **Switch**. La simulation démarre avec Lina.
2. Choisir un jour ouvert, une salle et éventuellement un minimum de places. Choisir **Show schedule**. Le vert indique un début possible, l’orange un créneau réservé, le gris un créneau indisponible pour le profil ou l’heure.
3. Cliquer sur une heure puis sélectionner la fin et **Book room**. Réserver de 30 minutes à 4 heures du lundi au samedi, de 08 h à 20 h, dans les 30 jours à venir. Les heures déjà atteintes sont exclues.
4. Ouvrir **My Bookings**, cocher la confirmation puis choisir **Cancel booking**. L’annulation reste visible et libère la salle.

Les données sont fictives et disparaissent au redémarrage. Il n’y a pas de mot de passe. Ne pas utiliser ce démonstrateur pour des données réelles. La branche [experiment/warmup](https://github.com/Rachid01Sahraoui/campus-room-booking/tree/experiment/warmup) conserve le prototype séparément.

## Dossier de projet

[Rapport de deux pages](docs/report.pdf) · [Démonstration et oral](docs/demo.md) · [Journal](docs/log.md) · [Rétrospective](docs/retro.md)

[Brief](docs/brief.md) · [Warm-up](docs/warmup.md) · [Entretien](docs/grilling/session-1.md) et [suite](docs/grilling/session-1-suite.md) · [Glossaire](GLOSSARY.md) · [Décisions](docs/adr/) · [Spécification](docs/spec.md) · [Tickets](docs/tickets.md) · [Évolution simulée](docs/change-request.md)
