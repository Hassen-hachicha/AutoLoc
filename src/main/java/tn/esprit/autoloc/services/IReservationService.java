package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation add(Reservation entity);

    Reservation update(Reservation entity);

    Reservation getById(Long id);

    List<Reservation> getAll();

    void delete(Long id);
}
