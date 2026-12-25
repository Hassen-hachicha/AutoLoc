package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.entities.Vehicule;

import java.time.LocalDate;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m " +
           "WHERE m.dateDebut <= :date AND (m.dateFin IS NULL OR m.dateFin >= :date)")
    List<Vehicule> findVehiculesInMaintenance(@Param("date") LocalDate date);
}
