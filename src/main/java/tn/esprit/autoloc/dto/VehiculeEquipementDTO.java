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
@Schema(description = "Réponse de l'affectation d'un équipement à un véhicule")
public class VehiculeEquipementDTO {

    @Schema(description = "Identifiant du véhicule", example = "9")
    private Long idVehicule;

    @Schema(description = "Identifiant de l'équipement", example = "2")
    private Long idEquipement;

    @Schema(description = "Immatriculation du véhicule", example = "7ID-10610A0669")
    private String immatriculation;

    @Schema(description = "Libellé de l'équipement", example = "GPS atelier 5")
    private String libelle;
}
