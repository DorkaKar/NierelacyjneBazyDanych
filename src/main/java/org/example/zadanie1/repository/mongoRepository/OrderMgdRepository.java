package org.example.zadanie1.repository.mongoRepository;

import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.FindOneAndUpdateOptions;
import com.mongodb.client.model.ReturnDocument;
import org.example.zadanie1.mongoDB.ClientMGD;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.mongoDB.ProductMGD;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.or;
import static com.mongodb.client.model.Filters.*;
import static com.mongodb.client.model.Updates.*;

import org.bson.conversions.Bson;

import java.util.*;

public class OrderMgdRepository extends AbstractMongoRepository<OrderMGD> {

    private final MongoCollection<OrderMGD> orders = getMongoDatabase().getCollection("orders", OrderMGD.class);
    private final MongoCollection<ClientMGD> clients = getMongoDatabase()
            .getCollection("clients", ClientMGD.class);
    private final MongoCollection<ProductMGD> products = getMongoDatabase().getCollection("products", ProductMGD.class);

    @Override
    public boolean create(OrderMGD obj) {
        try (ClientSession session = getMongoClient().startSession()) {
            session.startTransaction();
            ClientMGD client = clients.find(session, eq("id", obj.getClient().getId())).first();
            if (client == null) {
                session.abortTransaction();
                throw new Exception("Client with ID " + obj.getClient().getId() + " does not exist");
            }
            for (ProductMGD orderedProduct : obj.getProducts()) {
                Bson filter = and(
                        eq("id", orderedProduct.getId()),
                        gt("quantity", 0),
                        eq("available", 1)
                );
                ProductMGD updatedProduct = products.findOneAndUpdate(
                        session,
                        filter,
                        inc("quantity", -1),
                        new FindOneAndUpdateOptions().returnDocument(ReturnDocument.AFTER)
                );
                if (updatedProduct == null) {
                    session.abortTransaction();
                    throw new Exception("Produkt ID=" + orderedProduct.getId() + " nieistnieje w bazie danych");
                }
            }
            orders.insertOne(session, obj);
            for (ProductMGD orderedProduct : obj.getProducts()) {
                if (orderedProduct.getQuantity() == 0) {
                    products.updateOne(
                            session,
                            eq("id", orderedProduct.getId()),
                            set("available", 0)
                    );
                }
            }
            session.commitTransaction();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public OrderMGD read(long id) {

        try {
            return orders.find(eq("id", id)).first();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean update(OrderMGD obj) {
        try (ClientSession session = getMongoClient().startSession()) {
            session.startTransaction();
            OrderMGD existingOrder = orders.find(session, eq("id", obj.getId())).first();
            if (existingOrder == null) {
                session.abortTransaction();
                throw new Exception("Order with ID " + obj.getId() + " does not exist");
            }

            List<ProductMGD> objectsProducts = obj.getProducts();
            List<ProductMGD> existingProducts = existingOrder.getProducts();

            if (!areProductListsEqual(existingProducts, objectsProducts)) {
                session.abortTransaction();
                throw new Exception("You cannot change ordered products after completing an order");
            }
            orders.replaceOne(eq("id", obj.getId()), obj);
            session.commitTransaction();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try {
            orders.deleteOne(eq("id", id));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<OrderMGD> findAll() {
        try {
            return orders.find().into(new ArrayList<>());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void close() throws Exception {
        super.close();
    }

    private boolean areProductListsEqual(List<ProductMGD> list1, List<ProductMGD> list2) {
        if (list1 == null && list2 == null) return true;
        if (list1 == null || list2 == null) return false;
        if (list1.size() != list2.size()) return false;

        list1.sort(Comparator.comparingLong(ProductMGD::getId));
        list2.sort(Comparator.comparingLong(ProductMGD::getId));

        for (int i = 0; i < list1.size(); i++) {
            ProductMGD p1 = list1.get(i);
            ProductMGD p2 = list2.get(i);
            if (p1.getId() != p2.getId()) {
                return false;
            }
        }
        return true;
    }
}