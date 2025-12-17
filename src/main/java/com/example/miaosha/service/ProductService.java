package com.example.miaosha.service;

import com.example.miaosha.model.Product;
import com.example.miaosha.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> listAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow();
    }

    public boolean isInMiaoshaTime(Product product) {
        LocalDateTime now = LocalDateTime.now();
        return now.isAfter(product.getStartTime()) && now.isBefore(product.getEndTime());
    }

    public boolean reduceStock(Product product, int amount) {
        if (product.getStock() < amount) {
            return false;
        }
        product.setStock(product.getStock() - amount);
        productRepository.save(product);
        return true;
    }

    public void increaseStock(Product product, int amount) {
        product.setStock(product.getStock() + amount);
        productRepository.save(product);
    }
}


