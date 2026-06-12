package com.example.demo.basic.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasRoueteProcess;
import com.example.demo.basic.model.BasRoueteProcessModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@Transactional
public interface BasRoueteProcessService extends IBaseService<BasRoueteProcess>
{
    //工艺路线工序信息列表
    IPage<BasRoueteProcessModel> queryBasRoueteProcessList(Page<BasRoueteProcessModel> page, String search, String routeId);

    boolean processMove(Map<String, Object> map);

    boolean deleteProcess(String[] ids);

    //插入用 工序后移动 num 个值
    void largeProcessXHPlusN(String routeId, String sequence, String num);

    //删除工序中，比它大的序号都减一  （工序上移动）
    void largeProcessXHReduceOne(String routeId, String sequence);

    //增加工艺路线下的工序
    boolean addRouteProcess(@RequestBody Map<String, Object> params);

    //标记是否最后一道工序
    void markEndProcess(String routeId);

    //标记是否有备料
    void markMaterial( String routeId, String gxId,String bl);
}
