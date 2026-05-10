package org.example.dressstore.controller;

import org.example.dressstore.domains.Products;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<?> addProductToCart(@RequestBody Products product){
        return ResponseEntity.ok().body("Product added successfully");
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
