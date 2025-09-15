package com.example.demo.service;

import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.exception.OutOfStockException;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import jakarta.persistence.criteria.Order;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }



    public List<OrderEntity> fetchOrders() throws SQLException, ClassNotFoundException {
        return orderRepository.findAll();
    }


    @Transactional
    public OrderEntity placeOrder(int productId, String customerName) {

        ProductEntity product = productRepository.findByIdForUpdate(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id " + productId));

        synchronized (product) {
            boolean reserved = product.reserveOne();
            if (!reserved) {
                throw new OutOfStockException("Product is out of stock");
            }

            productRepository.save(product);

            OrderEntity order = new OrderEntity();
            order.setCustomerName(customerName);
            order.setProductId(product);

            return orderRepository.save(order);
        }
    }
}
