package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasKuAddress;
import com.example.demo.basic.model.BasKuAddressModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasKuAddressService  extends IBaseService<BasKuAddress> {
    //  库位信息列表
    IPage<BasKuAddressModel> getKuAddressList(Page<BasKuAddressModel> page,String search,String deptnum);
}
