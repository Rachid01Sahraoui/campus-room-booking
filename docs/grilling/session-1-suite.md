# Grilling · Suite de la session 1

Reprise assistée par Codex. La question 11 figure à la fin de [la première partie](session-1.md). Les hypothèses suivantes restent à relire en équipe.

## Codex

Q11 : je retiens A comme hypothèse de travail, sans quota. Documente cette décision et l'absence de plafond cumulé dans l'ADR 0006. Reprise assistée par Codex sur demande de l'utilisateur. Les choix suivants sont des propositions à relire par l'équipe. Regroupe les dernières questions importantes restant avant la spec dans ta réponse, sans en inventer pour atteindre un nombre. Aucune publication, aucun commit, aucun code, reste dans ce dépôt.

## OpenCode

J'ai documenté Q11 dans `docs/adr/0006-limites-duree-reservations.md` : l'absence de quota journalier et de plafond cumulé y figure explicitement comme **hypothèse de travail à relire par l'équipe**, avec les alternatives rejetées et les conséquences. Aucun code, aucun commit, aucune publication.

État actuel : `GLOSSARY.md` contient 16 termes métier et `docs/adr/` contient 10 ADR.

Voici les dernières questions importantes qui restent avant la spec. Ce sont des propositions à relire par l'équipe.

---

❓ **Q12 — Catalogue des salles et capacité** : quelles informations une **Room** doit-elle porter et afficher, et la capacité doit-elle limiter les réservations ?

Options possibles :
- **A.** Nom, bâtiment, capacité et type (**Standard Room** / **Special Room**) ; la capacité est purement indicative et ne bloque jamais une réservation, aucun nombre de participants n'est demandé.
- **B.** Uniquement le nom et le type (**Standard Room** / **Special Room**), sans capacité ni bâtiment.
- **C.** Informations enrichies (capacité, bâtiment, équipements) avec contrôle de la capacité lors de la réservation.

➡️ **Réponse recommandée : A.** La capacité et le bâtiment aident l'utilisateur à choisir une salle sans ajouter de règle métier ; contrôler la capacité (C) supposerait de demander le nombre de participants et d'inventer une règle absente du brief. Le minimum (B) est trop pauvre pour une interface « facile à utiliser ». Les équipements restent hors périmètre.

---

❓ **Q13 — Langue de l'interface** : dans quelle langue l'interface et les messages doit-elle être rédigée ?

Options possibles :
- **A.** Anglais, cohérent avec le brief et les libellés déjà validés (**Room Schedule**, **My Bookings**, « Staff Only »).
- **B.** Français, cohérent avec l'équipe et le fuseau `Africa/Casablanca`.
- **C.** Interface bilingue français/anglais.

➡️ **Réponse recommandée : A.** Les termes validés dans les décisions sont déjà en anglais et le brief est rédigé en anglais ; rester en anglais évite des libellés mixtes. Le format horaire reste sur 24 heures. Une interface bilingue (C) ajoute de la complexité hors périmètre.

---

❓ **Q14 — Navigation, filtrage et point d'entrée de la réservation** : comment le **Room Schedule** et la création d'une **Booking** sont-ils organisés ?

Options possibles :
- **A.** **Room Schedule** par journée : une date sélectionnée (entre aujourd'hui et J+30, dimanches désactivés), grille des **Room** × créneaux de 08 h à 20 h par pas de 30 minutes, distinction visuelle libre/occupé, filtre optionnel par salle ; un clic sur un créneau libre ouvre le formulaire prérempli (salle, date, heure de début) avec choix de l'heure de fin et de l'utilisateur actif. **My Bookings** reste séparé.
- **B.** Vue hebdomadaire du planning avec formulaire de réservation séparé.
- **C.** Simple liste des réservations du jour avec champs de formulaire classiques (salle, date, début, fin).

➡️ **Réponse recommandée : A.** C'est la vue qui répond le mieux au brief (« voir ce qui est libre, réserver ») : elle rend les disponibilités directement lisibles, contrairement au prototype où il fallait les déduire, et propose naturellement des heures alignées sur 30 minutes. La vue hebdomadaire (B) est plus dense et moins simple à maîtriser pour un petit périmètre.

---

Les autres points restants (noms et courriels exacts des utilisateurs de démonstration, nombre et noms des salles prédéfinies, formulation des messages d'erreur) sont des détails de spec déjà encadrés par les décisions existantes ; je ne les transforme pas en questions métier supplémentaires.

## Codex

Q12 A capacité indicative, Q13 A anglais et format 24 h, Q14 A planning journalier par salle, filtre facultatif. Utilisateur actif choisi dans la session avant la réservation, jamais dans la requête de création. Modification par annulation puis nouvelle réservation. H2 en mémoire avec données fictives. Note ces hypothèses de conception proposées par Codex dans docs/adr/0011-catalogue-planning.md uniquement. Termine par un bref handoff, sans autre action ni publication.

## OpenCode

J'ai créé `docs/adr/0011-catalogue-planning.md` uniquement, avec les hypothèses de conception Q12, Q13 et Q14 (catalogue et capacité indicative, interface anglaise 24 h, planning journalier par salle avec filtre facultatif, utilisateur actif issu de la session uniquement, modification par annulation puis nouvelle réservation, H2 en mémoire avec données fictives), leurs alternatives rejetées et conséquences.

**Handoff** : la clarification métier est suffisamment avancée pour passer à la rédaction de la spécification. Documents de référence : `GLOSSARY.md` (16 termes) et `docs/adr/0001` à `0011`. Aucun code, aucun commit, aucune publication. Les points restants (noms/courriels des utilisateurs fictifs, liste exacte des salles, formulation des messages) sont à fixer en spec dans le respect des ADR.
