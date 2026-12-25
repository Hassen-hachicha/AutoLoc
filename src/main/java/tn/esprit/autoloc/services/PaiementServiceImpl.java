package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Paiement;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.PaiementRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final PaiementRepository paiementRepository;

    @Override
    @Transactional
    public Paiement add(Paiement entity) {
        if (entity == null) {
            throw new BadRequestException("Paiement ne peut pas être null");
        }
        entity.setIdPaiement(null);
        return paiementRepository.save(entity);
    }

    @Override
    @Transactional
    public Paiement update(Paiement entity) {
        if (entity == null || entity.getIdPaiement() == null) {
            throw new BadRequestException("Paiement et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdPaiement());
        return paiementRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Paiement getById(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> getAll() {
        return paiementRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paiementRepository.delete(getById(id));
    }
}
