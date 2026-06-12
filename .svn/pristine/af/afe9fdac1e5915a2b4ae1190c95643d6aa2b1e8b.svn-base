package com.example.demo.dataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.dataAnalysis.entity.ZDData;
import com.example.demo.dataAnalysis.model.ZDDataModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ZDDataService extends IBaseService<ZDData> {
    IPage<ZDDataModel> getLastWeekData(Page<ZDDataModel> page, long ts);
}
