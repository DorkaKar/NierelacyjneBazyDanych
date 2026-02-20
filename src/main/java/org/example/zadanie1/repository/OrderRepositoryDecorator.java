package org.example.zadanie1.repository;

import org.example.zadanie1.mapper.OrderMapper;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.redis.OrderJson;
import org.example.zadanie1.repository.mongoRepository.OrderMgdRepository;
import org.example.zadanie1.repository.redisRepository.OrderRedisRepository;
import redis.clients.jedis.exceptions.JedisConnectionException;

import java.util.ArrayList;
import java.util.List;

public class OrderRepositoryDecorator extends OrderMgdRepository {
    private OrderRedisRepository cache = new OrderRedisRepository();
    private OrderMgdRepository mongoRepository = new OrderMgdRepository();

    public OrderRepositoryDecorator(OrderRedisRepository cache, OrderMgdRepository mongoRepository) {
        this.cache = cache;
        this.mongoRepository = mongoRepository;
    }

    public OrderRepositoryDecorator() {

    }

    @Override
    public boolean create(OrderMGD obj) {
        boolean result = mongoRepository.create(obj);
        if (result) {
            cache.create(OrderMapper.mongoToRedis(obj));
        }
        return result;
    }

    @Override
    public OrderMGD read(long id) {

        try{
            OrderJson orderJson = cache.read(id);
            if(orderJson != null){
                return OrderMapper.redisToMongo(orderJson);
            }
        }catch(JedisConnectionException e){
            System.err.println("Redis connection error: " + e.getMessage());
        }
        OrderMGD order = mongoRepository.read(id);
        if (order != null) {
            cache.create(OrderMapper.mongoToRedis(order));
        }
        return order;
    }

    @Override
    public boolean update(OrderMGD obj) {
        boolean result = mongoRepository.update(obj);
        if (result) {
            cache.update(OrderMapper.mongoToRedis(obj));
        }
        return result;
    }

    @Override
    public boolean delete(long id) {
        boolean result = mongoRepository.delete(id);
        if (result) {
            cache.delete(id);
        }
        return result;
    }

    @Override
    public List<OrderMGD> findAll() {
        try {
            List<OrderMGD> orders = new ArrayList<>();
            for (OrderJson order : cache.findAll()) {
                orders.add(OrderMapper.redisToMongo(order));
            }
            return orders;
        } catch (JedisConnectionException e) {
            return mongoRepository.findAll();
        }
    }
}
