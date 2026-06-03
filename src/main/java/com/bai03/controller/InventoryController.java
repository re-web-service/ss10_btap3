package com.bai03.controller;

import com.bai03.dto.InventoryRequest;
import com.bai03.entity.Product;
import com.bai03.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public ResponseEntity<String> importStock(
            @RequestBody InventoryRequest request
    ) {

        inventoryService.importProduct(request);

        return ResponseEntity.ok("Import Success");
    }

    @PostMapping("/export")
    public ResponseEntity<String> exportStock(
            @RequestBody InventoryRequest request
    ) {

        inventoryService.exportProduct(request);

        return ResponseEntity.ok("Export Success");
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {

        return inventoryService.lowStock();
    }
}

