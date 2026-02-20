package org.example.zadanie1.kafka;
import org.example.zadanie1.data.Order;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SalesMessage {
    private String shopName;
    private Order order;

    @JsonCreator
    public SalesMessage(
            @JsonProperty("shopName") String shopName,
            @JsonProperty("order")     Order order
    ) {
        this.shopName = shopName;
        this.order = order;
    }
    public String getShopName() {
        return shopName;
    }
    public Order getOrder() {
        return order;
    }
}
