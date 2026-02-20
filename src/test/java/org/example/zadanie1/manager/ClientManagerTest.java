package org.example.zadanie1.manager;

import org.example.zadanie1.data.Client;
import org.example.zadanie1.managers.ClientManager;
import org.example.zadanie1.repository.mongoRepository.ClientMgdRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClientManagerTest {
    private ClientManager manager;

    @BeforeEach
    public void setUp() {
        new ClientMgdRepository().getMongoDatabase().getCollection("clients").drop();
        manager = new ClientManager();
    }

    @AfterEach
    public void tearDown() throws Exception {
        if (manager != null) {
            manager.close();
        }
    }

    @Test
    public void testAddClient() {
        Client client = new Client(1L, "Adam", "Kowalski");
        assertTrue(manager.addClient(client));
        Client found = manager.findClient(1L);
        assertNotNull(found);
        assertEquals(1L, found.getId());
        assertEquals("Adam", found.getName());
        assertEquals("Kowalski", found.getSurname());
        assertEquals(1, manager.findAllClients().size());
    }

    @Test
    public void testUpdateClient() {
        Client client = new Client(2L, "Jan", "Nowak");
        assertTrue(manager.addClient(client));

        Client updated = new Client(2L, "Jan", "Kowalski");
        assertTrue(manager.updateClient(updated));

        Client found = manager.findClient(2L);
        assertNotNull(found);
        assertEquals(2L, found.getId());
        assertEquals("Jan", found.getName());
        assertEquals("Kowalski", found.getSurname());
        assertEquals(1, manager.findAllClients().size());
    }

    @Test
    public void testDeleteByClientObjectClient() {
        Client client = new Client(3L, "Marek", "Grabowski");
        assertTrue(manager.addClient(client));
        assertTrue(manager.removeClient(client));
        assertEquals(0, manager.findAllClients().size());
    }

    @Test
    public void testDeleteByIdClient() {
        Client client = new Client(4L, "Ewa", "Zielińska");
        assertTrue(manager.addClient(client));
        assertTrue(manager.removeClient(4L));
        assertEquals(0, manager.findAllClients().size());
    }
    @Test
    public void testFindClient() {
        Client client = new Client(4L, "Ewa", "Zielińska");
        assertTrue(manager.addClient(client));
        assertEquals(1, manager.findAllClients().size());
        assertEquals(4L, manager.findClient(4L).getId());
    }
}
