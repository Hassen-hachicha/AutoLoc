package tn.esprit.autoloc.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.services.IClientService;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
@Tag(name = "Clients", description = "Gestion des clients AutoLoc")
public class ClientRestController {

    private final IClientService clientService;

    @GetMapping
    @Operation(summary = "Récupérer tous les clients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    })
    public ResponseEntity<List<Client>> getAll() {
        return ResponseEntity.ok(clientService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un Client par identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client trouvé"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    public ResponseEntity<Client> getById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un Client")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Client créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    public ResponseEntity<Client> add(@RequestBody Client entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.add(entity));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un Client")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client mis à jour"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    public ResponseEntity<Client> update(@PathVariable Long id, @RequestBody Client entity) {
        entity.setIdClient(id);
        return ResponseEntity.ok(clientService.update(entity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un Client")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Client supprimé"),
            @ApiResponse(responseCode = "404", description = "Client introuvable"),
            @ApiResponse(responseCode = "409", description = "Client référencé par d'autres données")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    @Operation(summary = "Compter les clients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Nombre de clients retourné avec succès")
    })
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(clientService.count());
    }
}
