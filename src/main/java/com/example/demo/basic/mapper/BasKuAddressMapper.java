package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasKuAddress;
import com.example.demo.basic.model.BasKuAddressModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface BasKuAddressMapper extends BaseMapper<BasKuAddress> {
    //  库位信息列表
    IPage<BasKuAddressModel> getKuAddressList(Page<BasKuAddressModel> page, @Param("search") String search
            , @Param("deptnum") String deptnum);
}
