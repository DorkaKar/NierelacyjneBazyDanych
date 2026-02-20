package org.example.zadanie1.managers;

import org.example.zadanie1.data.Order;
import org.example.zadanie1.mapper.OrderMapper;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.repository.OrderRepositoryDecorator;
import org.example.zadanie1.repository.mongoRepository.OrderMgdRepository;

import java.util.ArrayList;
import java.util.List;

public class OrderManager implements AutoCloseable {
//    private OrderMgdRepository orderRepository;
//
//    public OrderManager() {
//        this.orderRepository = new OrderMgdRepository();
//    }
    private OrderRepositoryDecorator orderRepository;

    public OrderManager() {
        this.orderRepository = new OrderRepositoryDecorator();
    }
    public boolean addOrder(Order order) {
        return orderRepository.create(OrderMapper.orderToMongo(order));
    }
    public boolean updateOrder(Order order) {
        return orderRepository.update(OrderMapper.orderToMongo(order));
    }
    public boolean removeOrder(long id) {
        return orderRepository.delete(id);
    }
    public boolean removeOrder(Order order) {
        return orderRepository.delete(order.getId());
    }
    public Order findOrderById(long id) {
        return OrderMapper.mongoToOrder(orderRepository.read(id));
    }
    public Order findOrder(Order order) {
        return OrderMapper.mongoToOrder(orderRepository.read(order.getId()));
    }
    public List<Order> findAllOrders() {
        List<Order> orders = new ArrayList<>();
        for (OrderMGD orderMGD : orderRepository.findAll()) {
            orders.add(OrderMapper.mongoToOrder(orderMGD));
        }
        return orders;
    }
    @Override
    public void close() throws Exception {
        orderRepository.close();
    }
}
