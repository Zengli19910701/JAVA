package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.KnowledgeCategory;
import com.example.demo.device.mapper.KnowledgeCategoryMapper;
import com.example.demo.device.model.KnowledgeCategoryTreeModel;
import com.example.demo.device.service.KnowledgeCategoryService;
import com.example.demo.device.utils.FindsKnowledgeCategoryChildrenUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KnowledgeCategoryServiceImpl extends BaseServiceImpl<KnowledgeCategoryMapper, KnowledgeCategory> implements KnowledgeCategoryService {
    public List<KnowledgeCategoryTreeModel> queryTree() {
        QueryWrapper<KnowledgeCategory> queryWrapper = new QueryWrapper<KnowledgeCategory>()
//                .eq("hide_flag", "0")
                .orderByAsc("sort_path", "category_name");

        List<KnowledgeCategory> ist = this.list(queryWrapper);
        List<KnowledgeCategoryTreeModel> list = FindsKnowledgeCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    public List<String> queryChildIdList(String id) {
        QueryWrapper<KnowledgeCategory> wrapper = new QueryWrapper<>();
        List<KnowledgeCategory> ist = this.list(wrapper);
        List<String> idList = FindsKnowledgeCategoryChildrenUtil.deepDataIdList(ist, id);
        return idList;
    }
}