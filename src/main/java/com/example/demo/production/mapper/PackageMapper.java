package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.Package;
import com.example.demo.production.model.ErpOrderModel;
import com.example.demo.production.model.WorkOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PackageMapper extends BaseMapper<Package> {
    IPage<Package> queryPackageList(@Param("page") Page<Package> page, @Param("idList") List<String> idList, @Param("search") String search);

    Package getPackageInfo(@Param("id") String id);

    IPage<ErpOrderModel> queryErpOrderList(@Param("page") IPage<ErpOrderModel> page);
}

