package org.example.dressstore.controller;

import org.example.dressstore.controller.dto.AddProductRequestDto;
import org.example.dressstore.controller.dto.UpdateProductRequestDto;
import org.example.dressstore.domains.Products;
import org.example.dressstore.services.ProductService;
import org.example.dressstore.validator.RequestValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    RequestValidator requestValidator;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/products")
    public ResponseEntity<?> addProduct(@RequestBody AddProductRequestDto dto){

        Products product = requestValidator.getValidAddProductRequest(dto);
        productService.addProduct(product);

        return ResponseEntity.ok("Product added successfully");
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/product")
    public ResponseEntity<?> getProductById(@RequestParam Integer id){
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(@RequestBody UpdateProductRequestDto dto, @PathVariable Integer id){
        Products product = requestValidator.getValidUpdateProductRequest(dto,id);
        productService.updateProduct(product);
        return ResponseEntity.ok("Product Updated successfully");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id){
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully ");
    }

}
