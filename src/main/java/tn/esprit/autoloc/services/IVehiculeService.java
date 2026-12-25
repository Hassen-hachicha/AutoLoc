package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule add(Vehicule entity);

    Vehicule update(Vehicule entity);

    Vehicule getById(Long id);

    List<Vehicule> getAll();

    void delete(Long id);
}
