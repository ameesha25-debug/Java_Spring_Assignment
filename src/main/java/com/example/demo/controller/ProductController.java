package com.example.demo.controller;

import com.example.demo.dto.ProductRequest;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService = productService;
    }
    @GetMapping()
    List<ProductEntity> fetchProducts() throws SQLException, ClassNotFoundException{
        return productService.fetchProducts();
    }

    @PostMapping
    public ResponseEntity<ProductEntity> addProduct(@RequestBody ProductRequest productRequest){
        ProductEntity savedProduct = productService.addProduct(productRequest);
        return ResponseEntity.ok(savedProduct);
    }
    @PatchMapping("/{id}/update")
    public ResponseEntity<ProductEntity> updateProductStock(@PathVariable int id, @RequestParam int stock) {

        ProductEntity updatedProduct = productService.updateStock(id, stock);
        return ResponseEntity.ok(updatedProduct);
    }
}

