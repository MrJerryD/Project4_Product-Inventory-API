package com.product.demoA.controller;

import com.product.demoA.entity.Category;
import com.product.demoA.entity.Product;
import com.product.demoA.repositories.CategoryRepository;
import com.product.demoA.repositories.ProductRepository;
import com.product.demoA.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
public class MainController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/api/products")
    public ResponseEntity<List<Product>> findAllProducts(@RequestParam(required = false) String category) {
        if (category != null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(productService.findAllProducts());
    }

    @GetMapping("/api/products/{id}")
    public ResponseEntity<Product> showProductById(@PathVariable Long id) {
        Optional<Product> product = productService.findProductById(id);
        if (product.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product.get());
    }

    @PostMapping("/api/products")
    public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product) {
        // Сначала сохраняем в переменную
        Product savedProduct = productService.saveProduct(product);
        // Возвращаем ИМЕННО сохраненный объект, который база наполнила данными
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping("/api/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        if (productService.findProductById(id).isPresent()) {
            product.setId(id);
            return ResponseEntity.ok(productService.updateProduct(product));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable Long id) {
        productService.deleteProductById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/api/products/category")
    public List<Product> getByCategory(@RequestParam String name) {
        return productRepository.findByCategoryName(name);
    }

    @PostMapping("/api/categories")
    public Category addCategory(@Valid @RequestBody Category category) {
        return categoryRepository.save(category);
    }
}
