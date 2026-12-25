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
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
@Tag(name = "Equipement", description = "CRUD Equipement")
public class EquipementRestController {

    private final IEquipementService equipementService;

    @GetMapping
    @Operation(summary = "Lister les equipements")
    public ResponseEntity<List<Equipement>> getAll() {
        return ResponseEntity.ok(equipementService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un equipement par id")
    public ResponseEntity<Equipement> getById(@PathVariable Long id) {
        return ResponseEntity.ok(equipementService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un equipement")
    public ResponseEntity<Equipement> add(@RequestBody Equipement entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipementService.create(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un equipement")
    public ResponseEntity<Equipement> update(@PathVariable Long id, @RequestBody Equipement entity) {
        return ResponseEntity.ok(equipementService.update(id, entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un equipement")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        equipementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
