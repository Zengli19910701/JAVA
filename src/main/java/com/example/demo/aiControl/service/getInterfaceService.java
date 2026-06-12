package com.example.demo.aiControl.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.aiControl.entity.getInterface;
import com.example.demo.aiControl.model.getInterfaceModel;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.util.Date;

@Transactional
public interface getInterfaceService extends IBaseService<getInterface> {
    //接口信息列表
    IPage<getInterfaceModel> queryInterfaceDataList(Page<getInterfaceModel> page, String stime, String etime, String title) throws ParseException;

    //添加日志记录
    int insMesLogs(String title,String text,String note);
}
