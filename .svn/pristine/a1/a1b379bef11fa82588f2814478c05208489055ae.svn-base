package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasWcDevice;
import com.example.demo.basic.model.BasWcDeviceModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface BasWcDeviceService extends IBaseService<BasWcDevice> {
    //工作中心与设备信息列表
    IPage<BasWcDeviceModel> queryWcDeviceList(Page<BasWcDeviceModel> page, String search);
    //  通过id查找工作中心与设备信息
    List<BasWcDeviceModel> queryWcDeviceByid(String id);
    //通过工作中心编号查找设备信息
    List<BasWcDeviceModel> getDevsByWCNO(Page<BasWcDeviceModel> page, String wcno);
}