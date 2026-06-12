package com.example.demo.basic.service.impl;

import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasInventory;
import com.example.demo.basic.mapper.PurchasedPartsMapper;
import com.example.demo.basic.service.PurchasedPartsService;
import org.springframework.stereotype.Service;


@Service
public class PurchasedPartsServiceImpl extends BaseServiceImpl<PurchasedPartsMapper, BasInventory> implements PurchasedPartsService {
}
