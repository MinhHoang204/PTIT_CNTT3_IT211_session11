package main.bai3.service;

import com.example.warehouse.dto.ProductRequest;
import com.example.warehouse.entity.Product;

public interface ProductService {
    Product create(ProductRequest request);
}