package com.example.demo.production.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.model.ManuApartGYModel;
import com.example.demo.production.model.ManuProcessModel;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;

@Transactional
public interface ManuProcessService extends IBaseService<ManuProcess> {

    //获取派工任务列表--查询所有
    IPage<ManuProcessModel> getAllManuProcessList(Page<ManuProcessModel> page, JSONObject search, String deptcode);

    //获取派工任务列表 --按部门隔离
    IPage<ManuProcessModel> getManuProcessList(Page<ManuProcessModel> page, JSONObject search, String deptcode);

    //获取单个派工任务信息
    ManuProcessModel getManuProcessByID(String id);

    //根据部门编码和用户编码查询派工任务
    IPage<ManuProcessModel> getManuProcListByNum(Page<ManuProcessModel> page,JSONObject search,
                                                 String deptcode,String usernum);

    //根据设备编码获取最后占用该设备的单个派工任务信息
    Date getManuProcessByDevnum(String laid,String devnum);

    //根据零件批次获取任务信息
    List<ManuApartGYModel> getApartGYByLJ(String olcodice);

    //任务回滚
    void rollBackById( String laid);

    //任务撤销计划时间
    void removeTimeById( String laid);
}
