# Démonstration de dix minutes

Avant de commencer, lancer l’application selon le [guide](../README.md). Utiliser uniquement les identités fictives. Préparer deux onglets sur la même journée future et les pages GitHub #15 et #16. H2 repart à zéro à chaque redémarrage.

| Temps | Démonstration | Point à expliquer |
|---|---|---|
| 0–1 min | Lire le [besoin](brief.md) puis le [Warm-up](warmup.md). | Seize tests passaient, mais chacun pouvait annuler la réservation d’un tiers. |
| 1–2 min | Montrer User, Booking, Cancellation dans le [glossaire](../GLOSSARY.md), puis les ADR 0003 et 0008. | La réservation appartient à l’utilisateur de session. Deux créneaux consécutifs ne se chevauchent pas. |
| 2–3 min | Ouvrir la spécification #1 et le ticket #5. | Les critères relient l’écran, la transaction et le test. |
| 3–5 min | Montrer le rouge puis le vert du filtre avec les commandes ci-dessous. | Une salle au seuil exact reste visible. La capacité ne décide jamais du droit de réserver. |
| 5–7 min | Sous Lina, ouvrir Atlas à 10 h sur deux onglets. Dans le premier, réserver jusqu’à midi. Envoyer le second formulaire devenu obsolète. | Un seul enregistrement, l’autre demande reçoit 409. Montrer les quatre cases occupées et le nom. |
| 7–8 min | Montrer Boardroom en lecture seule. Passer à Ines, puis ouvrir My Bookings. Revenir à Lina pour confirmer l’annulation. | Le rôle Staff permet de réserver Boardroom, sans privilège d’annulation sur la réservation de Lina. |
| 8–9 min | Sélectionner 12 places puis Atlas avec 13. Montrer le ticket #15, la PR #16 et sa CI. | Changement simulé. Valeur absente, égalité et résultat vide. |
| 9–10 min | Ouvrir le [rapport](report.pdf). | Expliquer le test d’horloge et la case occupée incorrecte corrigée dans #18. Donner les limites et la répartition réelle du travail. |

## Rejouer le cycle TDD hors du dossier principal

Dans PowerShell à la racine du clone Git, préparer une copie temporaire avant la soutenance. L’application peut rester lancée dans le dossier principal. Le premier test doit échouer, le deuxième doit réussir. Les commandes s’exécutent dans une branche détachée, sans toucher au travail de l’équipe.

```powershell
$demo = Join-Path $env:TEMP ("campus-demo-" + [guid]::NewGuid())
git worktree add --detach $demo 7fdbf56
if ($LASTEXITCODE -ne 0) { throw "Création impossible" }
Push-Location $demo
git restore --source dd42569 -- src/test/java/edu/campus/booking/CapacityTests.java
.\mvnw.cmd clean "-Dtest=CapacityTests" test
git restore --source dd42569 -- src/main
.\mvnw.cmd clean "-Dtest=CapacityTests" test
Pop-Location
```

Ce scénario reconstruit l’état rouge à partir du test livré. Les tests et le code du filtre ont été enregistrés ensemble dans Git.

## Questions pour l’oral individuel

- Pourquoi verrouiller la salle ? Même sans réservation existante, la ligne de salle existe. Deux transactions doivent la verrouiller avant de vérifier les conflits.
- Pourquoi une horloge fixe ? À date réelle variable, un créneau de test devient passé. Une horloge fixée à Casablanca stabilise les assertions.
- Comment conserver l’historique ? Le statut devient CANCELLED et la date d’annulation est conservée. Le calcul de disponibilité ignore ces lignes.
- Que signifie le sélecteur ? Il simule une identité dans la session. Toute personne peut changer de profil. Il ne convient pas à un usage réel.
- Quel est le rôle des deux assistants ? OpenCode a conduit le cadrage puis conseillé les cas de test. Codex a réalisé les modifications, contrôlé les sorties et piloté les PR. Identifier séparément les décisions effectivement relues par chaque membre.
