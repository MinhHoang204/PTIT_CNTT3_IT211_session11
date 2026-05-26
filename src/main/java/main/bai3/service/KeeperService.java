package main.bai3.service;

import com.example.warehouse.dto.KeeperRequest;
import com.example.warehouse.entity.WarehouseKeeper;

public interface KeeperService {
    WarehouseKeeper create(KeeperRequest request);
}