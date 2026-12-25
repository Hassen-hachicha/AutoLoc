package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.services.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@AllArgsConstructor
@Tag(name = "Employés", description = "Gestion des employés AutoLoc")
public class EmployeRestController {

    private final IEmployeService employeService;

    @GetMapping
    @Operation(summary = "Récupérer tous les employés")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Employe>> getAll() {
        return ResponseEntity.ok(employeService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Employe par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employe trouvé"),
            @ApiResponse(responseCode = "404", description = "Employe introuvable")
    })
    public ResponseEntity<Employe> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Employe")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Employe créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Employe> add(@RequestBody Employe entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Employe")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employe mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Employe introuvable")
    })
    public ResponseEntity<Employe> update(@PathVariable Long id, @RequestBody Employe entity) {
        entity.setIdEmploye(id);
        return ResponseEntity.ok(employeService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Employe")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Employe supprimé"),
            @ApiResponse(responseCode = "404", description = "Employe introuvable"),
            @ApiResponse(responseCode = "409", description = "Employe référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
