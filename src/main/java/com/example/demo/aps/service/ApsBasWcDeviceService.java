package com.example.demo.aps.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBasWcDevice;
import com.example.demo.aps.model.ApsBasDeviceModel;
import com.example.demo.aps.model.ApsBasWcDeviceModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface ApsBasWcDeviceService extends IBaseService<ApsBasWcDevice> {
    //工作中心与设备列表

    IPage<ApsBasWcDeviceModel> queryBasWorkcendevList(Page<ApsBasWcDeviceModel> page, String search);
    IPage<ApsBasDeviceModel> queryBasWorkcendevStaffList(Page<ApsBasDeviceModel> page, String basTeamId, String search);
//    List<ApsBasDeviceModel> queryBasWorkcendevByid(String id);
    List<ApsBasWcDevice> queryCDFM(String id);
    //新增一条记录
    void insertCDFM(String clcodice, String macodice);
}
