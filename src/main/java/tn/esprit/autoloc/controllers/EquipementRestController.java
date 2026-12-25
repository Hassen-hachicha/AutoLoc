package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.services.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@AllArgsConstructor
@Tag(name = "Équipements", description = "Gestion des équipements AutoLoc")
public class EquipementRestController {

    private final IEquipementService equipementService;

    @GetMapping
    @Operation(summary = "Récupérer tous les équipements")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Equipement>> getAll() {
        return ResponseEntity.ok(equipementService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Equipement par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipement trouvé"),
            @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    })
    public ResponseEntity<Equipement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(equipementService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Equipement")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Equipement créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Equipement> add(@RequestBody Equipement entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipementService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Equipement")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipement mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    })
    public ResponseEntity<Equipement> update(@PathVariable Long id, @RequestBody Equipement entity) {
        entity.setIdEquipement(id);
        return ResponseEntity.ok(equipementService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Equipement")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Equipement supprimé"),
            @ApiResponse(responseCode = "404", description = "Equipement introuvable"),
            @ApiResponse(responseCode = "409", description = "Equipement référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        equipementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
