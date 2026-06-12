package com.example.demo.aps.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aps.entity.ApsBasShift;
import com.example.demo.aps.model.ApsBasShiftModel;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface ApsBasShiftService extends IBaseService<ApsBasShift> {
    //  项目信息列表
    IPage<ApsBasShiftModel> queryApsBasShiftList(Page<ApsBasShiftModel> page, String search);
}
