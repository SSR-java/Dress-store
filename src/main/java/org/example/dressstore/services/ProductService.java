package org.example.dressstore.services;

import org.example.dressstore.domains.Products;

import java.util.List;

public interface ProductService {
    List<Products> getAllProducts();
    Products getProductById(int id);
    void addProduct(Products product);
    void updateProduct(Products product);
    void deleteProduct(int id);
}
