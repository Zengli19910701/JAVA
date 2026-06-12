package com.example.demo.erp.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.erp.entity.HandlQR;
import com.example.demo.erp.model.HandlQRModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface HandlQRService extends IBaseService<HandlQR> {
    IPage<HandlQRModel> getHandlQRList(Page<HandlQRModel> page, String search);
}
