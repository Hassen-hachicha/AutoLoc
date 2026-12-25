package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Maintenance;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.MaintenanceRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    @Transactional
    public Maintenance add(Maintenance entity) {
        if (entity == null) {
            throw new BadRequestException("Maintenance ne peut pas être null");
        }
        entity.setIdMaintenance(null);
        return maintenanceRepository.save(entity);
    }

    @Override
    @Transactional
    public Maintenance update(Maintenance entity) {
        if (entity == null || entity.getIdMaintenance() == null) {
            throw new BadRequestException("Maintenance et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdMaintenance());
        return maintenanceRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Maintenance getById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Maintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        maintenanceRepository.delete(getById(id));
    }
}
