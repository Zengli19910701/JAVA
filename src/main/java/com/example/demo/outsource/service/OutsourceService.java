package com.example.demo.outsource.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.outsource.model.OutsourceInstorageModel;
import com.example.demo.outsource.model.OutsourceModel;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.TecVersion;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface OutsourceService extends IBaseService<BOM> {


    List<OutsourceModel> queryOutsource(String versionId);
    List<OutsourceInstorageModel> queryOutsourceInstorage(String orderNo);
}
