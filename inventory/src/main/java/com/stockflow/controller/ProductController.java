package com.stockflow.controller;

import org.springframework.web.bind.annotation.*;

import com.stockflow.model.Product;
import com.stockflow.service.ProductService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@CrossOrigin
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteProduct(id);
    }

    @GetMapping("/dashboard")
public Map<String, Object> dashboard() {
    List<Product> products = service.getAllProducts();

    int totalProducts = products.size();
    int totalQuantity = products.stream()
            .mapToInt(Product::getQuantity)
            .sum();

    List<Product> lowStock = products.stream()
            .filter(p -> p.getQuantity() <= p.getLowStockThreshold())
            .toList();

    Map<String, Object> data = new HashMap<>();
    data.put("totalProducts", totalProducts);
    data.put("totalQuantity", totalQuantity);
    data.put("lowStock", lowStock);

    return data;
}
}