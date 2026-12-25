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
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
@Tag(name = "Reservation", description = "CRUD Reservation")
public class ReservationRestController {

    private final IReservationService reservationService;

    @GetMapping
    @Operation(summary = "Lister les reservations")
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un reservation par id")
    public ResponseEntity<Reservation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un reservation")
    public ResponseEntity<Reservation> add(@RequestBody Reservation entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un reservation")
    public ResponseEntity<Reservation> update(@PathVariable Long id, @RequestBody Reservation entity) {
        return ResponseEntity.ok(reservationService.update(id, entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un reservation")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
