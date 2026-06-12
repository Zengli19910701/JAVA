package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasKuAddress;
import com.example.demo.basic.mapper.BasKuAddressMapper;
import com.example.demo.basic.model.BasKuAddressModel;
import com.example.demo.basic.service.BasKuAddressService;
import org.springframework.stereotype.Service;

@Service
public class BasKuAddressServiceImpl extends BaseServiceImpl<BasKuAddressMapper, BasKuAddress> implements BasKuAddressService {
    @Override
    public IPage<BasKuAddressModel> getKuAddressList(Page<BasKuAddressModel> page, String search, String deptnum) {
        return baseMapper.getKuAddressList(page,search,deptnum);
    }
}
