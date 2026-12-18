# Journal de travail

Conventions de lecture :

- **Duration** distingue la durée d'exécution affichée par l'agent de la durée totale du travail humain.
- **To complete** signale une information non renseignée.
- Les séances de préparation précèdent les tickets. Les temps OpenCode ci-dessous mesurent les échanges et excluent la réalisation par Codex.

| Date       | Team members | Step / Ticket                                                        | Agent / Model                 | Duration                                                                                                  | Tasks performed                                                                                                                                                                   | Problems encountered | Result                                                                                                                                  |
| ---------- | ------------ | -------------------------------------------------------------------- | ----------------------------- | --------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| 18/12/2026 | To complete  | Étape 0 — Configuration des skills (aucun ticket)                    | OpenCode / DeepSeek V4.1 Flash | Agent (OpenCode) : 2 min 37 s<br>Durée totale du travail humain : To complete                            | Configuration des skills Matt Pocock ; configuration de GitHub Issues ; configuration des labels de triage ; création des fichiers `docs/agents/`                                  | To complete          | Configuration réussie.                                                                                                                  |
| 18/12/2026 | To complete  | Étape 0 — Configuration de l'intégration continue (aucun ticket)     | OpenCode / DeepSeek V4.1 Flash | Agent (OpenCode) : 1 min 3 s<br>Durée totale du travail humain : To complete                             | Création du workflow GitHub Actions ; finalisation de `AGENTS.md` ; vérification du test `contextLoads()` ; Maven `verify` réussi                                                  | To complete          | GitHub Actions réussi (52 s) ; commit `7846715` ; workflow run ID `50354545339`.                                                        |
| 18/12/2026 | To complete  | Étape 1 — Préparation du brief client et du journal de travail       | OpenCode / DeepSeek V4.1 Flash | Agent (OpenCode) : 22,7 s<br>Durée totale du travail humain : To complete                                 | Lecture des instructions du projet ; création de `docs/brief.md` ; initialisation du journal de travail ; documentation des sessions précédentes                                     | To complete          | Documentation initiale préparée conformément au cahier des charges.                                                                     |
| 18/12/2026 | To complete | Étape 1 — Warm-up (aucun ticket) | OpenCode / DeepSeek V4.1 Flash | Agent (OpenCode) : 4 min 01 s<br>Durée totale du travail humain : To complete | Génération à partir du prompt « Build a page to book a room. », tests et analyse des choix implicites | Aucune question métier. Rôle autodéclaré, annulation sans vérification du propriétaire, contrôle incomplet des heures passées et risque de conflit simultané | 16 tests automatisés réussis, 5 essais manuels déclarés réussis. [Bilan et captures](warmup.md) · [Prototype isolé](https://github.com/Rachid01Sahraoui/campus-room-booking/tree/experiment/warmup) |
| 18/12/2026 | To complete | Étape 1 — [Grilling, session 1](grilling/session-1.md) | OpenCode / DeepSeek V4.1 Flash | Temps écoulé jusqu'à Q11 (min:s) : 14:46. Temps humain : To complete | Clarification des règles de réservation, d'annulation et de visibilité | To complete | Q1 à Q10 validées, glossaire et ADR 0001 à 0010 enregistrés. Q11 en attente. |
| 18/12/2026 | Codex + OpenCode | Étape 1 — [suite du cadrage](grilling/session-1-suite.md) | DeepSeek V4.1 Flash | Durée humaine non relevée | Q11 à Q14 | Choix délégués à revoir | ADR 0006 et 0011 |
| 18/12/2026 | Codex + OpenCode | Étape 2 | DeepSeek V4.1 Flash | Non chronométré | Spécification #1 | Relecture humaine en attente | Six récits utilisateur |
| 18/12/2026 | Codex + OpenCode | Étape 3 | DeepSeek V4.1 Flash | Non chronométré | Découpage et dépendances | Périmètre T2 précisé | Tickets #2 à #7 |
| 18/12/2026 | Codex + OpenCode | T1 · #2 | DeepSeek V4.1 Flash (conseil), Codex (implémentation) | Non chronométré | Catalogue H2 sur la page accueil | GET / en échec 404 avant le contrôleur. MockMvc vérifie salles, capacité et indicateur Staff Only. | Maven verify et revue automatisée, validation humaine à compléter |
| 18/12/2026 | Codex + OpenCode | T2 · #3 | DeepSeek V4.1 Flash (conseil), Codex (implémentation) | Non chronométré | Identité simulée par session | Indication View only absente avant implémentation. Contrôles de changement, session indépendante et identifiant invalide. | Maven verify et revue automatisée, validation humaine à compléter |
| 18/12/2026 | Codex + OpenCode | T3 · #4 | DeepSeek V4.1 Flash (conseil), Codex (implémentation) | Non chronométré | Planning et choix du créneau | Route absente (404), puis tests des bornes avec horloge fixe. Entité HTML incompatible avec XPath corrigée. | Maven verify et revue automatisée, validation humaine à compléter |
| 18/12/2026 | Codex + OpenCode | T4 · #5 | DeepSeek V4.1 Flash (conseil), Codex (implémentation) | Non chronométré | Réservations et protection des accès simultanés | POST 404 initialement. Deux requêtes concurrentes sur une salle donnent une redirection et un conflit 409. Vérification du rôle, des dates et de la visibilité. | Maven verify et revue automatisée, validation humaine à compléter |
| 18/12/2026 | Codex + OpenCode | T5 · #6 | DeepSeek V4.1 Flash (conseil), Codex (implémentation) | Non chronométré | Historique individuel et phases temporelles | Page initialement 404. Isolation après changement de profil et classement vérifié aux instants de début et de fin. | Maven verify et revue automatisée, validation humaine à compléter |
| 18/12/2026 | Codex + OpenCode | T6 · #7 | DeepSeek V4.1 Flash (conseil), Codex (implémentation) | Non chronométré | Annulation confirmée et conservation de la trace | Route initialement absente. Refus pour un tiers et un double envoi. Vérification de la libération et de la réutilisation. | Maven verify et revue automatisée, validation humaine à compléter |
| 18/12/2026 | Codex + OpenCode | CR-01 · #15 | DeepSeek V4.1 Flash et Codex | Non chronométré | Clarification, filtre et tests | 2 échecs initiaux dans CapacityTests | Seuil inclusif et filtre facultatif. Demande simulée. |
| 18/12/2026 | Codex | Contrôle T6 | Chrome et Maven | Non chronométré | Correction et vérification | La première CI de #14 a révélé que les tests utilisaient le temps réel | Horloge fixe importée, 10 tests réussis, parcours navigateur et largeur 390 px vérifiés |
| 18/12/2026 | Codex | #17 · Recette Chrome | Chrome et MockMvc | Non chronométré | Vérification visuelle et assertion sur les cases | 0 case occupée au lieu de 6, malgré la présence du nom | Index typé par salle puis heure. Chrome confirme la libération après annulation. |
| 18/12/2026 | Codex + OpenCode | Étape 5 | Retro Campus | Temps humain non renseigné | Revue des traces, rapport et démonstration | Horloge répétée et références incomplètes | [Rétrospective](retro.md) et annotation commune de test |

## Répétition technique du filtre

Le 18 décembre, Codex a rejoué les deux versions de CR-01 dans une copie isolée. Deux échecs avant modification, puis deux réussites après recompilation complète. La première tentative de recompilation incrémentale gardait les anciennes classes. La répétition de dix minutes par l’équipe reste à faire.

## Durées des échanges OpenCode après le premier point de sauvegarde

Mesures tirées des horodatages du premier message et du dernier événement de chaque échange. Elles incluent les pauses éventuelles. La durée de réalisation de chaque fonctionnalité est distincte.

| Session | Temps écoulé |
|---|---:|
| Retro Campus | 34.6 s |
| CR-01 filtre capacité | 34.9 s |
| T6 Tests Campus | 4.9 s |
| T5 Tests Campus | 5.2 s |
| T4 Tests Campus | 5.3 s |
| T3 Tests Campus | 3.4 s |
| T2 Tests Campus | 4.4 s |
| T1 Tests Campus | 3 s |
| Tickets Campus | 100.8 s |
| Spec Campus | 50.6 s |
| Cadrage (suite Q11–Q14) | 115.8 s |
