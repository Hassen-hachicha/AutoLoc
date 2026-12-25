package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Employe;

import java.util.List;

public interface IEmployeService {

    Employe add(Employe entity);

    Employe update(Employe entity);

    Employe getById(Long id);

    List<Employe> getAll();

    void delete(Long id);
}
