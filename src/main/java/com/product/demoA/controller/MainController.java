package com.product.demoA.controller;

import com.product.demoA.entity.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class MainController {



    @GetMapping("/api/products")
    public String findAllProducts(@RequestParam(required = false) String category) {
        List<Product> products = new ArrayList<>();
        if(category != null) {
            return "none product found";
        }
        return products.toString();
    }

    @GetMapping("/api/products/{id}")
    public ResponseEntity<?> showProduct(@PathVariable Long id) {
        if(id > 10) {
            return ResponseEntity.notFound().build();
            }
        Product product = new Product();
        product.setId(id);
        return  ResponseEntity.ok(product);
    }

    @PostMapping("/api/products")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product) {
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/api/products/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        if(id > 10) {
            return ResponseEntity.notFound().build();
        }
        product.setId(id);
        product.setName(product.getName());
        product.setCategory(product.getCategory());
        product.setPrice(product.getPrice());
        product.setStockQuantity(product.getStockQuantity());
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
