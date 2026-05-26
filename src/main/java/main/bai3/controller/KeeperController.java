package main.bai3.controller;

import com.example.inventory.dto.CreateKeeperRequest;
import com.example.inventory.entity.WarehouseKeeper;
import com.example.inventory.service.KeeperService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class KeeperController {
    private final KeeperService keeperService;
    @PostMapping
    public WarehouseKeeper create(
            @Valid @RequestBody CreateKeeperRequest request
    ) {

        return keeperService.create(request);
    }
}