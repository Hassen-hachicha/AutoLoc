package tn.esprit.autoloc;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tn.esprit.autoloc.entities.CategorieVehicule;
import tn.esprit.autoloc.entities.StatutVehicule;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.repositories.VehiculeRepository;

import java.math.BigDecimal;

@SpringBootApplication
public class AutolocApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutolocApplication.class, args);
    }

    // Facultatif (Atelier 1 - "Pour aller plus loin") : insertion de 3 véhicules de démonstration
    @Bean
    CommandLineRunner initVehicules(VehiculeRepository vehiculeRepository) {
        return args -> {
            if (vehiculeRepository.count() == 0) {
                Vehicule v1 = new Vehicule();
                v1.setImmatriculation("1001TUN208");
                v1.setMarque("Toyota");
                v1.setModele("Yaris");
                v1.setCategorie(CategorieVehicule.CITADINE);
                v1.setTarifJournalier(new BigDecimal("180.00"));
                v1.setStatut(StatutVehicule.DISPONIBLE);

                Vehicule v2 = new Vehicule();
                v2.setImmatriculation("9998TUN231");
                v2.setMarque("Peugeot");
                v2.setModele("208");
                v2.setCategorie(CategorieVehicule.BERLINE);
                v2.setTarifJournalier(new BigDecimal("181.00"));
                v2.setStatut(StatutVehicule.DISPONIBLE);

                Vehicule v3 = new Vehicule();
                v3.setImmatriculation("2365TUN196");
                v3.setMarque("Hyundai");
                v3.setModele("Tucson");
                v3.setCategorie(CategorieVehicule.SUV);
                v3.setTarifJournalier(new BigDecimal("182.00"));
                v3.setStatut(StatutVehicule.MAINTENANCE);

                vehiculeRepository.save(v1);
                vehiculeRepository.save(v2);
                vehiculeRepository.save(v3);
            }
        };
    }
}
