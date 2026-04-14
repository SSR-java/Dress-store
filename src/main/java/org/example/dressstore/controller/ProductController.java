package org.example.dressstore.controller;

import org.example.dressstore.controller.dto.AddProductRequestDto;
import org.example.dressstore.controller.dto.UpdateProductRequestDto;
import org.example.dressstore.domains.Products;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @PostMapping("/products")
    public ResponseEntity<?> addProduct(@RequestBody AddProductRequestDto dto){
        return ResponseEntity.ok().build();
    }

    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts(){
        return ResponseEntity.ok().build();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<?> getProductById(@RequestParam Integer id){
        return ResponseEntity.ok().build();
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(@RequestBody UpdateProductRequestDto dto, @PathVariable Integer id){
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id){
        return ResponseEntity.ok().build();
    }

}
