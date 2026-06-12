package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.model.WipProblemModel;
import com.example.demo.station.entity.WipProblem;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface WipProblemService extends IBaseService<WipProblem> {
    //  问题反馈列表
    IPage<WipProblemModel> queryProblemList(Page<WipProblemModel> page, String stateFlag,String search);

}