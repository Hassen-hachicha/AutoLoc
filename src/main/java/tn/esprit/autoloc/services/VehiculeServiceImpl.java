package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.VehiculeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;

    @Override
    @Transactional
    public Vehicule add(Vehicule entity) {
        if (entity == null) {
            throw new BadRequestException("Vehicule ne peut pas être null");
        }
        entity.setIdVehicule(null);
        return vehiculeRepository.save(entity);
    }

    @Override
    @Transactional
    public Vehicule update(Vehicule entity) {
        if (entity == null || entity.getIdVehicule() == null) {
            throw new BadRequestException("Vehicule et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdVehicule());
        return vehiculeRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicule getById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        vehiculeRepository.delete(getById(id));
    }
}
