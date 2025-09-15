package com.example.demo.service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<ProductEntity> fetchProducts() throws SQLException, ClassNotFoundException {
        return productRepository.findAll();
    }
    public ProductEntity addProduct(ProductRequest productRequest) {
        ProductEntity product = new ProductEntity();
        product.setProductName(productRequest.getProductName());
        product.setStockQuantity(productRequest.getStockQuantity());
        return productRepository.save(product);
    }
    public ProductEntity updateStock(int productId, int quantityToAdd) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        product.setStockQuantity(product.getStockQuantity() + quantityToAdd);
        return productRepository.save(product);
    }
}
