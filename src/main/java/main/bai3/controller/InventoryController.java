package main.bai3.controller;

import com.example.inventory.dto.InventoryRequest;
import com.example.inventory.entity.Product;
import com.example.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importInventory(
            @Valid @RequestBody InventoryRequest request
    ) {
        inventoryService.importInventory(request);
        return "Nhập kho thành công";
    }

    @PostMapping("/export")
    public String exportInventory(
            @Valid @RequestBody InventoryRequest request
    ) {

        inventoryService.exportInventory(request);

        return "Xuất kho thành công";
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {
        return inventoryService.getLowStockProducts();
    }
}