package com.example.demo.device.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.device.entity.KnowledgeCategory;
import com.example.demo.device.model.KnowledgeCategoryTreeModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface KnowledgeCategoryService extends IBaseService<KnowledgeCategory> {
    List<KnowledgeCategoryTreeModel> queryTree();

    List<String> queryChildIdList(String id);
}