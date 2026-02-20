package org.example.zadanie1.managers;

import org.example.zadanie1.data.Client;
import org.example.zadanie1.mapper.ClientMapper;
import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.repository.mongoRepository.ClientMgdRepository;

import java.util.ArrayList;
import java.util.List;

public class ClientManager implements AutoCloseable {
    private final ClientMgdRepository clientRepository;

    public ClientManager() {
        this.clientRepository = new ClientMgdRepository();
    }

    public boolean addClient(Client client) {
        return clientRepository.create(ClientMapper.clientToMongo(client));
    }
    public boolean addClientMGD(ClientMGD clientMGD) {
        return clientRepository.create(clientMGD);
    }

    public boolean updateClient(Client client) {
        return clientRepository.update(ClientMapper.clientToMongo(client));
    }
    public boolean removeClient(Client client) {
        return clientRepository.delete(client.getId());
    }
    public boolean removeClient(long id) {
        return clientRepository.delete(id);
    }

    public Client findClient(long id) {
        return ClientMapper.mongoToClient(clientRepository.read(id));
    }

    public List<Client> findAllClients() {
        List<Client> clients = new ArrayList<>();
        for (ClientMGD clientMGD : clientRepository.findAll()) {
            clients.add(ClientMapper.mongoToClient(clientMGD));
        }
        return clients;
    }
    @Override
    public void close() throws Exception {
        clientRepository.close();
    }
}
