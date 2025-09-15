package com.example.demo.entity;

//import jakarta.persistence.*;
//import jakarta.persistence.criteria.Order;
//import com.example.demo.entity.OrderEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import org.aspectj.weaver.ast.Or;
import org.springframework.core.annotation.Order;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class ProductEntity {

    private String ProductName;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ProductId;
    private int StockQuantity;

    @OneToMany(mappedBy = "ProductId", cascade = CascadeType.ALL)
    @JsonBackReference
    private List<OrderEntity> orders = new ArrayList<>();
    public void addOrder(OrderEntity order){
        orders.add(order);
        order.setProductId(this);
    }
    public void removeOrder(OrderEntity order){
        orders.remove(order);
        order.setProductId(null);
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public int getProductId() {
        return ProductId;
    }

    public void setProductId(int productId) {
        ProductId = productId;
    }

    public int getStockQuantity() {
        return StockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        StockQuantity = stockQuantity;
    }


    public synchronized boolean reserveOne() {
        if (StockQuantity > 0) {
            StockQuantity--;
            return true;
        }
        return false;
    }


    @Override
    public String toString() {
        return "ProductEntity{" +
                "Name='" + ProductName + '\'' +
                ", ProductId=" + ProductId +
                ", Stock=" + StockQuantity +
                '}';
    }
}
