package com.example.inventory.inventoryservice.controller;



import com.example.inventory.inventoryservice.dto.InventoryResposne;
import com.example.inventory.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {


    private final InventoryService inventoryService;
    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<InventoryResposne> isInStock(@RequestParam List<String> skuCode){

      return inventoryService.isInStock(skuCode);



    }



}
