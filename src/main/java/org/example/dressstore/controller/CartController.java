package org.example.dressstore.controller;

import org.example.dressstore.controller.dto.AddToCartRequestDto;
import org.example.dressstore.domains.Cart;
import org.example.dressstore.domains.Products;
import org.example.dressstore.services.CartService;
import org.example.dressstore.validator.RequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @Autowired
    RequestValidator requestValidator;

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<?> addProductToCart(@RequestBody AddToCartRequestDto dto){
        Cart cart = requestValidator.getValidCartRequest(dto);
        cartService.addToCart(cart);
        return ResponseEntity.ok().body("Product added to cart successfully");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{userId}")
    public ResponseEntity<?> getCartInfo(@RequestParam Integer userId){
        Products products = new Products();
        return ResponseEntity.ok().body(products);
    }

    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteProductFormCart(@RequestParam Integer userId){
        return ResponseEntity.ok().body("Remove item from cart successfully");
    }
}
