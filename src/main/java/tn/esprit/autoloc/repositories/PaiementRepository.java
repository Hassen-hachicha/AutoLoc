package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.entities.ModePaiement;
import tn.esprit.autoloc.entities.Paiement;

import java.math.BigDecimal;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {

    @Query("SELECT COALESCE(SUM(p.montant), 0) FROM Paiement p WHERE p.modePaiement = :mode")
    BigDecimal getTotalPaiementsByMode(@Param("mode") ModePaiement mode);
}
