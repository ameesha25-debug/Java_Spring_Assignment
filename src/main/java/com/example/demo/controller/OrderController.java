package com.example.demo.controller;

import com.example.demo.dto.OrderRequest;
import com.example.demo.entity.OrderEntity;
import com.example.demo.service.OrderService;
import jakarta.persistence.criteria.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @GetMapping()
    List<OrderEntity> fetchOrder() throws SQLException , ClassNotFoundException{
        return orderService.fetchOrders();
    }
    @PostMapping
    public ResponseEntity<OrderEntity> placeOrder(@RequestBody OrderRequest orderRequest) {
        OrderEntity order = orderService.placeOrder(orderRequest.getProductId(), orderRequest.getCustomerName());
        return ResponseEntity.ok(order);
    }

}
