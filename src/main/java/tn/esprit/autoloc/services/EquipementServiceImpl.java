package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Equipement;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.EquipementRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final EquipementRepository equipementRepository;

    @Override
    @Transactional
    public Equipement add(Equipement entity) {
        if (entity == null) {
            throw new BadRequestException("Equipement ne peut pas être null");
        }
        entity.setIdEquipement(null);
        return equipementRepository.save(entity);
    }

    @Override
    @Transactional
    public Equipement update(Equipement entity) {
        if (entity == null || entity.getIdEquipement() == null) {
            throw new BadRequestException("Equipement et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdEquipement());
        return equipementRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Equipement getById(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Equipement> getAll() {
        return equipementRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        equipementRepository.delete(getById(id));
    }
}
