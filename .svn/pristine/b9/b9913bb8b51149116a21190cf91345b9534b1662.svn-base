package com.example.demo.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuSczbDJ;
import com.example.demo.production.model.ManuSczbDJModel;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface ManuSczbDJService extends IBaseService<ManuSczbDJ> {
    //获取生产准备单件列表
    IPage<ManuSczbDJModel> getManuSczbDJList(Page<ManuSczbDJModel> page, String search, String deptcode);

    //根据派工单号，获取单件齐套分录详细信息
    List<ManuSczbDJModel> getManuDJQTList(String num);

    //根据ERPcode获取库位信息
    String getECardKWByERPcode(String ss);
}
