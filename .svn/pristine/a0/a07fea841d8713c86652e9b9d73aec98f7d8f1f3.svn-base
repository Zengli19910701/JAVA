package com.example.demo.production.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.model.ManuApartsModel;
import com.example.demo.production.model.ManuOrderModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ManuOrderMapper extends BaseMapper<ManuOrder> {
    //获取生产订单列表
    IPage<ManuOrderModel> getManuOrderList(Page<ManuOrderModel> page, @Param("search") JSONObject search
            , @Param("deptcode") String deptcode);

    IPage<ManuOrderModel> getManuOrderListadmin(Page<ManuOrderModel> page, @Param("search") JSONObject search);

    //获取单个生产订单详细信息
    ManuOrderModel getManuOrderByID(@Param("id") String id);

    //调用接口代码设备任务状态信息
    List<Map<String, Object>> getInfo(@Param("laId") String laId);

    //根据项目信息获取零件信息
    List<ManuApartsModel> getApartByProject(@Param("pronum") String pronum);

    int insOrderJobs(@Param("newolcodice") String newolcodice, @Param("badqty") String badqty,
                        @Param("oldolcodice") String oldolcodice);

    int insBom(@Param("badqty") String badqty, @Param("newolcodice") String newolcodice,
                  @Param("oldolcodice") String oldolcodice);

    int insLafafm(@Param("userId") String userId, @Param("newolcodice") String newolcodice,
                     @Param("oldolcodice") String oldolcodice);

    int insLapartOpInfo(@Param("newolcodice") String newolcodice, @Param("oldolcodice") String oldolcodice);
}
