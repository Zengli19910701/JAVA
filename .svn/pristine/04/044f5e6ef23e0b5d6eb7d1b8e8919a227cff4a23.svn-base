package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.model.ErpOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ErpOrderMapper extends BaseMapper<ErpOrder> {

    IPage<ErpOrderModel> queryErpOrderList(Page<ErpOrderModel> page, @Param("idList") List<String> idList, @Param("search") String search);

    ErpOrderModel findErpOrderInfo(String id);

}
