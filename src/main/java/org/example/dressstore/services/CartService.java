package org.example.dressstore.services;

import org.example.dressstore.domains.Cart;
import java.util.List;
import java.util.Optional;

public interface CartService {
    void addToCart(Cart cart);
    void removeFromCart(Integer cartId);
    Optional<List<Cart>> getProductInfo(Integer userID);
}
