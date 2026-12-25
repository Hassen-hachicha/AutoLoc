package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Requête d'affectation d'une maintenance à un véhicule")
public class AffectationMaintenanceRequest {

    @NotNull(message = "L'identifiant de la maintenance est obligatoire")
    @Positive(message = "L'identifiant de la maintenance doit être strictement positif")
    @Schema(description = "Identifiant de la maintenance", example = "2", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long idMaintenance;

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    @Positive(message = "L'identifiant du véhicule doit être strictement positif")
    @Schema(description = "Identifiant du véhicule", example = "7", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long idVehicule;
}
