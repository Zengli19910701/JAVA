package com.example.demo.djgl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.djgl.entity.Djcase;
import com.example.demo.djgl.model.DjcaseModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface DjcaseService extends IBaseService<Djcase> {
    //  党建案例文件列表
    IPage<DjcaseModel> queryDJcaseList(Page<DjcaseModel> page,DjcaseModel searchModel);
}
