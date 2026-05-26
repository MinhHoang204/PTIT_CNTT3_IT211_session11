package main.bai3.service.impl;

import com.example.warehouse.dto.InventoryRequest;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.WarehouseKeeper;
import com.example.warehouse.repository.ProductRepository;
import com.example.warehouse.repository.WarehouseKeeperRepository;
import com.example.warehouse.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {
    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Override
    public void importProduct(InventoryRequest request) {
        try {
            WarehouseKeeper keeper = keeperRepository
                    .findById(request.getKeeperId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy nhân viên kho: keeperId={}",
                                request.getKeeperId()
                        );

                        return new IllegalArgumentException(
                                "Không tìm thấy nhân viên kho"
                        );
                    });

            Product product = productRepository
                    .findBySku(request.getSku())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy SKU nhập kho: sku={}",
                                request.getSku()
                        );

                        return new IllegalArgumentException(
                                "Không tìm thấy SKU"
                        );
                    });

            productRepository.importProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Nhập kho thành công: sku={}, quantity={}, keeper={}",
                    product.getSku(),
                    request.getQuantity(),
                    keeper.getStaffCode()
            );

        } catch (DataAccessException e) {
            log.error(
                    "Lỗi DB khi nhập kho: sku={}",
                    request.getSku(),
                    e
            );

            throw e;
        }
    }

    @Override
    public void exportProduct(InventoryRequest request) {
        try {
            WarehouseKeeper keeper = keeperRepository
                    .findById(request.getKeeperId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy nhân viên kho: keeperId={}",
                                request.getKeeperId()
                        );

                        return new IllegalArgumentException(
                                "Không tìm thấy nhân viên kho"
                        );
                    });

            Product product = productRepository
                    .findBySku(request.getSku())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy SKU xuất kho: sku={}",
                                request.getSku()
                        );

                        return new IllegalArgumentException(
                                "Không tìm thấy SKU"
                        );
                    });

            if (product.getQuantity() < request.getQuantity()) {

                log.warn(
                        "Xuất kho vượt tồn: sku={}, currentQuantity={}, exportQuantity={}",
                        product.getSku(),
                        product.getQuantity(),
                        request.getQuantity()
                );

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Xuất kho thành công: sku={}, quantity={}, keeper={}",
                    product.getSku(),
                    request.getQuantity(),
                    keeper.getStaffCode()
            );

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi xuất kho: sku={}",
                    request.getSku(),
                    e
            );

            throw e;
        }
    }

    @Override
    public List<Product> getLowStockProducts() {
        List<Product> products =
                productRepository.findByQuantityLessThan(5L);

        log.info(
                "Kiểm kê kho hoàn tất: lowStockCount={}",
                products.size()
        );

        return products;
    }
}