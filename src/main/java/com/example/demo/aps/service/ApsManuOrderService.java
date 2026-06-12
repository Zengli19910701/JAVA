package com.example.demo.aps.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsManuOrder;
import com.example.demo.aps.model.ApsManuOrderModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ApsManuOrderService extends IBaseService<ApsManuOrder> {
    //获取生产订单列表
    IPage<ApsManuOrderModel> getManuOrderList(Page<ApsManuOrderModel> page, String search);

    //获取单个生产订单详细信息
    ApsManuOrderModel getManuOrderByID(String id);

    //根据生产订单ID更新数量
    void updateQTY(String id, int qty);

    List<String> QueryDistProject();

    List<ApsManuOrderModel> queryBomTreeList(@Param("fprojectid") String fprojectid);

    List<ApsManuOrderModel> getManuOrderByBomseq(String bomseq,String ProjectId);
    IPage<ApsManuOrderModel> getManuBOMChildList(Page<ApsManuOrderModel> page, String search, String ChildBomorder,String ProjectId);

}
