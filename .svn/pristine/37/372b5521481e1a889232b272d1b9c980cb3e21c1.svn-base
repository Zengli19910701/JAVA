package com.example.demo.check.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.check.entity.InspectionSheet;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface InspectionSheetService extends IBaseService<InspectionSheet> {
    IPage<InspectionSheet> queryInspectionSheetList(Page<InspectionSheet> page, String search);

}