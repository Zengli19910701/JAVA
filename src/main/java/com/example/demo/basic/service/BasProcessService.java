package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.model.BasProcessModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasProcessService extends IBaseService<BasProcess> {
    //  工序信息列表
    IPage<BasProcessModel> queryBasProcessList(Page<BasProcessModel> page,String search);

    //  所有工序信息列表
    List<BasProcess> getAllProcess();

    //根据工序编码获取工序名称
    String getMcByNum(String num);
}