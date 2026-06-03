package com.bai03.service;

import com.bai03.dto.InventoryRequest;
import com.bai03.entity.Product;

import java.util.List;

public interface InventoryService {

    void importProduct(InventoryRequest request);

    void exportProduct(InventoryRequest request);

    List<Product> lowStock();
}

