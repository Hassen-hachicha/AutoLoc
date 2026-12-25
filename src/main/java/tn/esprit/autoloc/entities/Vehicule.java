package tn.esprit.autoloc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;

    private String immatriculation;
    private String marque;
    private String modele;

    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;

    private BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    private StatutVehicule statut;

    // Côté propriétaire de la relation ManyToOne Agence <-> Vehicule
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_agence")
    private Agence agence;

    // Côté inverse (mappedBy = "vehicule" dans Maintenance) : composition Vehicule -> Maintenance
    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Maintenance> maintenances = new HashSet<>();

    // Côté propriétaire de la relation ManyToMany Vehicule <-> Equipement (table de jointure)
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "id_vehicule"),
            inverseJoinColumns = @JoinColumn(name = "id_equipement"))
    private Set<Equipement> equipements = new HashSet<>();

    // Côté inverse (mappedBy = "vehicule" dans Reservation) : pas de cascade, la réservation
    // est une entité indépendante qui référence aussi un Client
    @OneToMany(mappedBy = "vehicule", fetch = FetchType.LAZY)
    private Set<Reservation> reservations = new HashSet<>();
}
