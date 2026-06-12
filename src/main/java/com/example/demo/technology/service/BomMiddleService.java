package com.example.demo.technology.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.BomMiddle;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.model.BOMModel;
import com.example.demo.technology.model.BomMiddleEntryModel;
import com.example.demo.technology.model.BomMiddleModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BomMiddleService extends IBaseService<BomMiddle> {

    //工艺的BOM树数据
    List<BomMiddleModel> queryBomMiddleTreeList(String fprojectid);

    //根据BOM ID获取直接下一级子BOM
    IPage<BomMiddleModel> getBOMChildList(Page<BomMiddleModel> page, String search, String fid);

    //根据BOM ID获取工艺信息
    IPage<BomMiddleEntryModel> getBOMPorcessList(Page<BomMiddleEntryModel> page, String search, String fid);
}