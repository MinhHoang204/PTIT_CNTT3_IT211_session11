package main.bai3.service.impl;

import com.example.warehouse.dto.KeeperRequest;
import com.example.warehouse.entity.WarehouseKeeper;
import com.example.warehouse.repository.WarehouseKeeperRepository;
import com.example.warehouse.service.KeeperService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KeeperServiceImpl implements KeeperService {
    private final WarehouseKeeperRepository keeperRepository;
    @Override
    public WarehouseKeeper create(KeeperRequest request) {

        try {
            WarehouseKeeper keeper = WarehouseKeeper.builder()
                    .fullName(request.getFullName())
                    .staffCode(request.getStaffCode())
                    .build();

            WarehouseKeeper saved = keeperRepository.save(keeper);

            log.info(
                    "Tạo nhân viên kho thành công: keeperId={}, staffCode={}",
                    saved.getId(),
                    saved.getStaffCode()
            );

            return saved;

        } catch (DataAccessException e) {
            log.error(
                    "Lỗi DB khi tạo nhân viên kho: staffCode={}",
                    request.getStaffCode(),
                    e
            );

            throw e;
        }
    }
}