package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Maintenance;

import java.util.List;

public interface IMaintenanceService {

    Maintenance add(Maintenance entity);

    Maintenance update(Maintenance entity);

    Maintenance getById(Long id);

    List<Maintenance> getAll();

    void delete(Long id);
}
