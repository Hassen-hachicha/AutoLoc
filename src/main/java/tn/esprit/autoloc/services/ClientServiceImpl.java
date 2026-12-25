package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repositories.ClientRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final ClientRepository clientRepository;

    @Override
    @Transactional
    public Client add(Client entity) {
        if (entity == null) {
            throw new BadRequestException("Client ne peut pas être null");
        }
        entity.setIdClient(null);
        return clientRepository.save(entity);
    }

    @Override
    @Transactional
    public Client update(Client entity) {
        if (entity == null || entity.getIdClient() == null) {
            throw new BadRequestException("Client et son identifiant sont obligatoires pour la mise à jour");
        }
        getById(entity.getIdClient());
        return clientRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Client getById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'id : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        clientRepository.delete(getById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return clientRepository.count();
    }
}
