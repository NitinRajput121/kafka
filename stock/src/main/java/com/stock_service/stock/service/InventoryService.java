package com.stock_service.stock.service;

import com.stock_service.stock.model.Inventory;
import com.stock_service.stock.repo.InventoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepo inventoryRepo;

    public void createInv(Inventory inventory){
        System.out.println(inventory.getAvailable());


        inventoryRepo.save(inventory);
    }

}
