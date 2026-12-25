package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Réponse de l'affectation d'une maintenance à un véhicule")
public class MaintenanceAffecteeDTO {

    @Schema(description = "Identifiant de la maintenance", example = "2")
    private Long idMaintenance;

    @Schema(description = "Identifiant du véhicule affecté", example = "7")
    private Long idVehicule;

    @Schema(description = "Immatriculation du véhicule affecté", example = "7ID-8631M0669")
    private String immatriculation;
}
