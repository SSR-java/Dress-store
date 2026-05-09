package org.example.dressstore.services.impls;

import jakarta.transaction.Transactional;
import org.example.dressstore.domains.Products;
import org.example.dressstore.repo.ProductRepository;
import org.example.dressstore.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository repository;

    @Override
    public List<Products> getAllProducts() {
        return repository.findAll();
    }

    @Override
    public Products getProductById(int id) {
        if(!repository.existsById(id)){
            return null;
        }else {
            return repository.getReferenceById(id);
        }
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
    public void updateProduct(Products productUpdateRequest) {

        Products product = repository.getReferenceById(productUpdateRequest.getProductId().intValue());
        System.out.println(product.getBrand());
        if(product==null){
            System.out.println("Product not found");
        }else {
            if (productUpdateRequest.getProductName()!= null) product.setProductName(productUpdateRequest.getProductName());
            if (productUpdateRequest.getCategory()!= null) product.setCategory(productUpdateRequest.getCategory());
            if (productUpdateRequest.getBrand()!= null) product.setBrand(productUpdateRequest.getBrand());
            if (productUpdateRequest.getPrice()!= null) product.setPrice(productUpdateRequest.getPrice());
            if (productUpdateRequest.getProductSize()!= null) product.setProductSize(productUpdateRequest.getProductSize());
            if (productUpdateRequest.getColor()!= null) product.setColor(productUpdateRequest.getColor());
            if (productUpdateRequest.getStock()!= null) product.setStock(productUpdateRequest.getStock());
            if (productUpdateRequest.getProductDescription()!= null) product.setProductDescription(productUpdateRequest.getProductDescription());
            product.setCreatedDate(LocalDateTime.now());
        }

    }

    @Override
    public void deleteProduct(int id) {
        if(repository.existsById(id)){
            repository.deleteById(id);
        }else {
            System.out.println("Product not found");
        }
    }

}
