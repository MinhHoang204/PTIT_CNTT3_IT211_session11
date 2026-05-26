package main.bai3.service;

import com.example.warehouse.dto.InventoryRequest;
import com.example.warehouse.entity.Product;
import java.util.List;

public interface InventoryService {
    void importProduct(InventoryRequest request);
    void exportProduct(InventoryRequest request);
    List<Product> getLowStockProducts();
}