package main.bai3.service.impl;

import com.example.warehouse.dto.ProductRequest;
import com.example.warehouse.entity.Product;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Product create(ProductRequest request) {

        try {

            Product product = Product.builder()
                    .name(request.getName())
                    .quantity(request.getQuantity())
                    .sku(request.getSku())
                    .build();

            Product saved = productRepository.save(product);

            log.info(
                    "Khởi tạo sản phẩm thành công: sku={}, quantity={}",
                    saved.getSku(),
                    saved.getQuantity()
            );

            return saved;

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi tạo sản phẩm: sku={}",
                    request.getSku(),
                    e
            );

            throw e;
        }
    }
}