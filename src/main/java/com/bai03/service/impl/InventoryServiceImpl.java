package com.bai03.service.impl;

import com.bai03.dto.InventoryRequest;
import com.bai03.entity.Product;
import com.bai03.repository.ProductRepository;
import com.bai03.repository.WarehouseKeeperRepository;
import com.bai03.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Override
    public void importProduct(InventoryRequest request) {

        try {
            Product product = productRepository.findBySku(
                    request.getSku()
            ).orElseThrow(
                    () -> {
                        log.warn(
                                "Không tìm thấy SKU={}",
                                request.getSku()
                        );
                        return new RuntimeException(
                                "Product not found"
                        );
                    }
            );

            keeperRepository.findById(
                    request.getKeeperId()
            ).orElseThrow(
                    () -> {
                        log.warn(
                                "Không tìm thấy keeperId={}",
                                request.getKeeperId()
                        );
                        return new RuntimeException(
                                "Keeper not found"
                        );
                    }
            );

            product.setQuantity(
                    product.getQuantity()
                            + request.getQuantity()
            );

            productRepository.save(product);

            log.info(
                    "Nhập kho thành công sku={} quantity={}",
                    request.getSku(),
                    request.getQuantity()
            );

        } catch (DataAccessException e) {
            log.error(
                    "Database Error",
                    e
            );
            throw e;
        }
    }

    @Override
    public void exportProduct(InventoryRequest request) {

        try {
            Product product = productRepository.findBySku(
                    request.getSku()
            ).orElseThrow(
                    () -> {
                        log.warn(
                                "Không tìm thấy SKU={}",
                                request.getSku()
                        );
                        return new RuntimeException();
                    }
            );

            keeperRepository.findById(
                    request.getKeeperId()
            ).orElseThrow(
                    () -> {
                        log.warn(
                                "Không tìm thấy nhân viên kho id={}",
                                request.getKeeperId()
                        );
                        return new RuntimeException();
                    }
            );

            if (product.getQuantity()
                    < request.getQuantity()) {

                log.warn(
                        "Xuất kho vượt tồn kho sku={} tồn={} yêu cầu={}",
                        request.getSku(),
                        product.getQuantity(),
                        request.getQuantity()
                );

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportStock(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Xuất kho thành công sku={} quantity={}",
                    request.getSku(),
                    request.getQuantity()
            );

        } catch (DataAccessException e) {
            log.error(
                    "Database Error",
                    e
            );
            throw e;
        }
    }

    @Override
    public List<Product> lowStock() {

        try {
            return productRepository
                    .findByQuantityLessThan(5L);
        } catch (DataAccessException e) {
            log.error(
                    "Database Error",
                    e
            );
            throw e;
        }
    }
}

