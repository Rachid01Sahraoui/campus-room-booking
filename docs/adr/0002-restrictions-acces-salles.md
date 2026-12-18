# Restrictions d'accès aux salles spéciales

Le brief demande que certaines salles ne soient pas réservables par tout le monde. Nous avons décidé que chaque **Room** porte un attribut booléen `restricted`, fixé explicitement à son initialisation et indépendant de sa capacité, de son emplacement ou de ses équipements. Une **Room** non restreinte est une **Standard Room**, réservable par les **Student** et les **Staff** ; une **Room** restreinte est une **Special Room**, réservable exclusivement par les **Staff**. La restriction est vérifiée côté serveur, en plus d'être reflétée dans l'interface (« Staff Only », action désactivée ou inaccessible avec message explicatif pour un **Student**), et toute tentative non autorisée est refusée sans enregistrer de réservation. Le rôle **Staff** ne dispense d'aucune autre règle métier, notamment les conflits de réservation. Des salles prédéfinies comprennent au minimum une **Standard Room** et une **Special Room** ; la gestion administrative des salles reste hors périmètre.

## Considered Options

- **Aucune restriction** : rejetée, car le brief exige explicitement que certaines salles ne soient pas accessibles à tous.
- **Caractère spécial déduit de la capacité (seuil de places)** : rejeté, car la taille d'une salle ne dit rien du droit de la réserver et mélange deux notions.
- **Liste de rôles autorisés propre à chaque salle** : rejetée, car elle généralise inutilement alors qu'il n'existe que deux **Role** et que la règle se résume à « **Staff** uniquement ».
- **Vérification uniquement dans l'interface** : rejetée, car une requête directe contournerait la restriction ; le contrôle doit aussi être fait côté serveur.

## Consequences

- Les **Student** peuvent consulter toutes les **Room** et leurs disponibilités, mais ne peuvent réserver que les **Standard Room**.
- Les **Staff** peuvent réserver les **Standard Room** et les **Special Room**, sans exemption des règles de conflit.
- Toute tentative de réservation non autorisée est refusée sans création de réservation.
- L'interface distingue clairement les **Special Room** (« Staff Only ») et explique le refus aux **Student**.
- La création et la modification des salles ne font pas partie de l'application ; les salles sont prédéfinies pour la démonstration.
