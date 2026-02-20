package org.example.zadanie1.repository.mongo;

import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.repository.mongoRepository.ClientMgdRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClientRepositoryTest {
    ClientMgdRepository clientRepository = new ClientMgdRepository();

    @BeforeEach
    public void before() {
        clientRepository.getMongoDatabase().getCollection("clients").drop();
    }

    @AfterEach
    public void after() throws Exception {
        clientRepository.close();
    }

    @Test
    public void addClient() {
        ClientMGD client = new ClientMGD(1L, "Adam", "Kowalski");
        Assertions.assertTrue(clientRepository.create(client));
        Assertions.assertEquals(1, clientRepository.read(1).getId());
        Assertions.assertEquals(1, clientRepository.findAll().size());
    }

    @Test
    public void updateClient() {
        ClientMGD client = new ClientMGD(1L, "Adam", "Kowalski");
        Assertions.assertTrue(clientRepository.create(client));
        ClientMGD updatedClient = new ClientMGD(1L, "Adam", "Lewy");
        Assertions.assertTrue(clientRepository.update(updatedClient));
        Assertions.assertEquals(1, clientRepository.findAll().size());
        Assertions.assertEquals("Lewy", clientRepository.read(1L).getSurname());
    }

    @Test
    public void deleteClient() {
        ClientMGD client = new ClientMGD(1L, "Adam", "Kowalski");
        Assertions.assertTrue(clientRepository.create(client));
        Assertions.assertTrue(clientRepository.delete(client.getId()));
    }



}
