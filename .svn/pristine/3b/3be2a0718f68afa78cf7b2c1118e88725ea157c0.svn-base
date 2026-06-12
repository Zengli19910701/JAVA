package com.example.demo.basic.service;


import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasMaterialGroup;
import com.example.demo.basic.model.BasMaterialGroupModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasMaterialGroupService extends IBaseService<BasMaterialGroup> {
    List<BasMaterialGroupModel> queryTree();
    //物料分类：按level查询显示数据
    List<BasMaterialGroupModel> queryTreeLevel(String flevel);
    //物料分类：按fparentid查询显示数据
    List<BasMaterialGroupModel> queryTreeFparentid(String fparentid);


    List<String> queryChildIdList(String id);
}
