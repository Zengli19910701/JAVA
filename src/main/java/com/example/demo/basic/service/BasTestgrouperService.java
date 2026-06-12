package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasTestgrouper;
import com.example.demo.basic.model.BasTestgrouperModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface BasTestgrouperService  extends IBaseService<BasTestgrouper> {
    //检验组人员信息列表
    IPage<BasTestgrouperModel> getPeopleByTGID(Page<BasTestgrouperModel> page, String tgid);
}
