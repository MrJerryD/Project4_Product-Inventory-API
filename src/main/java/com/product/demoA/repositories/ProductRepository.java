package com.product.demoA.repositories;

import com.product.demoA.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {
    Iterable<Product> findAllByOrderByIdAsc(); // чтобы не сбивался id при update/delete

    List<Product> findByCategoryName(String name);
}