package com.example.demo.erp.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.erp.entity.HandlQR;
import com.example.demo.erp.mapper.HandlQRMapper;
import com.example.demo.erp.model.HandlQRModel;
import com.example.demo.erp.service.HandlQRService;
import org.springframework.stereotype.Service;

@Service
public class HandlQRServiceImpl extends BaseServiceImpl<HandlQRMapper, HandlQR> implements HandlQRService {
    @Override
    public IPage<HandlQRModel> getHandlQRList(Page<HandlQRModel> page, String search) {
        return baseMapper.getHandlQRList(page,search);
    }
}
