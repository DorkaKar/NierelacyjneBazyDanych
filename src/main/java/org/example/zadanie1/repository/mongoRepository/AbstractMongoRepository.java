package org.example.zadanie1.repository.mongoRepository;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoCredential;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;
import org.example.zadanie1.repository.IRepository;
import org.example.zadanie1.validation.ClientValidation;
import org.example.zadanie1.validation.OrderValidation;
import org.example.zadanie1.validation.ProductValidation;


public abstract class AbstractMongoRepository<T> implements IRepository<T> {

    private ConnectionString connectionString = new ConnectionString(
            "mongodb://localhost:27017,localhost:27018,localhost:27019/?replicaSet=replica_set_single");

    private MongoCredential credential = MongoCredential.createCredential(
            "admin", "admin", "adminpassword".toCharArray());

    private CodecRegistry pojoCodecRegistry  = CodecRegistries.fromProviders(
            PojoCodecProvider.builder().automatic(true).build());
    private CodecRegistry codecRegistry = CodecRegistries.fromRegistries(MongoClientSettings.getDefaultCodecRegistry(),pojoCodecRegistry);

    private MongoClientSettings settings = MongoClientSettings.builder()
            .credential(credential)
            .applyConnectionString(connectionString)
            .codecRegistry(codecRegistry)
            .build();


    private MongoClient mongoClient;
    private MongoDatabase mongoDatabase;


    public AbstractMongoRepository() {mongoClientConfiguration();}

    private void mongoClientConfiguration() {
        mongoClient = MongoClients.create(settings);
        mongoDatabase = mongoClient.getDatabase("SkiShop");

        if(!isCollectionExisting("clients")){
            mongoDatabase.createCollection("clients",new CreateCollectionOptions().validationOptions(ClientValidation.options));
        }
        if(!isCollectionExisting("orders")){
            mongoDatabase.createCollection("orders",new CreateCollectionOptions().validationOptions(OrderValidation.options));
        }
        if(!isCollectionExisting("products")){
            mongoDatabase.createCollection("products",new CreateCollectionOptions().validationOptions(ProductValidation.options));
        }

    }
    public boolean isCollectionExisting(String name) {
        for(String collection: mongoDatabase.listCollectionNames()) {
            if(collection.equals(name))
                return true;
        }
        return false;
    }

    public MongoDatabase getMongoDatabase() {
        return mongoDatabase;
    }

    @Override
    public void close() throws Exception {
        mongoClient.close();
    }

    public MongoClient getMongoClient() {
        return mongoClient;
    }
}
