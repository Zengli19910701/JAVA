package com.example.demo.production.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.model.ManuApartGYModel;
import com.example.demo.production.model.ManuProcessModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface ManuProcessMapper extends BaseMapper<ManuProcess> {

    //获取派工任务列表--查询所有
    IPage<ManuProcessModel> getAllManuProcessList(Page<ManuProcessModel> page,@Param("search") JSONObject search
                                                   , @Param("deptcode") String deptcode);

    //获取派工任务列表--按部门隔离
    IPage<ManuProcessModel> getManuProcessList(Page<ManuProcessModel> page,
                                               @Param("search") JSONObject search, @Param("deptcode") String deptcode);

    //获取单个派工任务信息
    ManuProcessModel getManuProcessByID(@Param("id") String id);

    //根据部门编码和用户编码查询派工任务
    IPage<ManuProcessModel> getManuProcListByNum(Page<ManuProcessModel> page,
                                                 @Param("search") JSONObject search,
                                                 @Param("deptcode") String deptcode,
                                                 @Param("usernum") String usernum);

    //根据设备编码获取最后占用该设备的单个派工任务信息
    Date getManuProcessByDevnum(@Param("laid") String laid,@Param("devnum") String devnum);

    //根据零件批次获取任务信息
    List<ManuApartGYModel> getApartGYByLJ(@Param("olcodice") String olcodice);

    //任务回滚
    void rollBackById(@Param("laid") String laid);

    //任务撤销计划时间
    void removeTimeById(@Param("laid") String laid);
}
