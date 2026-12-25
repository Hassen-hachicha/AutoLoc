package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.AgenceRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    @Transactional
    public Agence add(Agence entity) {
        if (entity == null) {
            throw new BadRequestException("Agence ne peut pas être null");
        }
        entity.setIdAgence(null);
        return agenceRepository.save(entity);
    }

    @Override
    @Transactional
    public Agence update(Agence entity) {
        if (entity == null || entity.getIdAgence() == null) {
            throw new BadRequestException("Agence et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdAgence());
        return agenceRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Agence getById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Agence> getAll() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        agenceRepository.delete(getById(id));
    }
}
