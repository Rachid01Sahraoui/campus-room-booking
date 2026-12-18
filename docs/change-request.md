# CR-01 · Filtre de capacité minimale

**Origine** — Simulation pédagogique proposée par Codex après la livraison des six tickets, sans demande externe de l’enseignant. [Ticket #15](https://github.com/Rachid01Sahraoui/campus-room-booking/issues/15).

**Demande** — Pour une séance de douze personnes, comment voir immédiatement les salles adaptées sans masquer les horaires déjà occupés ?

**Clarification avec OpenCode** — La capacité désigne les places assises. Le seuil est inclusif et se combine avec la date et la salle. Une valeur vide désactive le filtre. Zéro, les nombres négatifs et les entrées non entières sont refusés. En l’absence de résultat, le lien de réinitialisation conserve la date.

**Portée** — Complément à US2 et à la Q12. La capacité reste indicative lors de la réservation. Les règles d’accès Staff, de durée et de conflit restent identiques. Aucun changement du schéma ni des réservations enregistrées.

**Preuve TDD** — Sur la base `7fdbf56`, les deux tests de `CapacityTests` échouent. Pour le seuil 12 la page rend quatre salles au lieu de trois. Pour 0 elle répond 200 au lieu de 400. Après correction, tester 12 (Atlas, Rif et Boardroom), puis Atlas avec 13 (aucune salle).
