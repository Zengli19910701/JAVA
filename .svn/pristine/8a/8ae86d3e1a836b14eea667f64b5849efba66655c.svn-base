package com.example.demo.equipmentmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.equipmentmanage.entity.faultTask;
import com.example.demo.equipmentmanage.model.faultTaskModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface faultTaskService extends IBaseService<faultTask> {
    //  设备故障信息表
    IPage<faultTaskModel> queryfaultTaskList(Page<faultTaskModel> page, faultTaskModel search);
    //  导出按条件搜索的所有数据
    List<faultTaskModel> getAlltoExcel(faultTaskModel searchModel);
}
