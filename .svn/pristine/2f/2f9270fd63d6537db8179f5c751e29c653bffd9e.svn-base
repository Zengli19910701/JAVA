package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.Package;
import com.example.demo.production.model.ErpOrderModel;
import com.example.demo.production.model.WorkOrderModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface PackageService extends IBaseService<Package> {
    IPage<Package> queryPackageList(Page<Package> page, List<String> idList, String search);

    Package getPackageInfo(String id);

    IPage<ErpOrderModel> queryErpOrderList(IPage<ErpOrderModel> page);
}