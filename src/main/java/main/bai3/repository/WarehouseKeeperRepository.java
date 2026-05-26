package main.bai3.repository;

import com.example.warehouse.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}