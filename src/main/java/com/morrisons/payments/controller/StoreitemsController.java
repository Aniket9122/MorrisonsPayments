package com.morrisons.payments.controller;

import com.morrisons.payments.entity.Storeitems;
import com.morrisons.payments.service.StoreitemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StoreitemsController {

    @Autowired
    private StoreitemsService storeitemsService;

    @GetMapping("/getStoreItems")
    public List<Storeitems> getAllItems(){
        return storeitemsService.getAllItems();
    }
}
