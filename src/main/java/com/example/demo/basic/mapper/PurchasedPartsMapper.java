package com.example.demo.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.basic.entity.BasInventory;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PurchasedPartsMapper extends BaseMapper<BasInventory> {

}
