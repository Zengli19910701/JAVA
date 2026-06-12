package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.aps.entity.ApsManuOrder;
import com.example.demo.aps.model.ApsManuOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ApsManuOrderMapper extends BaseMapper<ApsManuOrder>
{
    //获取生产订单列表
    IPage<ApsManuOrderModel> getManuOrderList(Page<ApsManuOrderModel> page, @Param("search") String search);

    //获取单个生产订单详细信息
    ApsManuOrderModel getManuOrderByID(@Param("id") String id);
    //获取单个生产订单详细信息
    List<ApsManuOrderModel> getManuOrderByBomseq(@Param("bomseq") String bomseq,@Param("ProjectId") String ProjectId);
    //根据生产订单ID更新数量
    void updateQTY(@Param("id") String id, @Param("qty") int qty);

    List<String> QueryDistProject();

    List<ApsManuOrderModel> queryBomTreeList(@Param("fprojectid") String fprojectid);

    IPage<ApsManuOrderModel> getManuBOMChildList(Page<ApsManuOrderModel> page, String search, @Param("ChildBomorder") String ChildBomorder,@Param("ProjectId") String ProjectId);
}
