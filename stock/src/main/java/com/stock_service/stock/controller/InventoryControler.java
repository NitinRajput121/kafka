package com.stock_service.stock.controller;

import com.stock_service.stock.model.Inventory;
import com.stock_service.stock.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryControler {

    private final InventoryService inventoryService;

    @PostMapping("/create")
    public ResponseEntity<String> create(@RequestBody Inventory inventory){
        inventoryService.createInv(inventory);
        return ResponseEntity.ok("inventory created");
    }

}
