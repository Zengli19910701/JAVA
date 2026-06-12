package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.model.MaterialQCodeModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface StLostocktotalsService extends IBaseService<StLostocktotals> {

}
