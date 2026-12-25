package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Paiement;

import java.util.List;

public interface IPaiementService {

    Paiement add(Paiement entity);

    Paiement update(Paiement entity);

    Paiement getById(Long id);

    List<Paiement> getAll();

    void delete(Long id);
}
