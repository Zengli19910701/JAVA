package com.example.demo.basic.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasWorkcenter;
import com.example.demo.basic.model.BasWorkcenterModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasWorkcenterService extends IBaseService<BasWorkcenter> {
    //工作中心信息列表
    IPage<BasWorkcenterModel> queryBasWorkcenterList(Page<BasWorkcenterModel> page, String search);

    //获取所有带工作中心的部门信息
    List<BasWorkcenterModel> getDeptListByAll();

    //获取部门的工作中心信息
    List<BasWorkcenterModel> getWCByDeptNo(String deptno);

    IPage<BasWorkcenterModel> queryCheckDeviceList(Page<BasWorkcenterModel> page, @Param("basdevnum") String basdevnum, @Param("search") String search);
}
