package org.example.dressstore.services;

import org.example.dressstore.domains.Cart;
import org.example.dressstore.domains.Orders;

public interface OrderService {
    void createOrder(Orders orders);
    Orders getUserOrder(String userId);
    Orders getOrderDetails(String orderId);
    void cancelOrder(String orderId);
}
