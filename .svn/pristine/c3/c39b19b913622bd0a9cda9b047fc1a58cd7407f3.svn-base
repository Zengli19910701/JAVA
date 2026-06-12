package com.example.demo.basic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasRouteInfo;
import com.example.demo.basic.model.BasRouteInfoModel;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface BasRouteInfoService extends IBaseService<BasRouteInfo>
{
    List<BasRouteInfoModel> queryTree();

    //工艺路线信息列表
    IPage<BasRouteInfoModel> queryBasRouteInfoList(Page<BasRouteInfoModel> page, String search);
}
