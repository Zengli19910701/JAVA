package com.example.demo.check.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.entity.Unqualified;
import com.example.demo.check.model.UnqualifiedModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface UnqualifiedService extends IBaseService<Unqualified> {
    //  不合格审理列表
    IPage<UnqualifiedModel> queryUnqualifiedList(Page<UnqualifiedModel> page, Integer stateFlag, String search);
}