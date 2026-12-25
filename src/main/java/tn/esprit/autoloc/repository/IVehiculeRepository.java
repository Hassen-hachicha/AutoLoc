package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.time.LocalDate;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m " +
           "WHERE m.dateDebut <= :date AND (m.dateFin IS NULL OR m.dateFin >= :date)")
    List<Vehicule> findVehiculesInMaintenance(@Param("date") LocalDate date);
}
