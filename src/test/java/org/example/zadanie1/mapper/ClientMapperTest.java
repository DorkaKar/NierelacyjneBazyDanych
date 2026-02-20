package org.example.zadanie1.mapper;

import org.example.zadanie1.data.Client;
import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.redis.ClientJson;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class ClientMapperTest {
    @Test
    void mongoToClientTest(){
        ClientMGD clientMgd = new ClientMGD(
                1,
                "Jan",
                "Kowalski");
        Client client=ClientMapper.mongoToClient(clientMgd);
        assertNotNull(client);
        assertEquals(1, client.getId());
        assertEquals("Jan", client.getName());
        assertEquals("Kowalski", client.getSurname());
    }

    @Test
    void clientToMongoTest(){
        Client client = new Client(2,"Ala","Kowalska");
        ClientMGD clientMgd = ClientMapper.clientToMongo(client);
        assertNotNull(clientMgd);
        assertEquals(2, clientMgd.getId());
        assertEquals("Ala", clientMgd.getName());
        assertEquals("Kowalska", clientMgd.getSurname());
    }

    @Test
    void mongoToRedisTest(){
        ClientMGD clientMgd = new ClientMGD(1,
                "Jan",
                "Kowalski");
        ClientJson client = ClientMapper.mongoToRedis(clientMgd);
        assertNotNull(client);
        assertEquals(1, client.getId());
        assertEquals("Jan", client.getName());
        assertEquals("Kowalski", client.getSurname());
    }

    @Test
    void redisToMongoTest(){
        ClientJson clientJson = new ClientJson(1, "Jan", "Kowalski");
        ClientMGD client = ClientMapper.redisToMongo(clientJson);
        assertNotNull(client);
        assertEquals(1, client.getId());
        assertEquals("Jan", client.getName());
        assertEquals("Kowalski", client.getSurname());
    }
}
