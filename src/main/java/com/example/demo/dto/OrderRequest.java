package com.example.demo.dto;


public class OrderRequest {
    private int productId;
    private  String customerName;

    public OrderRequest(int productId , String customerName){
        this.productId = productId;
        this.customerName = customerName;
    }

    public OrderRequest() {

    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "OrderRequest{" +
                "productId=" + productId +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}
