package com.example.demo.production.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.production.entity.Package;
import com.example.demo.production.mapper.PackageMapper;
import com.example.demo.production.model.ErpOrderModel;
import com.example.demo.production.model.WorkOrderModel;
import com.example.demo.production.service.PackageService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageServiceImpl extends BaseServiceImpl<PackageMapper, Package> implements PackageService {
    public IPage<Package> queryPackageList(Page<Package> page, List<String> idList, String search) {
        return baseMapper.queryPackageList(page, idList, search);
    }

    public Package getPackageInfo(String id) {
        return baseMapper.getPackageInfo(id);
    }

    public IPage<ErpOrderModel> queryErpOrderList(IPage<ErpOrderModel> page) {
        return baseMapper.queryErpOrderList(page);
    }

}