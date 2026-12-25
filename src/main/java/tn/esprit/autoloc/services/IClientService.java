package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Client;

import java.util.List;

public interface IClientService {

    Client add(Client entity);

    Client update(Client entity);

    Client getById(Long id);

    List<Client> getAll();

    void delete(Long id);

    long count();
}
