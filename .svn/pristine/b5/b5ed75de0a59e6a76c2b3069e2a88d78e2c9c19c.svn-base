package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuPG;
import com.example.demo.production.model.ManuPGModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ManuPGService extends IBaseService<ManuPG> {
    //获取派工人的派工单列表
    IPage<ManuPGModel> getManuPGByUserList(Page<ManuPGModel> page, String search,String dept);

    //获取本部门的派工单列表
    IPage<ManuPGModel> getManuPGByDeptList(Page<ManuPGModel> page, String search,String dc);
}
