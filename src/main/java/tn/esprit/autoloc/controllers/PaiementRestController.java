package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.services.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@AllArgsConstructor
@Tag(name = "Paiements", description = "Gestion des paiements AutoLoc")
public class PaiementRestController {

    private final IPaiementService paiementService;

    @GetMapping
    @Operation(summary = "Récupérer tous les paiements")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Paiement>> getAll() {
        return ResponseEntity.ok(paiementService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Paiement par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement trouvé"),
            @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    })
    public ResponseEntity<Paiement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Paiement")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Paiement créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Paiement> add(@RequestBody Paiement entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paiementService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Paiement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    })
    public ResponseEntity<Paiement> update(@PathVariable Long id, @RequestBody Paiement entity) {
        entity.setIdPaiement(id);
        return ResponseEntity.ok(paiementService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Paiement")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Paiement supprimé"),
            @ApiResponse(responseCode = "404", description = "Paiement introuvable"),
            @ApiResponse(responseCode = "409", description = "Paiement référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        paiementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
