package com.example.demo.production.service;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.model.ManuApartsModel;
import com.example.demo.production.model.ManuOrderModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface ManuOrderService extends IBaseService<ManuOrder> {
    //获取生产订单列表
    IPage<ManuOrderModel> getManuOrderList(Page<ManuOrderModel> page, JSONObject search, String deptcode);

    IPage<ManuOrderModel> getManuOrderListadmin(Page<ManuOrderModel> page, JSONObject search);

    //获取单个生产订单详细信息
    ManuOrderModel getManuOrderByID(String id);

    //调用接口代码设备任务状态信息
    List<Map<String, Object>> getInfo(String laId);

    //根据项目信息获取零件信息
    List<ManuApartsModel> getApartByProject(String pronum);

    int insOrderJobs(String newolcodice, String badqty, String oldolcodice);

    int insBom(String badqty, String newolcodice, String oldolcodice);

    int insLafafm(String userId, String newolcodice, String oldolcodice);

    int insLapartOpInfo(String newolcodice, String oldolcodice);
}
