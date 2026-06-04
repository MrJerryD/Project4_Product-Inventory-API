package com.product.demoA.service;

import com.product.demoA.entity.Product;
import com.product.demoA.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

//    findAll() +
//    findById() +
//    save() +
//    update() +
//    delete() +

    public List<Product> findAllProducts(String category) {
        if (category != null) {
            return productRepository.findByCategoryName(category);
        }
        return productRepository.findAll();
    }

    public Optional<Product> findProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Product product, Long id) {
        if (productRepository.findById(id).isPresent()) {
            product.setId(id);
            return productRepository.save(product);
        }
        throw new RuntimeException("Product not found");
    }

    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }
}
