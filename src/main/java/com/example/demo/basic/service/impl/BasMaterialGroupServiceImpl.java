package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasMaterialGroup;
import com.example.demo.basic.mapper.BasMaterialGroupMapper;
import com.example.demo.basic.model.BasMaterialGroupModel;
import com.example.demo.basic.service.BasMaterialGroupService;
import com.example.demo.basic.utils.FindMaterialGroupChildrenUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BasMaterialGroupServiceImpl extends BaseServiceImpl<BasMaterialGroupMapper,BasMaterialGroup> implements BasMaterialGroupService
{

    @Override
    public List<BasMaterialGroupModel> queryTree() {
        List<BasMaterialGroup> ist = baseMapper.queryMaterialGroupList();
        List<BasMaterialGroupModel> list = FindMaterialGroupChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }


    //物料分类：按level查询显示数据
    @Override
    public List<BasMaterialGroupModel> queryTreeLevel(String flevel) {
        List<BasMaterialGroup> ist = baseMapper.queryMaterialGroupListLevel(flevel);
//        List<BasMaterialGroupModel> list = FindMaterialGroupChildrenUtil.wrapTreeDataToTreeList(ist);
        List<BasMaterialGroupModel> list =new ArrayList<>();
        for (int i = 0; i < ist.size(); i++) {
            BasMaterialGroup basMaterialGroup = ist.get(i);
            list.add(new BasMaterialGroupModel(basMaterialGroup));
        }
        return list;
    }
    //物料分类：按fparentid查询显示数据
    @Override
    public List<BasMaterialGroupModel> queryTreeFparentid(String fparentid) {
        List<BasMaterialGroup> ist = baseMapper.queryMaterialGroupListFparentid(fparentid);
        List<BasMaterialGroupModel> list =new ArrayList<>();
        for (int i = 0; i < ist.size(); i++) {
            BasMaterialGroup basMaterialGroup = ist.get(i);
            list.add(new BasMaterialGroupModel(basMaterialGroup));
        }
        return list;
    }

    @Override
    public List<String> queryChildIdList(String id) {
        QueryWrapper<BasMaterialGroup> wrapper = new QueryWrapper<>();
        List<BasMaterialGroup> ist = this.list(wrapper);
        List<String> idList = FindMaterialGroupChildrenUtil.deepDataIdList(ist, id);
        return idList;
    }
}
