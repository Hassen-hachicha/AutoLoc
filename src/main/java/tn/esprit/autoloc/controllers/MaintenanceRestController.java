package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.services.IMaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
@AllArgsConstructor
@Tag(name = "Maintenances", description = "Gestion des maintenances AutoLoc")
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;

    @GetMapping
    @Operation(summary = "Récupérer tous les maintenances")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Maintenance>> getAll() {
        return ResponseEntity.ok(maintenanceService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Maintenance par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance trouvé"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    public ResponseEntity<Maintenance> getById(@PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Maintenance créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Maintenance> add(@RequestBody Maintenance entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(maintenanceService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    public ResponseEntity<Maintenance> update(@PathVariable Long id, @RequestBody Maintenance entity) {
        entity.setIdMaintenance(id);
        return ResponseEntity.ok(maintenanceService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Maintenance")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Maintenance supprimé"),
            @ApiResponse(responseCode = "404", description = "Maintenance introuvable"),
            @ApiResponse(responseCode = "409", description = "Maintenance référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        maintenanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
