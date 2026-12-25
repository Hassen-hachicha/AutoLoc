package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Contrat;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.ContratRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final ContratRepository contratRepository;

    @Override
    @Transactional
    public Contrat add(Contrat entity) {
        if (entity == null) {
            throw new BadRequestException("Contrat ne peut pas être null");
        }
        entity.setIdContrat(null);
        return contratRepository.save(entity);
    }

    @Override
    @Transactional
    public Contrat update(Contrat entity) {
        if (entity == null || entity.getIdContrat() == null) {
            throw new BadRequestException("Contrat et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdContrat());
        return contratRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat getById(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> getAll() {
        return contratRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        contratRepository.delete(getById(id));
    }
}
