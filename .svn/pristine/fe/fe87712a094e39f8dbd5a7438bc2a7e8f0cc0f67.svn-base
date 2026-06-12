package com.example.demo.aps.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBasWorkcenter;
import com.example.demo.aps.model.ApsBasWorkcenterModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ApsBasWorkcenterService extends IBaseService<ApsBasWorkcenter> {
    //工作中心信息列表
    IPage<ApsBasWorkcenterModel> queryBasWorkcenterList(Page<ApsBasWorkcenterModel> page, String search);

    //获取所有带工作中心的部门信息
    List<ApsBasWorkcenterModel> getDeptListByAll();

    //获取部门的工作中心信息
    List<ApsBasWorkcenterModel> getWCByDeptNo(String deptno);
}
