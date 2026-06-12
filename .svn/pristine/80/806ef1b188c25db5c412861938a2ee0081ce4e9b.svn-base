package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.model.BasKniftoolsModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface BasKniftoolsService extends IBaseService<BasKniftools> {
    //  刀工具信息列表
    IPage<BasKniftoolsModel> queryKniftoolList(Page<BasKniftoolsModel> page, String search);

    //  根据部门获取刀工具信息列表
    IPage<BasKniftoolsModel> queryKniftoolByDeptList(Page<BasKniftoolsModel> page, String search, String dept);

    //  工作中心选项列表
    List<Map<String, Object>> getworkcenter();

    //  查询单个刀工具及其条码信息
    BasKniftoolsModel queryToolById(String id);
}
