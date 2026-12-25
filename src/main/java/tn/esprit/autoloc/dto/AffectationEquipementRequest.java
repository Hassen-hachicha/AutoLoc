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
@Schema(description = "Requête d'affectation d'un équipement à un véhicule")
public class AffectationEquipementRequest {

    @NotNull(message = "L'identifiant du véhicule est obligatoire")
    @Positive(message = "L'identifiant du véhicule doit être strictement positif")
    @Schema(description = "Identifiant du véhicule", example = "9", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long idVehicule;

    @NotNull(message = "L'identifiant de l'équipement est obligatoire")
    @Positive(message = "L'identifiant de l'équipement doit être strictement positif")
    @Schema(description = "Identifiant de l'équipement", example = "2", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long idEquipement;
}
