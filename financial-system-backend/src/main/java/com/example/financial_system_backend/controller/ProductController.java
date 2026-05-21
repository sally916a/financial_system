package com.example.financial_system_backend.controller;

import com.example.financial_system_backend.entity.Product;
import com.example.financial_system_backend.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getProducts() {
        return productService.getProducts();
    }
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PutMapping("/{no}")
    public Product updateProduct(@PathVariable Long no, @RequestBody Product product) {
        return productService.updateProduct(no, product);
    }

    @DeleteMapping("/{no}")
    public void deleteProduct(@PathVariable Long no) {
        productService.deleteProduct(no);
    }
}