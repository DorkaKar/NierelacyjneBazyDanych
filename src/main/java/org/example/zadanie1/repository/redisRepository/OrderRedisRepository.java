package org.example.zadanie1.repository.redisRepository;

import jakarta.json.bind.Jsonb;
import org.example.zadanie1.redis.OrderJson;
import redis.clients.jedis.JedisPooled;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class OrderRedisRepository extends AbstractRedisRepository<OrderJson> {
    private JedisPooled pool = getPool();
    private Jsonb jsonb = getJsonb();
    private String prefix = "order:";

    public OrderRedisRepository() {
    }

    @Override
    public boolean create(OrderJson obj) {
        try{
        pool.set(prefix + obj.getId(), jsonb.toJson(obj));
        return true;
        }catch(JedisConnectionException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public OrderJson read(long id) {
        String found = pool.get(prefix + id);

        if (found == null) {
            return null;
        }
        try {
            return jsonb.fromJson(found, OrderJson.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    @Override
    public boolean update(OrderJson obj) {
        try{
            pool.set(prefix + obj.getId(), jsonb.toJson(obj));
            return true;
        }catch(JedisConnectionException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try{
            pool.del(prefix + id);
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<OrderJson> findAll() {
        List<OrderJson> orders = new ArrayList<>();
        Set<String> keys = pool.keys(prefix + "*");
        for (String key : keys) {
            orders.add(jsonb.fromJson(pool.get(key), OrderJson.class));
        }
        return orders;
    }

    @Override
    public void close() {
        pool.close();
    }
}
