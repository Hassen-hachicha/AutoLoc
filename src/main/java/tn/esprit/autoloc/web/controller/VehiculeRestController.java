package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicule", description = "CRUD Vehicule")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister les vehicules")
    public ResponseEntity<List<Vehicule>> getAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un vehicule par id")
    public ResponseEntity<Vehicule> getById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un vehicule")
    public ResponseEntity<Vehicule> add(@RequestBody Vehicule entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un vehicule")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule entity) {
        return ResponseEntity.ok(vehiculeService.update(id, entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un vehicule")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
