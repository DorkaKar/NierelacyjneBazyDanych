package org.example.zadanie1.repository.mongoRepository;

import com.mongodb.client.MongoCollection;
import org.example.zadanie1.mongoDB.ProductMGD;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class ProductMgdRepository extends AbstractMongoRepository<ProductMGD> {

    private final MongoCollection<ProductMGD> products = getMongoDatabase().getCollection("products", ProductMGD.class);


    @Override
    public boolean create(ProductMGD obj) {
        try {
            products.insertOne(obj);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ProductMGD read(long id) {
        try {
            return products.find(eq("id", id)).first();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean update(ProductMGD obj) {
        try {
            products.replaceOne(eq("id", obj.getId()), obj);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try {
            products.deleteOne(eq("id", id));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<ProductMGD> findAll() {
        try {
            return products.find().into(new ArrayList<>());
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
