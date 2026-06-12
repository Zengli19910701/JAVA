package com.example.demo.equipmentmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.equipmentmanage.entity.main;
import com.example.demo.equipmentmanage.model.mainModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface mainService extends IBaseService<main>{
    //  设备保养信息表
    IPage<mainModel> querymainList(Page<mainModel> page, mainModel search);
    //  导出按条件搜索的所有数据
    List<mainModel> getAlltoExcel(mainModel searchModel);
}
