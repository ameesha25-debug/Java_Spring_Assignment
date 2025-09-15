package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
@Entity
@Table(name = "orders")

public class OrderEntity {

    private String CustomerName;
    @Id
    private int OrderId;
    @ManyToOne
    @JoinColumn(name = "product_id")
    @JsonBackReference
    private ProductEntity ProductId;

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public int getOrderId() {
        return OrderId;
    }

    public void setOrderId(int orderId) {
        OrderId = orderId;
    }

    public ProductEntity getProductId() {
        return ProductId;
    }

    public void setProductId(ProductEntity productId) {
        ProductId = productId;
    }

    @Override
    public String toString() {
        return "OrderEntity{" +
                "CustomerName='" + CustomerName + '\'' +
                ", OrderId=" + OrderId +
                ", ProductId=" + ProductId +
                '}';
    }
}
