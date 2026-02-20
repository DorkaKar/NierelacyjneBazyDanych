package org.example.zadanie1.mapper;

import org.example.zadanie1.data.Client;
import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.redis.ClientJson;

public class ClientMapper {
    public static ClientMGD clientToMongo(Client client) {
        return new ClientMGD(client.getId(), client.getName(), client.getSurname());
    }
    public static Client mongoToClient(ClientMGD clientMGD) {
        return new Client(clientMGD.getId(),clientMGD.getName(), clientMGD.getSurname());
    }
    public static ClientJson mongoToRedis(ClientMGD clientMGD) {
        return new ClientJson(clientMGD.getId(), clientMGD.getName(), clientMGD.getSurname());
    }
    public static ClientMGD redisToMongo(ClientJson clientJson) {
        return new ClientMGD(clientJson.getId(), clientJson.getName(), clientJson.getSurname());
    }
}
