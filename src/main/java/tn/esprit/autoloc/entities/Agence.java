package tn.esprit.autoloc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    private String nom;
    private String ville;
    private String adresse;
    private String telephone;

    // Côté inverse (mappedBy = "agence" dans Employe) : composition Agence -> Employe
    @OneToMany(mappedBy = "agence", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Employe> employes = new HashSet<>();

    // Côté inverse (mappedBy = "agence" dans Vehicule) : pas d'orphanRemoval pour ne pas supprimer
    // un véhicule (et ses réservations) par simple retrait de l'agence
    @OneToMany(mappedBy = "agence", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    private Set<Vehicule> vehicules = new HashSet<>();
}
