package com.example.demo.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setup() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void handleProductNotFound() {
        ProductNotFoundException ex = new ProductNotFoundException("Product not found");
        ResponseEntity<String> response = handler.handleProductNotFound(ex);

        // Your handler returns BAD_REQUEST(400), not NOT_FOUND(404)
        assertEquals(400, response.getStatusCodeValue());

        String body = response.getBody();
        assertNotNull(body);
        assertEquals("Product not found", body);
    }

    @Test
    void handleOutOfStock() {
        OutOfStockException ex = new OutOfStockException("Out of stock");
        ResponseEntity<String> response = handler.handleOutOfStock(ex);

        assertEquals(400, response.getStatusCodeValue());

        String body = response.getBody();
        assertNotNull(body);
        assertEquals("Out of stock", body);
    }

    @Test
    void handleGeneral() {
        Exception ex = new Exception("Some error");
        ResponseEntity<Map<String, Object>> response = handler.handleGeneral(ex);
        assertEquals(500, response.getStatusCodeValue());

        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(500, body.get("status"));
        assertEquals("Internal Server Error", body.get("error"));
        assertEquals("Some error", body.get("message"));
        assertNotNull(body.get("timestamp"));
    }
}