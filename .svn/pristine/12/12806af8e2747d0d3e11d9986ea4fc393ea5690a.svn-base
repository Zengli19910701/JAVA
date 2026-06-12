package com.example.demo.production.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ScSection;
import com.example.demo.production.model.ScSectionModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ScSectionService extends IBaseService<ScSection> {
    //通过工作单号查找 不同的工段ID
    List<String> querySectionIdListByWorkOrderId(String workOrderId);

    //通过工单号查出工段信息
    List<ScSectionModel> querySectionListByWorkOrderId(String workOrderId);

}