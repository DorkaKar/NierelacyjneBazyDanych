package org.example.zadanie1.repository.mongoRepository;

import com.mongodb.client.MongoCollection;
import org.example.zadanie1.mongoDB.ClientMGD;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class ClientMgdRepository extends AbstractMongoRepository<ClientMGD> {

    private final MongoCollection<ClientMGD> clients = getMongoDatabase()
            .getCollection("clients", ClientMGD.class);



    @Override
    public boolean create(ClientMGD obj) {
        try {
            clients.insertOne(obj);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ClientMGD read(long id) {

        try {
            return clients.find(eq("id", id)).first();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    @Override
    public boolean update(ClientMGD obj) {
        try {
            clients.replaceOne(eq("id", obj.getId()), obj);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try {
            clients.deleteOne(eq("id", id));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<ClientMGD> findAll() {
        try {
            return clients.find().into(new ArrayList<>());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void close() throws Exception {
        super.close();
    }
}
