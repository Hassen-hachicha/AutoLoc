package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.services.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@AllArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules AutoLoc")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Récupérer tous les véhicules")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Vehicule>> getAll() {
        return ResponseEntity.ok(vehiculeService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Vehicule par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Vehicule introuvable")
    })
    public ResponseEntity<Vehicule> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Vehicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicule créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Vehicule> add(@RequestBody Vehicule entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Vehicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicule mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Vehicule introuvable")
    })
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule entity) {
        entity.setIdVehicule(id);
        return ResponseEntity.ok(vehiculeService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Vehicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Vehicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Vehicule introuvable"),
            @ApiResponse(responseCode = "409", description = "Vehicule référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
