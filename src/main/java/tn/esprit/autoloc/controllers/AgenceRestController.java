package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@AllArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences AutoLoc")
public class AgenceRestController {

    private final IAgenceService agenceService;

    @GetMapping
    @Operation(summary = "Récupérer tous les agences")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Agence>> getAll() {
        return ResponseEntity.ok(agenceService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Agence par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvé"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    public ResponseEntity<Agence> getById(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Agence> add(@RequestBody Agence entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    public ResponseEntity<Agence> update(@PathVariable Long id, @RequestBody Agence entity) {
        entity.setIdAgence(id);
        return ResponseEntity.ok(agenceService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Agence")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprimé"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "409", description = "Agence référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agenceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
