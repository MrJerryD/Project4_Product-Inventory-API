package com.product.demoA.controller;

import com.product.demoA.entity.Product;
import com.product.demoA.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TestController {

    @Autowired
    private ProductRepository productRepository;

    @PostMapping("/api/add")
    public ResponseEntity<Product> add(@RequestBody Product product) {
        Product savedProduct = productRepository.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping("/api/find")
    public ResponseEntity<List<Product>> findALl() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    @PutMapping("/api/update/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        Product updatedProduct = productRepository.save(product);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/api/delete/{id}")
    public ResponseEntity<Product> delete(@PathVariable Long id) {
        productRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

}
