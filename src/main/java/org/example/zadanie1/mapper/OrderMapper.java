package org.example.zadanie1.mapper;

import org.example.zadanie1.data.Order;
import org.example.zadanie1.data.Product;
import org.example.zadanie1.mongoDB.OrderMGD;
import org.example.zadanie1.redis.OrderJson;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrderMapper {
    public static OrderMGD orderToMongo(Order order) {

        OrderMGD orderMGD = new OrderMGD();
        orderMGD.setId(order.getId());
        orderMGD.setDate(order.getDate());
        orderMGD.setAddress(order.getAddress());

        if (order.getDate() != null) {
            orderMGD.setDate(order.getDate());
        }
        orderMGD.setClient(
                Optional.ofNullable(order.getClient())
                        .map(ClientMapper::clientToMongo)
                        .orElse(null)
        );
        orderMGD.setProducts(
                Optional.ofNullable(order.getProducts())
                        .map(list -> list.stream()
                                .map(ProductMapper::productToMongo)
                                .collect(Collectors.toList()))
                        .orElse(null)
        );

        return orderMGD;
    }

public static Order mongoToOrder(OrderMGD orderMGD) {
        Order order = new Order();
        order.setId(orderMGD.getId());
        order.setDate(orderMGD.getDate());
        order.setAddress(orderMGD.getAddress());
        order.setClient(
                Optional.ofNullable(orderMGD.getClient())
                        .map(ClientMapper::mongoToClient)
                        .orElse(null)
        );
        order.setProducts(
                Optional.ofNullable(orderMGD.getProducts())
                        .map(list -> list.stream()
                                .map(ProductMapper::mongoToProduct)
                                .collect(Collectors.toList()))
                        .orElse(null)
        );

        return order;
}
public static OrderJson mongoToRedis(OrderMGD orderMGD) {
        OrderJson orderJson = new OrderJson();
        orderJson.setId(orderMGD.getId());
        orderJson.setDate(orderMGD.getDate());
        orderJson.setAddress(orderMGD.getAddress());
        orderJson.setClient(
                Optional.ofNullable(orderMGD.getClient())
                        .map(ClientMapper::mongoToRedis)
                        .orElse(null)
        );
        orderJson.setProducts(
                Optional.ofNullable(orderMGD.getProducts())
                        .map(list -> list.stream()
                                .map(ProductMapper::mongoToRedis)
                                .collect(Collectors.toList()))
                        .orElse(null)
        );

    return orderJson;
}
public static OrderMGD redisToMongo(OrderJson orderJson) {
    OrderMGD orderMGD = new OrderMGD();
    orderMGD.setId(orderJson.getId());
    orderMGD.setDate(orderJson.getDate());
    orderMGD.setAddress(orderJson.getAddress());
    orderMGD.setClient(
            Optional.ofNullable(orderJson.getClient())
                    .map(ClientMapper::redisToMongo)
                    .orElse(null)
    );
    orderMGD.setProducts(
            Optional.ofNullable(orderJson.getProducts())
                    .map(list -> list.stream()
                            .map(ProductMapper::redisToMongo)
                            .collect(Collectors.toList()))
                    .orElse(null)
    );
    return orderMGD;
}

}
