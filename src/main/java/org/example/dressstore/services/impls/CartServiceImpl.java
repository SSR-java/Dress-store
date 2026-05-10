package org.example.dressstore.services.impls;

import org.example.dressstore.domains.Cart;
import org.example.dressstore.repo.CartRepository;
import org.example.dressstore.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CartServiceImpl implements CartService {

    @Autowired
    CartRepository repository;

    @Override
    public void addToCart(Cart cart) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        cart.setUser(userDetails.getUser());
        repository.save(cart);

    }

    @Override
    public void removeFromCart(Integer cartId) {
        if(!repository.existsById(cartId)){
            System.out.println("No records in cart");
        }else {
            repository.deleteById(cartId);
        }
    }

    @Override
    public Optional<List<Cart>> getProductInfo(Integer userID) {
        return repository.getCartByUserId(userID);
    }

}
