package org.example.dressstore.services;

import org.example.dressstore.domains.Cart;
import org.example.dressstore.domains.Payments;

public interface CartService {
    void addToCart(Cart cart);
    void removeFromCart(Integer cartId);

}
