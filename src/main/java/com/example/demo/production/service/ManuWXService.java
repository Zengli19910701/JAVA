package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuWX;
import com.example.demo.production.model.ManuWXModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ManuWXService extends IBaseService<ManuWX> {
    //获取发起的内协申请单列表默认升序
    IPage<ManuWXModel> getManuWXList(Page<ManuWXModel> page, String search, String deptcode);

    //查询所有外协申请列表默认升序
    IPage<ManuWXModel> getAllManuWXList(Page<ManuWXModel> page, String search);
}
