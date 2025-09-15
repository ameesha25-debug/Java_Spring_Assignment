package com.example.demo.controller;

import com.example.demo.dto.OrderRequest;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private OrderService orderService;

    @Test
    void testFetchOrder_success() throws Exception {
        ProductEntity product = new ProductEntity();
        product.setProductId(1);
        product.setProductName("Sample Product");

        OrderEntity order = new OrderEntity();
        order.setOrderId(1);
        order.setCustomerName("Alice");
        order.setProductId(product);

        when(orderService.fetchOrders()).thenReturn(List.of(order));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].orderId").value(1))
                .andExpect(jsonPath("$[0].customerName").value("Alice"))
                .andExpect(jsonPath("$[0].productId.productId").value(1));
    }

    @Test
    void testPlaceOrder_success() throws Exception {
        OrderRequest request = new OrderRequest(1, "Bob");

        ProductEntity product = new ProductEntity();
        product.setProductId(1);
        product.setProductName("Sample Product");
        product.setStockQuantity(10);

        OrderEntity mockOrder = new OrderEntity();
        mockOrder.setOrderId(2);
        mockOrder.setCustomerName("Bob");
        mockOrder.setProductId(product);

        when(orderService.placeOrder(1, "Bob")).thenReturn(mockOrder);

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(2))
                .andExpect(jsonPath("$.customerName").value("Bob"))
                .andExpect(jsonPath("$.productId.productId").value(1));
    }

    /**
     * Custom test configuration to replace the real OrderService bean with a mock.
     */
    @TestConfiguration
    static class TestConfig {
        @Bean
        @Primary
        public OrderService orderService() {
            return mock(OrderService.class);
        }
    }
}
