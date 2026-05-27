package com.product.demoA.controller;

import com.product.demoA.entity.Product;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
public class MainController {

    @GetMapping("/main")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/api/product")
    public String createProduct() {
        Product product = new Product(
                "Apple",
                "Phone",
                1000D,
                100
                );
        return product.toString();
    }

    @PostMapping("/api/special")
    public String saveProduct(@RequestParam String name) {
        Product product = new Product(
                name,
                "Phone",
                1000D,
                100
        );
        return product.toString();
    }
}
