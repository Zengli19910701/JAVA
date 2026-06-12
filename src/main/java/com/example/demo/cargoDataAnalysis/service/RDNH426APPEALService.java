package com.example.demo.cargoDataAnalysis.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.cargoDataAnalysis.entity.RDNH426APPEAL;
import com.example.demo.cargoDataAnalysis.model.RDNH426APPEALModel;

import javax.transaction.Transactional;

@Transactional
public interface RDNH426APPEALService extends IService<RDNH426APPEAL> {
     IPage<RDNH426APPEALModel> getAppealList(Page<RDNH426APPEALModel> page, String stime, String etime);
}
