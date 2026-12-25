package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Client;

import java.util.List;

public interface IClientRepository extends JpaRepository<Client, Long> {

    @Query("SELECT COUNT(DISTINCT c) FROM Client c JOIN c.reservations r JOIN r.contrat ct WHERE ct.valide = true")
    long countClientsWithValidContract();

    @Query("SELECT c FROM Client c JOIN c.reservations r GROUP BY c HAVING COUNT(r) > :nbReservations")
    List<Client> findClientsWithMoreThanNReservations(@Param("nbReservations") Long nbReservations);
}
