# AGENTS.md

Campus Room Booking Application — Spring Boot 4.2.1, Java 21 (cible), Thymeleaf, Spring Data JPA, H2.

## Commandes
- Vérifier : `.\mvnw.cmd verify` (Linux/macOS : `./mvnw verify`).
- Démarrer : `.\mvnw.cmd spring-boot:run`.

## Conventions
- Utiliser les imports `jakarta.*`.
- Organiser le code par fonctionnalité.
- Respecter `GLOSSARY.md` et `docs/adr/`. Lire `docs/spec.md`, `docs/tickets.md` et compléter `docs/log.md`.
- TDD : écrire un test en échec avant chaque nouvelle fonctionnalité.
- Exécuter Maven `verify` avant chaque commit.
- Ne jamais supprimer ni affaiblir un test existant sans autorisation.

## Agent skills (Matt Pocock)
- Issue tracker GitHub (`gh`) : `docs/agents/issue-tracker.md` ; labels de triage : `docs/agents/triage-labels.md`.
- Documentation de domaine et ADR : `docs/agents/domain.md`.
