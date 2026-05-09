package org.example.dressstore.services.impls;

import org.example.dressstore.domains.Products;
import org.example.dressstore.services.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    @Override
    public List<Products> getAllProducts() {
        return repository.findAll();
    }

    @Override
    public Products getProductById(int id) {
        return null;
    }

    @Override
    public void addProduct(Products product) {
        try{
            repository.save(product);
        }catch (DataAccessException e){
            e.printStackTrace();
        }
    }

    @Override
    public void updateProduct(Products product) {
        /**
         * Before updating the product we must have to check product exist.
         */
    }

    @Override
    public void deleteProduct(int id) {

    }

}
