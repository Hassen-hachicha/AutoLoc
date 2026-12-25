package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Agence;

import java.util.List;

public interface IAgenceService {

    Agence add(Agence entity);

    Agence update(Agence entity);

    Agence getById(Long id);

    List<Agence> getAll();

    void delete(Long id);
}
