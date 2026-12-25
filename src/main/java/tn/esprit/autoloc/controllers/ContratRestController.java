package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.services.IContratService;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@AllArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats AutoLoc")
public class ContratRestController {

    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Récupérer tous les contrats")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Contrat>> getAll() {
        return ResponseEntity.ok(contratService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Contrat par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    public ResponseEntity<Contrat> getById(@PathVariable Long id) {
        return ResponseEntity.ok(contratService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Contrat> add(@RequestBody Contrat entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    public ResponseEntity<Contrat> update(@PathVariable Long id, @RequestBody Contrat entity) {
        entity.setIdContrat(id);
        return ResponseEntity.ok(contratService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat supprimé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable"),
            @ApiResponse(responseCode = "409", description = "Contrat référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contratService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
