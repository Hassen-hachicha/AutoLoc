# Notes Atelier 6 - DTO, Bean Validation et affectations

Dépendance ajoutée : `spring-boot-starter-validation` (Hibernate Validator + API `jakarta.validation`).
URLs : `http://localhost:8089/api/...` (`server.port=8089`, `context-path=/api`), Swagger UI `/api/swagger-ui.html`.

## A. Les deux méthodes d'affectation

| Contrôleur | Verbe et route | Corps de requête (DTO validé) | Réponse (DTO) |
|---|---|---|---|
| `MaintenanceController` | `PUT /api/maintenances/affectation-vehicule` | `AffectationMaintenanceRequest` : `idMaintenance`, `idVehicule` | `MaintenanceAffecteeDTO` : `idMaintenance`, `idVehicule`, `immatriculation` |
| `VehiculeController` | `PUT /api/vehicules/affectation-equipement` | `AffectationEquipementRequest` : `idVehicule`, `idEquipement` | `VehiculeEquipementDTO` : `idVehicule`, `idEquipement`, `immatriculation`, `libelle` |

Exemples :

```json
PUT /api/maintenances/affectation-vehicule
{"idMaintenance": 4, "idVehicule": 15}
→ 200 {"idMaintenance": 4, "idVehicule": 15, "immatriculation": "A6B-1798213270"}

PUT /api/vehicules/affectation-equipement
{"idVehicule": 15, "idEquipement": 7}
→ 200 {"idVehicule": 15, "idEquipement": 7, "immatriculation": "A6B-1798213270", "libelle": "GPS Atelier 6 1798213270"}
```

## B. DTO et validation

- Les DTO sont regroupés dans `tn.esprit.autoloc.dto`. Les **requêtes** n'exposent que les identifiants ; les **réponses** ne renvoient que les champs utiles au client, jamais l'entité JPA ni ses associations LAZY.
- Chaque identifiant porte `@NotNull(message = "...")` et `@Positive(message = "...")` (Bean Validation / Jakarta Validation). `@NotNull` interdit l'absence ou `null`, `@Positive` interdit `0` et les valeurs négatives.
- Le contrôleur annoté `@Valid @RequestBody` déclenche la validation avant l'appel au service ; en cas d'échec, Spring lève `MethodArgumentNotValidException`, traduite par `GlobalExceptionHandler` en **400** avec `fieldErrors` (une entrée par champ invalide).
- Services `@Transactional` : `IMaintenanceService.affecterVehicule` charge la maintenance et le véhicule (404 `ResourceNotFoundException` si l'un manque), met à jour `maintenance.vehicule` et sauvegarde ; `IVehiculeService.affecterEquipement` charge le véhicule et l'équipement (404 si absent), ajoute l'équipement à la collection `vehicule.equipements` **sans doublon**, puis sauvegarde.
- Réponses documentées dans Swagger via `@Operation`, `@ApiResponses` (200 / 400 / 404) et `@Schema` sur les champs des DTO.

## C. Vérification

- Build Maven : `mvn -B -DskipTests clean package` → `BUILD SUCCESS`.
- Tests HTTP réels : 200 (affectation + persistance vérifiée en base), 400 (champ manquant, `0`, négatif), 404 (maintenance/véhicule/équipement inexistant), idempotence du lien véhicule-équipement, schémas OpenAPI présents.
- Collection Postman `postman/AutoLoc.postman_collection.json` enrichie du dossier `Affectations` : **84 requêtes / 127 assertions réussies** (Newman).
- Captures réelles Swagger UI (après `Try it out` → `Execute`) dans le dossier de remise :
  - `1_Affectation_Maintenance_Vehicule.png` : réponse 200 du DTO + codes 200/400/404.
  - `2_Affectation_Vehicule_Equipement.png` : réponse 200 du DTO + codes 200/400/404.
  - `3_Validation_DTO_400.png` : réponse 400 avec `fieldErrors` issus de `@NotNull`/`@Positive`.

## D. Questions de compréhension

1. **Pourquoi retourner un DTO plutôt que l'entité JPA ?**
   Un DTO découpe le contrat HTTP du modèle de persistance : il évite d'exposer les champs internes et les proxies LAZY (`ByteBuddyInterceptor`), supprime les risques de cycle sur les associations bidirectionnelles et permet de renvoyer exactement les données utiles au client (`immatriculation`, `libelle`).

2. **À quoi sert `@Valid` sur `@RequestBody`, et que se passe-t-il si une contrainte échoue ?**
   `@Valid` déclenche la validation Bean Validation sur le DTO désérialisé avant l'entrée dans la méthode du contrôleur. Si une contrainte (`@NotNull`, `@Positive`) est violée, Spring lève `MethodArgumentNotValidException` ; `GlobalExceptionHandler` renvoie un **400 Bad Request** contenant `fieldErrors` par champ, sans jamais appeler le service ni la base.

3. **Pourquoi combiner `@NotNull` et `@Positive` sur un `Long` ?**
   `@NotNull` rejette `null` ou un identifiant absent du JSON ; `@Positive` rejette `0` et les nombres négatifs, qui ne peuvent pas être des clés primaires auto-incrémentées. Sur un type primitif `long`, `0` passerait par défaut sans `@Positive`, et `@NotNull` n'aurait pas de sens.

4. **Comment l'affectation sans doublon est-elle assurée pour les équipements ?**
   `Vehicule.equipements` est une `Set<Equipement>` (table de jointure `vehicule_equipement`) : le service vérifie `contains(equipement)` avant d'ajouter, et la contrainte de clé primaire composite de la table de jointure empêche doublon et concurrence au niveau SQL. Un second appel renvoie donc le même 200 sans créer de ligne supplémentaire.
