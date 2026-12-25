package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.ModePaiement;
import tn.esprit.autoloc.domain.Paiement;

import java.math.BigDecimal;

public interface IPaiementRepository extends JpaRepository<Paiement, Long> {

    @Query("SELECT COALESCE(SUM(p.montant), 0) FROM Paiement p WHERE p.modePaiement = :mode")
    BigDecimal getTotalPaiementsByMode(@Param("mode") ModePaiement mode);
}
