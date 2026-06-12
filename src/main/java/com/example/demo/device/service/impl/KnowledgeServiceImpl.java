package com.example.demo.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.device.entity.Knowledge;
import com.example.demo.device.entity.KnowledgeCategory;
import com.example.demo.device.mapper.KnowledgeMapper;
import com.example.demo.device.model.KnowledgeCategoryTreeModel;
import com.example.demo.device.service.KnowledgeCategoryService;
import com.example.demo.device.service.KnowledgeService;
import com.example.demo.device.utils.FindsKnowledgeCategoryChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class KnowledgeServiceImpl extends BaseServiceImpl<KnowledgeMapper, Knowledge> implements KnowledgeService {
    @Autowired
    KnowledgeCategoryService knowledgeCategoryService;

    public List<KnowledgeCategoryTreeModel> queryTree() {
        QueryWrapper<KnowledgeCategory> queryWrapper = new QueryWrapper<KnowledgeCategory>()
                .eq("hide_flag", "0");
        List<KnowledgeCategory> ist = knowledgeCategoryService.list(queryWrapper);
        List<KnowledgeCategoryTreeModel> list = FindsKnowledgeCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    public IPage<Knowledge> queryKnowledgeList(Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String firstDataId = params.get("firstDataId").toString();
        String search = params.get("search").toString();
        //将树的子ID封装成 idList
        QueryWrapper<KnowledgeCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");

        List<KnowledgeCategory> ist = knowledgeCategoryService.list(wrapper);
        List<String> idList = FindsKnowledgeCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        Page<Knowledge> page = new Page<>(current, size);
        QueryWrapper<Knowledge> queryWrapper = new QueryWrapper<Knowledge>()
                .orderByAsc("create_time")
                .and(StringUtils.isNoneBlank(search), i -> i.like("description", search)
                        .or().like("treatment", search)
                        .or().like("key_word",search))
//                只选择所选项的数据
//                .eq(StringUtils.isNotBlank(firstDataId),"category_id",firstDataId)
//                选择所选项的数据及其子数据
                .in(StringUtils.isNotEmpty(firstDataId),"category_id", idList);
        System.out.println(idList);
        IPage list = this.page(page, queryWrapper);
        return list;
    }

}
