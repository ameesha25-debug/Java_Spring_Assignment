package com.example.demo.service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.entity.ProductEntity;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);
    }

    @Test
    void fetchProducts_shouldReturnListOfProducts() throws SQLException, ClassNotFoundException {
        // Arrange
        ProductEntity product1 = new ProductEntity();
        product1.setProductId(1);
        product1.setProductName("Product A");
        product1.setStockQuantity(10);

        ProductEntity product2 = new ProductEntity();
        product2.setProductId(2);
        product2.setProductName("Product B");
        product2.setStockQuantity(20);

        when(productRepository.findAll()).thenReturn(Arrays.asList(product1, product2));

        // Act
        List<ProductEntity> products = productService.fetchProducts();

        // Assert
        assertThat(products).hasSize(2);
        verify(productRepository).findAll();
    }

    @Test
    void addProduct_shouldSaveProductToRepository() {
        // Arrange
        ProductRequest request = new ProductRequest();
        request.setProductName("New Product");
        request.setStockQuantity(100);

        ArgumentCaptor<ProductEntity> productCaptor = ArgumentCaptor.forClass(ProductEntity.class);

        ProductEntity savedProduct = new ProductEntity();
        savedProduct.setProductId(1);
        savedProduct.setProductName("New Product");
        savedProduct.setStockQuantity(100);

        when(productRepository.save(any(ProductEntity.class))).thenReturn(savedProduct);

        // Act
        ProductEntity result = productService.addProduct(request);

        // Assert
        verify(productRepository).save(productCaptor.capture());
        ProductEntity captured = productCaptor.getValue();

        assertThat(result.getProductName()).isEqualTo("New Product");
        assertThat(captured.getStockQuantity()).isEqualTo(100);
    }

    @Test
    void updateStock_shouldUpdateProductStock() {
        // Arrange
        int productId = 1;
        int quantityToAdd = 5;

        ProductEntity existing = new ProductEntity();
        existing.setProductId(productId);
        existing.setProductName("Stock Product");
        existing.setStockQuantity(10);

        when(productRepository.findById(productId)).thenReturn(Optional.of(existing));
        when(productRepository.save(any(ProductEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        ProductEntity updated = productService.updateStock(productId, quantityToAdd);

        // Assert
        assertThat(updated.getStockQuantity()).isEqualTo(15);
        verify(productRepository).save(existing);
    }

    @Test
    void updateStock_shouldThrowIfProductNotFound() {
        // Arrange
        int productId = 99;
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        // Act + Assert
        assertThatThrownBy(() -> productService.updateStock(productId, 5))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessage("Product not found");

        verify(productRepository, never()).save(any());
    }
}
