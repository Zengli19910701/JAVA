package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuNX;
import com.example.demo.production.model.ManuNXModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ManuNXService extends IBaseService<ManuNX> {
    //获取发起的内协申请单列表
    IPage<ManuNXModel> getManuNXList(Page<ManuNXModel> page, String search,  String deptcode);

    //获取接收的内协申请单列表
    IPage<ManuNXModel> getManuNXEDList(Page<ManuNXModel> page, String search,  String deptcode);
}
