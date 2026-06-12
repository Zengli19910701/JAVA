package com.example.demo.equipmentmanage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.equipmentmanage.entity.xtjs;
import com.example.demo.equipmentmanage.model.xtjsModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface xtjsService  extends IBaseService<xtjs> {
    //  系统计算的上月工时统计信息
    IPage<xtjsModel> queryXTJSList(Page<xtjsModel> page, xtjsModel search);
}
