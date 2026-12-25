package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Reservation;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.ReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    @Transactional
    public Reservation add(Reservation entity) {
        if (entity == null) {
            throw new BadRequestException("Reservation ne peut pas être null");
        }
        entity.setIdReservation(null);
        return reservationRepository.save(entity);
    }

    @Override
    @Transactional
    public Reservation update(Reservation entity) {
        if (entity == null || entity.getIdReservation() == null) {
            throw new BadRequestException("Reservation et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdReservation());
        return reservationRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Reservation getById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        reservationRepository.delete(getById(id));
    }
}
