package com.example.demo.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.Knowledge;
import com.example.demo.device.model.KnowledgeCategoryTreeModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Transactional
public interface KnowledgeService extends IBaseService<Knowledge> {
    List<KnowledgeCategoryTreeModel> queryTree();

    IPage<Knowledge> queryKnowledgeList(Map<String, Object> map);
}