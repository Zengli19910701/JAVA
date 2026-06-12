package com.example.demo.storage.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.entity.StStocktotals;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface StStocktotalsService extends IBaseService<StStocktotals> {

}
