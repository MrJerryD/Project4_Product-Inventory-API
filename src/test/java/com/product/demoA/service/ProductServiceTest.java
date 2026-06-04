package com.product.demoA.service;

import com.product.demoA.entity.Product;
import com.product.demoA.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;


    @Test
    void findAllProducts() {
        // фейк
        List<Product> products = List.of(new Product(), new Product());
        when(productRepository.findAll()).thenReturn(products);
        List<Product> result = productService.findAllProducts(null);
        assertEquals(2, result.size());
    }

    @Test
    void findProductById() {
        Long id = 1L;
        when(productRepository.findById(id)).thenReturn(Optional.of(new Product()));
        Optional<Product> result = productService.findProductById(id);
        assertTrue(result.isPresent());
    }

    @Test
    void saveProduct() {
        Product product = new Product();
        when(productRepository.save(product)).thenReturn(product);
        Product result = productService.saveProduct(product);
        assertEquals(product, result);
    }

    @Test
    void updateProduct() {
        Product product = new Product();
        Long id = 1L;
        when(productRepository.findById(id)).thenReturn(Optional.of(product));
        when(productRepository.save(product)).thenReturn(product);
        Product result = productService.updateProduct(product, id);
        assertEquals(product, result);
    }

    @Test
    void deleteProductById() {
        Long id = 1L;
        productService.deleteProductById(id);
        verify(productRepository).deleteById(id);
    }
}