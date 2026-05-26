package main.bai3.controller;

import com.example.inventory.dto.CreateProductRequest;
import com.example.inventory.entity.Product;
import com.example.inventory.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public Product create(
            @Valid @RequestBody CreateProductRequest request
    ) {

        return productService.create(request);
    }
}