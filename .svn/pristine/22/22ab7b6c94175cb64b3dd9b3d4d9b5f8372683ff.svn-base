package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ProOrder;
import com.example.demo.production.model.ProOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProOrderMapper extends BaseMapper<ProOrder> {
    //  生产订单列表
    IPage<ProOrderModel> queryProOrderList(Page<ProOrderModel> page, @Param("search") String search);

    //  生产订单列表:RigheCommessa+FCommesse
    IPage<ProOrderModel> queryProOrderListAll(Page<ProOrderModel> page, @Param("search") String search);
    List<ProOrderModel> queryProOrderListgetById(String id);
}
