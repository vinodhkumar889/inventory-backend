package com.stockflow.service;

import org.springframework.stereotype.Service;

import com.stockflow.model.Product;
import com.stockflow.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product updateProduct(Long id, Product updated) {
        Product p = repo.findById(id).orElseThrow();
        p.setName(updated.getName());
        p.setSku(updated.getSku());
        p.setQuantity(updated.getQuantity());
        p.setCostPrice(updated.getCostPrice());
        p.setSellingPrice(updated.getSellingPrice());
        p.setLowStockThreshold(updated.getLowStockThreshold());
        return repo.save(p);
    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}