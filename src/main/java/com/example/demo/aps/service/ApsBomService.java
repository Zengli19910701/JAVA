package com.example.demo.aps.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBom;
import com.example.demo.aps.model.ApsBomEntryModel;
import com.example.demo.aps.model.ApsBomModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ApsBomService extends IBaseService<ApsBom> {

    //工艺的BOM树数据
    List<ApsBomModel> queryBomMiddleTreeList(String fprojectid);

    //根据BOM ID获取直接下一级子BOM
    IPage<ApsBomModel> getBOMChildList(Page<ApsBomModel> page, String search, String fid);

    //根据BOM ID获取工艺信息
    IPage<ApsBomEntryModel> getBOMPorcessList(Page<ApsBomEntryModel> page, String search, String fid);
}