package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.services.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@AllArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations AutoLoc")
public class ReservationRestController {

    private final IReservationService reservationService;

    @GetMapping
    @Operation(summary = "Récupérer tous les réservations")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(reservationService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Reservation par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservation trouvé"),
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    })
    public ResponseEntity<Reservation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Reservation créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Reservation> add(@RequestBody Reservation entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservation mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    })
    public ResponseEntity<Reservation> update(@PathVariable Long id, @RequestBody Reservation entity) {
        entity.setIdReservation(id);
        return ResponseEntity.ok(reservationService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Reservation supprimé"),
            @ApiResponse(responseCode = "404", description = "Reservation introuvable"),
            @ApiResponse(responseCode = "409", description = "Reservation référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
