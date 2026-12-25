# Notes Atelier 4 — IoC, DI et couche Service

## A. Modes d'injection comparés

| Critère | Constructeur (`@RequiredArgsConstructor` + champ `final`) | Attribut (`@Autowired` sur le champ) |
|---|---|---|
| Champ `final` possible ? | Oui | Non |
| Dépendance visible dans la signature de la classe ? | Oui (constructeur) | Non (champ caché) |
| Classe utilisable avec `new` hors conteneur sans dépendance `null` ? | Oui, le compilateur impose de fournir la dépendance | Non, le champ reste `null` hors conteneur |
| Signalé par SonarQube for IDE ? | Non | Oui (règle S6813 : préférer l'injection par constructeur) |

**Choix retenu :** injection par constructeur pour tous les services (`@RequiredArgsConstructor` Lombok + champs `final`), dépendances typées par interface.

## B. Services

| Service | Dépendances injectées | Mode | Justification |
|---|---|---|---|
| `AgenceServiceImpl` | `IAgenceRepository` | Constructeur | CRUD agence ; refuse un nom vide à la création/modification. |
| `ClientServiceImpl` | `IClientRepository` | Constructeur | CRUD client ; refuse nom/e-mail vides. |
| `ContratServiceImpl` | `IContratRepository` | Constructeur | CRUD contrat ; refuse montant négatif ; `update` recharge puis recopie (sans toucher l'id ni les paiements) ; suppression par cascade des paiements. |
| `EmployeServiceImpl` | `IEmployeRepository` | Constructeur | CRUD employé ; refuse nom/prénom vides. |
| `EquipementServiceImpl` | `IEquipementRepository` | Constructeur | CRUD équipement ; refuse un libellé vide. |
| `MaintenanceServiceImpl` | `IMaintenanceRepository` | Constructeur | CRUD maintenance ; refuse une date de fin antérieure à la date de début. |
| `PaiementServiceImpl` | `IPaiementRepository` | Constructeur | Lecture seule (`findById`, `findAll`) : la création/modification/suppression passe par le Contrat. |
| `ReservationServiceImpl` | `IReservationRepository` | Constructeur | CRUD réservation ; refuse une date de fin antérieure à la date de début. |
| `VehiculeServiceImpl` | `IVehiculeRepository` | Constructeur | CRUD véhicule ; refuse un tarif journalier négatif. |

## C. Messages d'erreur (étape 3)

### Message 1 — `NoSuchBeanDefinitionException` (`IContratService` introuvable)
- **Exception / cause** : le conteneur ne trouve aucun bean de type `IContratService` à injecter dans `ContratController`.
- **Causes probables côté `ContratServiceImpl`** : (1) l'annotation `@Service` est absente (la classe n'est pas détectée par le scan) ; (2) la classe est placée hors du package racine scanné `tn.esprit.autoloc`.
- **Correction** : ajouter `@Service` sur `ContratServiceImpl` et vérifier qu'elle est bien dans `tn.esprit.autoloc.service`.

### Message 2 — `NoUniqueBeanDefinitionException` (2 beans : `emailNotificateur`, `smsNotificateur`)
- **Cause** : deux beans implémentent le même type demandé par `NotificationController`, Spring ne sait pas lequel choisir.
- **Correction 1** : marquer l'implémentation par défaut avec `@Primary` (annotation placée **sur la classe** bean, ex. `EmailNotificateur`).
- **Correction 2** : qualifier l'injection avec `@Qualifier("smsNotificateur")` (annotation placée **sur le paramètre du constructeur** / point d'injection).

### Message 3 — Dépendance circulaire (`clientServiceImpl` ↔ `reservationServiceImpl`)
- **Cause** : les deux services s'injectent mutuellement ; avec l'injection par constructeur, Spring doit créer A avant B et B avant A, ce qui est impossible.
- **Pourquoi l'injection par constructeur ne la contourne pas** : le constructeur exige la dépendance au moment de l'instanciation, donc aucun des deux beans ne peut être créé partiellement.
- **Piste de conception** : casser le cycle en extrayant la responsabilité commune dans un troisième service/composant, ou faire dépendre un service du repository de l'autre côté plutôt que de l'autre service.

## D. Anomalies SonarQube for IDE (relevées/corrigées)

| Règle | Constat | Correction apportée |
|---|---|---|
| S6813 — Field dependency injection | Injection par attribut `@Autowired` sur un champ de repository (dépendance cachée, champ non `final`). | Remplacement par injection par constructeur avec `@RequiredArgsConstructor` + champ `private final` typé par l'interface. |
| S112 — Generic exceptions should not be thrown | Levée d'une `RuntimeException` générique pour signaler une ressource absente. | Introduction de `ResourceNotFoundException` (exception métier) avec message explicite `ressource + " introuvable avec l'identifiant " + id`. |
| S1068 / imports inutiles / code mort | Imports inutiles détectés lors du nettoyage des services. | Suppression des imports inutiles et conservation d'un service sans état (aucun attribut modifiable). |

## E. Questions de compréhension

1. **Où est le `new` de `ContratServiceImpl` et qui l'exécute ?**  
   Il n'y a aucun `new ContratServiceImpl(...)` dans le code applicatif. C'est le conteneur Spring IoC qui instancie la classe (détectée via `@Service`) lors du démarrage.

2. **Pourquoi un contrôleur dépendra-t-il de `IContratService` et non de `ContratServiceImpl` ?**  
   Pour dépendre d'une abstraction (faible couplage) : le contrôleur n'a pas besoin de connaître l'implémentation. On peut remplacer l'implémentation ou la mocker en test sans modifier le contrôleur.

3. **Pourquoi un service singleton doit-il rester sans état ? Donner un exemple de bug.**  
   Un singleton est partagé par tous les threads/requêtes. S'il stocke un état mutable (ex. un champ `contratCourant`), deux requêtes concurrentes se l'écrasent mutuellement : la requête B pourrait lire/modifier le contrat de la requête A, provoquant des données incohérentes.

4. **Pourquoi `update` charge-t-il l'entité existante avant d'appeler `save` au lieu de lui passer directement l'objet reçu ?**  
   Charger l'existant puis recopier les champs modifiables évite d'écraser des colonnes non fournies avec `null` et évite, avec `orphanRemoval`, de vider/supprimer par erreur des collections liées (ex. les paiements du contrat). On ne touche ni à l'identifiant ni aux associations gérées.

5. **Différence entre `@Component` et `@Bean` ? Entre `@Primary` et `@Qualifier` ? Pourquoi `IPaiementService` n'expose-t-il ni création, ni modification, ni suppression ?**  
   - `@Component` déclare un bean détecté automatiquement par le scan sur une classe qu'on possède. `@Bean` déclare un bean explicitement via une méthode `@Configuration`, utile pour des classes tierces/JDK ou une construction personnalisée.
   - `@Primary` marque un bean comme candidat par défaut quand plusieurs beans du même type existent. `@Qualifier` sélectionne explicitement un bean par nom au point d'injection.
   - `IPaiementService` est en lecture seule car les paiements sont rattachés au contrat (composition/cascade) : leur création/modification/suppression doit passer par le `Contrat` pour garantir la cohérence.
