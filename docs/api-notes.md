# Notes Atelier 5 — Spring MVC, Postman et SpringDoc / Swagger

Configuration retenue : `server.port=8089` (le port `8080` est occupé par Oracle TNSLSNR sur cette machine), `server.servlet.context-path=/api`.
Toutes les URLs ci-dessous sont donc préfixées par `http://localhost:8089/api`.
Swagger UI : `/api/swagger-ui.html` · Spécification OpenAPI : `/api/v3/api-docs`.

## A. Endpoints

| Contrôleur | Verbe et route | Service appelé | Succès | Codes d'erreur |
|---|---|---|---|---|
| `AgenceController` | `GET /api/agences` | `IAgenceService.findAll()` | 200 | — |
| `AgenceController` | `GET /api/agences/{id}` | `IAgenceService.findById(id)` | 200 | 404 |
| `AgenceController` | `POST /api/agences` | `IAgenceService.create(agence)` | 201 | 400 |
| `AgenceController` | `PUT /api/agences/{id}` | `IAgenceService.update(id, agence)` | 200 | 400, 404 |
| `AgenceController` | `DELETE /api/agences/{id}` | `IAgenceService.deleteById(id)` | 204 | 404 |
| `EmployeController` | `GET /api/employes` | `IEmployeService.findAll()` | 200 | — |
| `EmployeController` | `GET /api/employes/{id}` | `IEmployeService.findById(id)` | 200 | 404 |
| `EmployeController` | `POST /api/employes` | `IEmployeService.create(employe)` | 201 | 400 |
| `EmployeController` | `PUT /api/employes/{id}` | `IEmployeService.update(id, employe)` | 200 | 400, 404 |
| `EmployeController` | `DELETE /api/employes/{id}` | `IEmployeService.deleteById(id)` | 204 | 404 |
| `VehiculeController` | `GET /api/vehicules` | `IVehiculeService.findAll()` | 200 | — |
| `VehiculeController` | `GET /api/vehicules/{id}` | `IVehiculeService.findById(id)` | 200 | 404 |
| `VehiculeController` | `POST /api/vehicules` | `IVehiculeService.create(vehicule)` | 201 | 400 |
| `VehiculeController` | `PUT /api/vehicules/{id}` | `IVehiculeService.update(id, vehicule)` | 200 | 400, 404 |
| `VehiculeController` | `DELETE /api/vehicules/{id}` | `IVehiculeService.deleteById(id)` | 204 | 404 |
| `EquipementController` | `GET /api/equipements` | `IEquipementService.findAll()` | 200 | — |
| `EquipementController` | `GET /api/equipements/{id}` | `IEquipementService.findById(id)` | 200 | 404 |
| `EquipementController` | `POST /api/equipements` | `IEquipementService.create(equipement)` | 201 | 400 |
| `EquipementController` | `PUT /api/equipements/{id}` | `IEquipementService.update(id, equipement)` | 200 | 400, 404 |
| `EquipementController` | `DELETE /api/equipements/{id}` | `IEquipementService.deleteById(id)` | 204 | 404 |
| `ClientController` | `GET /api/clients` | `IClientService.findAll()` | 200 | — |
| `ClientController` | `GET /api/clients/{id}` | `IClientService.findById(id)` | 200 | 404 |
| `ClientController` | `POST /api/clients` | `IClientService.create(client)` | 201 | 400 |
| `ClientController` | `PUT /api/clients/{id}` | `IClientService.update(id, client)` | 200 | 400, 404 |
| `ClientController` | `DELETE /api/clients/{id}` | `IClientService.deleteById(id)` | 204 | 404 |
| `ReservationController` | `GET /api/reservations` | `IReservationService.findAll()` | 200 | — |
| `ReservationController` | `GET /api/reservations/{id}` | `IReservationService.findById(id)` | 200 | 404 |
| `ReservationController` | `POST /api/reservations` | `IReservationService.create(reservation)` | 201 | 400 |
| `ReservationController` | `PUT /api/reservations/{id}` | `IReservationService.update(id, reservation)` | 200 | 400, 404 |
| `ReservationController` | `DELETE /api/reservations/{id}` | `IReservationService.deleteById(id)` | 204 | 404 |
| `ContratController` | `GET /api/contrats` | `IContratService.findAll()` | 200 | — |
| `ContratController` | `GET /api/contrats/{id}` | `IContratService.findById(id)` | 200 | 404 |
| `ContratController` | `POST /api/contrats` | `IContratService.create(contrat)` | 201 | 400 |
| `ContratController` | `PUT /api/contrats/{id}` | `IContratService.update(id, contrat)` | 200 | 400, 404 |
| `ContratController` | `DELETE /api/contrats/{id}` | `IContratService.deleteById(id)` | 204 | 404 |
| `MaintenanceController` | `GET /api/maintenances` | `IMaintenanceService.findAll()` | 200 | — |
| `MaintenanceController` | `GET /api/maintenances/{id}` | `IMaintenanceService.findById(id)` | 200 | 404 |
| `MaintenanceController` | `POST /api/maintenances` | `IMaintenanceService.create(maintenance)` | 201 | 400 |
| `MaintenanceController` | `PUT /api/maintenances/{id}` | `IMaintenanceService.update(id, maintenance)` | 200 | 400, 404 |
| `MaintenanceController` | `DELETE /api/maintenances/{id}` | `IMaintenanceService.deleteById(id)` | 204 | 404 |
| `PaiementController` | `GET /api/paiements` | `IPaiementService.findAll()` | 200 | — |
| `PaiementController` | `GET /api/paiements/{id}` | `IPaiementService.findById(id)` | 200 | 404 |

`PaiementController` n'expose **aucune** méthode `POST`/`PUT`/`DELETE` : `POST /api/paiements` renvoie **405 Method Not Allowed** (corps JSON produit par `GlobalExceptionHandler`). Les 404 proviennent de `ResourceNotFoundException`, les 400 de `IllegalArgumentException` (identifiant fourni à la création, champ obligatoire vide, montant/tarif négatif, `dateFin < dateDebut`) et le 405 de `HttpRequestMethodNotSupportedException`.

Adaptations au modèle AutoLoc :
- `Contrat.reservation` est obligatoire (`nullable=false`, FK unique) : le corps d'un `POST /api/contrats` doit contenir `"reservation": {"idReservation": ...}` (récupéré depuis `00 - Setup`).
- Les associations imbriquées utilisent les noms exacts des identifiants : `idAgence`, `idVehicule`, `idClient`, `idReservation`.
- `Equipement` n'a pas de champ quantité et `Maintenance` n'a pas de champ coût dans ce modèle : les règles 400 portent sur `libelle` et sur les dates.

## B. Annotations Jackson

| Association / propriété | Annotation retenue | Justification |
|---|---|---|
| `Contrat.paiements` (`@OneToMany`, cascade `ALL`, `orphanRemoval`) | `@JsonManagedReference("contrat-paiements")` | Vraie composition : les paiements sont créés dans le JSON du contrat et doivent être sérialisés/désérialisés avec leur lien vers le parent. |
| `Paiement.contrat` (`@ManyToOne`, `nullable=false`) | `@JsonBackReference("contrat-paiements")` | Même nom de référence : Jackson restaure `paiement.contrat` à la lecture du JSON du contrat, ce qui permet à Hibernate d'écrire `id_contrat` en cascade. |
| `Contrat.reservation` (`@OneToOne` propriétaire, `nullable=false`) | `@JsonProperty(access = WRITE_ONLY)` | Doit être lisible à l'entrée (`"reservation": {"idReservation": ...}`) mais non renvoyé dans la réponse pour éviter d'exposer un proxy LAZY. |
| `Reservation.contrat` (`@OneToOne(mappedBy)`) | `@JsonIgnore` | Côté inverse : le contrat n'est pas créé depuis le JSON d'une réservation ; ignorer évite le cycle `Reservation → Contrat → Reservation`. |
| `Agence.employes`, `Agence.vehicules` | `@JsonIgnore` | Collections inverses : employés et véhicules se créent seuls avec `{"agence": {"idAgence": ...}}` ; ignorer évite boucle et payload inutile. |
| `Client.reservations`, `Vehicule.maintenances`, `Vehicule.reservations`, `Equipement.vehicules` | `@JsonIgnore` | Même logique : côté inverse non nécessaire dans la réponse, la référence est portée par l'entité enfant. |
| `Vehicule.agence`, `Employe.agence`, `Maintenance.vehicule`, `Reservation.vehicule`, `Reservation.client`, `Vehicule.equipements` | Aucune | Côtés propriétaires : ils acceptent un objet imbriqué contenant uniquement l'identifiant et restent sérialisables. |
| Toutes les entités | `@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})` | Évite `No serializer found ... ByteBuddyInterceptor` sur les associations LAZY sans recourir au palliatif `fail-on-empty-beans=false`. |

**Différence `@JsonBackReference` vs `@JsonIgnore` :** `@JsonBackReference` est *participatif* : la propriété est omise à la sérialisation mais **renseignée à la désérialisation** pour reconstruire le lien enfant → parent (indispensable pour la cascade `Contrat → Paiement`). `@JsonIgnore` est *totalement absent* des deux sens : ni lu ni écrit (ex. `Agence.vehicules`, `Reservation.contrat`). C'est pourquoi `@JsonBackReference` ne doit pas être utilisé sur `Reservation.client` : le client disparaîtrait à l'entrée et le POST créerait une réservation sans client.

## C. Postman et Swagger

| Outil | Apport | Exemple concret rencontré |
|---|---|---|
| **Postman** (collection `postman/AutoLoc.postman_collection.json`, environnement `local`) | Client HTTP rejouable : requêtes organisées en dossiers, variables (`{{baseUrl}}`, `{{agenceId}}`, `{{contratId}}`…), scripts `Scripts > After response` (`pm.test`, `pm.environment.set`) pour vérifier statuts/corps et enchaîner les scénarios. | Dossier `Contrats` → « Créer un contrat avec ses paiements » : `POST /api/contrats` avec 2 paiements (150 CARTE + 330 VIREMENT) renvoie **201** et mémorise `contratCascadeId` + `paiementCascadeId` ; `GET /api/paiements` montre les 2 paiements créés par cascade PERSIST ; `DELETE /api/contrats/{{contratCascadeId}}` renvoie **204** puis `GET /api/paiements/{{paiementCascadeId}}` renvoie **404** (cascade REMOVE). Exécution complète : **72 requêtes / 104 assertions réussies** (Newman). |
| **Swagger UI / SpringDoc** | Documentation générée automatiquement depuis les contrôleurs (`/api/v3/api-docs`), synchronisée avec le code, avec `Try it out`, `Execute`, curl et section `Schemas`. | `GET /api/swagger-ui.html` affiche les 9 groupes (`Agences`, `Contrats`, `Paiements`, `Clients`, `Véhicules`, `Équipements`, `Réservations`, `Employés`, `Maintenances`), les résumés `@Operation`, les `@ApiResponse` (200/201/204/400/404) et le schéma déduit de `Contrat`. « Try it out » sur `GET /api/contrats/9999` renvoie 404 avec le corps d'erreur JSON. |

Ils sont complémentaires : Postman **teste** (assertions enchaînées, état, scénarios métier), Swagger UI **documente et explore** le contrat d'API.

## D. Anomalies SonarQube for IDE / qualité corrigées

| Règle / anomalie | Constat | Correction |
|---|---|---|
| `java:S1128` — Imports inutiles | Après passage de `ResponseEntity<...>` aux retours directs + `@ResponseStatus`, plusieurs imports de contrôleurs sont devenus inutiles ; imports et chaînes parasites dans les exceptions. | Suppression des imports inutiles et régénération UTF-8 propre des 9 contrôleurs et de `GlobalExceptionHandler`. |
| `java:S6813` — Field dependency injection | Injection par attribut susceptible de masquer une dépendance `null` hors conteneur. | Tous les contrôleurs utilisent `private final I...Service` + `@RequiredArgsConstructor` (injection par constructeur) ; aucun accès direct à un repository. |
| `java:S112` / exceptions génériques | Une `RuntimeException` générique ne porte pas de sémantique HTTP claire. | `ResourceNotFoundException` → 404, `IllegalArgumentException` → 400, `HttpRequestMethodNotSupportedException` → 405 via `GlobalExceptionHandler` (corps `status`, `error`, `message`, `path`, `timestamp`). |
| Défaut de sérialisation (bidirectionnalité / LAZY) | Sans annotations Jackson : `StackOverflowError` sur `Contrat ↔ Paiement` et `No serializer found ... ByteBuddyInterceptor` sur les `@ManyToOne` LAZY. | Paire `@JsonManagedReference` / `@JsonBackReference` pour la composition, `@JsonIgnore` sur les collections inverses et `@JsonIgnoreProperties` sur les entités. |
| Duplication du préfixe d'URL | `@RequestMapping("/api/...")` combiné à un `context-path` ajoutait un niveau d'URL inutile. | `server.servlet.context-path=/api` défini une seule fois ; `@RequestMapping("/contrats")` etc. |
| Dette technique assumée : exposition directe d'entités JPA | Couplage API ↔ schéma de base et champs internes visibles (ex. objets imbriqués ne contenant que l'identifiant dans la réponse JSON). | Choix volontaire et provisoire de l'atelier ; sera résolu par les DTO au Chapitre 10. |

## E. Questions de compréhension

1. **Quel composant reçoit toutes les requêtes, et comment retrouve-t-il la méthode du contrôleur à appeler ?**
   Le `DispatcherServlet` (front controller). Il interroge les `HandlerMapping` qui comparent le chemin et le verbe HTTP aux `@RequestMapping` / `@GetMapping`… pour obtenir un `HandlerMethod`, puis délègue à un `HandlerAdapter` : conversion du JSON en objet (`@RequestBody` via `HttpMessageConverter`), appel du contrôleur → service → repository, puis sérialisation de la réponse (ou passage par `@RestControllerAdvice` en cas d'exception).

2. **Pourquoi `ContratController` dépend-il de `IContratService` et non de `ContratRepository` ni de `ContratServiceImpl` ?**
   Dépendre de l'interface `IContratService` applique l'inversion de dépendance : faible couplage, possibilité de remplacer l'implémentation ou de la mocker en test. Le contrôleur ne doit pas toucher `ContratRepository` (les règles métier et la transactionnalité appartiennent à la couche Service) ni l'implémentation concrète (couplage inutile à ses détails).

3. **Pourquoi un POST renvoie-t-il 201 et un DELETE 204 ? Pourquoi une ressource absente donne-t-elle 404 et non 500 ?**
   `201 Created` indique qu'une nouvelle ressource a été créée (avec son identifiant généré dans le corps) ; `204 No Content` indique une suppression réussie sans corps de réponse. Une ressource absente est une **erreur client** : `ResourceNotFoundException` est traduite en `404` par `GlobalExceptionHandler`, tandis que `500` signalerait une erreur interne inattendue du serveur.

4. **Pourquoi `PaiementController` n'expose-t-il que des GET ? Quelle réponse reçoit un POST `/api/paiements` ?**
   Les paiements sont en composition avec le contrat (`cascade = ALL`, `orphanRemoval = true`) : leur création, modification et suppression passent par `Contrat`, afin de préserver la cohérence de l'agrégat. Comme aucun handler `POST` n'existe sur `/paiements`, Spring renvoie **405 Method Not Allowed** (avec un corps JSON généré par notre handler dédié).

5. **Quels risques présente l'exposition directe des entités JPA ? Pourquoi `Contrat.paiements` utilise-t-il `@JsonManagedReference` alors que `Agence.vehicules` utilise `@JsonIgnore` ?**
   Risques : couplage de l'API au schéma de base, fuite de champs internes, sérialisation de proxies LAZY (`ByteBuddyInterceptor`), boucles infinies sur associations bidirectionnelles et validation dépendante du modèle JPA (d'où les DTO au Chapitre 10). `Contrat.paiements` est une **composition** : les paiements naissent dans le JSON du contrat, il faut donc les sérialiser **et** restaurer le lien vers le contrat à la désérialisation → `@JsonManagedReference` + `@JsonBackReference`. `Agence.vehicules` est une **collection inverse** : le véhicule se crée seul en référençant son agence (`{"agence": {"idAgence": 1}}`), la collection n'est jamais nécessaire dans le JSON d'une agence → `@JsonIgnore` suffit et évite cycle + surcharge.
