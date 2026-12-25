package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Employe;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.EmployeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository employeRepository;

    @Override
    @Transactional
    public Employe add(Employe entity) {
        if (entity == null) {
            throw new BadRequestException("Employe ne peut pas être null");
        }
        entity.setIdEmploye(null);
        return employeRepository.save(entity);
    }

    @Override
    @Transactional
    public Employe update(Employe entity) {
        if (entity == null || entity.getIdEmploye() == null) {
            throw new BadRequestException("Employe et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdEmploye());
        return employeRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Employe getById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employe> getAll() {
        return employeRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        employeRepository.delete(getById(id));
    }
}
