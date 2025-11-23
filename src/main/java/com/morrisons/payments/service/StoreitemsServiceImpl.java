package com.morrisons.payments.service;

import com.morrisons.payments.entity.Storeitems;
import com.morrisons.payments.repository.StoritemsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoreitemsServiceImpl implements StoreitemsService{

    @Autowired
    private StoritemsRepository storitemsRepository;

    @Override
    public List<Storeitems> getAllItems() {
        return (List<Storeitems>) storitemsRepository.findAll();
    }
}
