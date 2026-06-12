package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasRouteInfo;
import com.example.demo.basic.mapper.BasRouteInfoMapper;
import com.example.demo.basic.model.BasRouteInfoModel;
import com.example.demo.basic.service.BasRouteInfoService;
import com.example.demo.basic.utils.FindsRouteChildrenUtil;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BasRouteInfoServiceImpl extends BaseServiceImpl<BasRouteInfoMapper, BasRouteInfo>
        implements BasRouteInfoService
{
    public List<BasRouteInfoModel> queryTree() {
        List<BasRouteInfo> ist = baseMapper.queryRouteTreeList();
        List<BasRouteInfoModel> list = FindsRouteChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    //  工序信息列表
    public IPage<BasRouteInfoModel> queryBasRouteInfoList(Page<BasRouteInfoModel> page, String search){
        return baseMapper.queryBasRouteInfoList(page, search);
    }
}
