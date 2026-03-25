package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // Create
    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    // Read by ID
    public Product getProduct(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update
    public Product updateProduct(Long id, Product updatedProduct) {
        Optional<Product> optional = repository.findById(id);
        if (optional.isPresent()) {
            Product product = optional.get();
            product.setPrice(updatedProduct.getPrice());
            product.setQuantity(updatedProduct.getQuantity());
            return repository.save(product);
        }
        return null;
    }

    // Delete
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}