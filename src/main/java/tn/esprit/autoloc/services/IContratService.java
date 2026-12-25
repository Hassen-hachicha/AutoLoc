package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Contrat;

import java.util.List;

public interface IContratService {

    Contrat add(Contrat entity);

    Contrat update(Contrat entity);

    Contrat getById(Long id);

    List<Contrat> getAll();

    void delete(Long id);
}
