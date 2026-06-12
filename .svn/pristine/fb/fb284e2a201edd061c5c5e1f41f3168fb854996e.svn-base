package com.example.demo.safaproduction.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.safaproduction.entity.wxddk;
import com.example.demo.safaproduction.model.wxddkModel;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface wxddkService extends IBaseService<wxddk> {
    //  月度危险点打卡信息表
    IPage<wxddkModel> queryWxddkList(Page<wxddkModel> page,wxddkModel searchModel);
    //  导出按条件搜索的所有数据
    List<wxddkModel> getAlltoExcel(wxddkModel searchModel);
}
