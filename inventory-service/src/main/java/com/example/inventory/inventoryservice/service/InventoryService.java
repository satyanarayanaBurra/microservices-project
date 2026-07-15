package com.example.inventory.inventoryservice.service;

import com.example.inventory.inventoryservice.dto.InventoryResposne;
import com.example.inventory.inventoryservice.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional(readOnly = true)
    public List<InventoryResposne> isInStock(List<String> skuCode) {
       List<InventoryResposne> inventoryResposnes =  inventoryRepository.findBySkuCodeIn(skuCode).stream().map(inventory-> InventoryResposne.builder()
                .skuCode(inventory.getSkuCode())
                .isInStock(inventory.getQuantity()>0).build()).toList();

       return inventoryResposnes;


    }

}
