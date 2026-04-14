package org.example.dressstore.controller;

import org.example.dressstore.domains.Products;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Products product){
        return ResponseEntity.ok().body("Product added successfully");
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getCart(@RequestParam Integer userId){
        Products products = new Products();
        return ResponseEntity.ok().body(products);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteProduct(@RequestParam Integer userId){
        return ResponseEntity.ok().body("Remove item from cart successfully");
    }


}
