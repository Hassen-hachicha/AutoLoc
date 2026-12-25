package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping
    @Operation(summary = "Lister les reservations")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des reservations")
    })
    public List<Reservation> findAll() {
        return reservationService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservation trouvé"),
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    })
    public Reservation findById(@Parameter(description = "Identifiant du reservation") @PathVariable Long id) {
        return reservationService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Reservation créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservation mis à jour"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    })
    public Reservation update(@Parameter(description = "Identifiant du reservation") @PathVariable Long id,
                        @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un reservation")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Reservation supprimé"),
            @ApiResponse(responseCode = "404", description = "Reservation introuvable")
    })
    public void deleteById(@Parameter(description = "Identifiant du reservation") @PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
