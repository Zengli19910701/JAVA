package com.example.demo.check.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.entity.InspectionStandard;
import com.example.demo.check.model.InspectionStandardModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface InspectionStandardService extends IBaseService<InspectionStandard> {
    //检验标准 的列表
    IPage<InspectionStandardModel> queryInspectionStandardList(Page<InspectionStandardModel> page, List<String> idList, List<String> inspectionFlagList, String search);

    InspectionStandardModel findInspectionStandardInfo(String id);

}