package com.example.demo.service;

import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.exception.OutOfStockException;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    private ProductEntity product;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        product = new ProductEntity();
        product.setProductId(6);
        product.setProductName("Test Product");
        product.setStockQuantity(5);
    }

    @Test
    void placeOrder_success() {
        int productId = 6;
        String customerName = "Mock User";

        when(productRepository.findByIdForUpdate(productId)).thenReturn(Optional.of(product));
        when(productRepository.save(any(ProductEntity.class))).thenAnswer(i -> i.getArguments()[0]);
        when(orderRepository.save(any(OrderEntity.class))).thenAnswer(i -> {
            OrderEntity order = (OrderEntity) i.getArguments()[0];
            order.setOrderId(6); // simulate DB-generated ID
            return order;
        });

        OrderEntity result = orderService.placeOrder(productId, customerName);

        assertNotNull(result);
        assertEquals(customerName, result.getCustomerName());
        assertEquals(product, result.getProductId());
        assertEquals(4, product.getStockQuantity());

        verify(productRepository).save(product);
        verify(orderRepository).save(result);
    }

    @Test
    void placeOrder_productNotFound() {
        int productId = 999;
        String customerName = "Bob";

        when(productRepository.findByIdForUpdate(productId)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> {
            orderService.placeOrder(productId, customerName);
        });

        verify(productRepository).findByIdForUpdate(productId);
        verifyNoInteractions(orderRepository);
    }

    @Test
    void placeOrder_outOfStock() {
        product.setStockQuantity(0);
        int productId = 6;
        String customerName = "Mock User";

        when(productRepository.findByIdForUpdate(productId)).thenReturn(Optional.of(product));

        assertThrows(OutOfStockException.class, () -> {
            orderService.placeOrder(productId, customerName);
        });

        verify(productRepository).findByIdForUpdate(productId);
        verify(productRepository, never()).save(any());
        verify(orderRepository, never()).save(any());
    }
}
