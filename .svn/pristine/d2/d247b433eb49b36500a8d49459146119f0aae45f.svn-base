package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.WipPurchase;
import org.apache.ibatis.annotations.*;

public interface WipPurchaseMapper extends BaseMapper<WipPurchase> {

    Page<WipPurchase> getWipPurchases(Page<WipPurchase> page, String userId);

    @Select("SELECT * FROM WIP_PURCHASE WHERE ID=#{id}")
    @Results({
            @Result(property = "inventory",column = "inventory_id",
                    one=@One(select="com.example.demo.basic.mapper.BasInventoryMapper.selectById"))
    })
    WipPurchase getDetail(String id);
}
