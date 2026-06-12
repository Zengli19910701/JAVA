package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuPGInfos;
import com.example.demo.production.model.ManuPGInfosModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ManuPGInfosService extends IBaseService<ManuPGInfos> {
    //获取派工单详细信息
    IPage<ManuPGInfosModel> getManuPGInfos(Page<ManuPGInfosModel> page,  String num);

    //根据派工单号，获取派工单分录详细信息
    List<ManuPGInfosModel> getPGInfosByNum(String num);
}
