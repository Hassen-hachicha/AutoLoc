package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Equipement;

import java.util.List;

public interface IEquipementService {

    Equipement add(Equipement entity);

    Equipement update(Equipement entity);

    Equipement getById(Long id);

    List<Equipement> getAll();

    void delete(Long id);
}
