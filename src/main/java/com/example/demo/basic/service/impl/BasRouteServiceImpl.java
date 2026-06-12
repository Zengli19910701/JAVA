package com.example.demo.basic.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.basic.entity.BasRoute;
import com.example.demo.basic.entity.BasRouteDetail;
import com.example.demo.basic.mapper.BasRouteDetailMapper;
import com.example.demo.basic.mapper.BasRouteMapper;
import com.example.demo.basic.model.InventoryCategoryTreeModel;
import com.example.demo.basic.model.RouteProcessModel;
import com.example.demo.basic.service.BasInventoryCategoryService;
import com.example.demo.basic.service.BasRouteDetailService;
import com.example.demo.basic.service.BasRouteService;
import com.example.demo.basic.utils.FindsInventoryCategoryChildrenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class BasRouteServiceImpl extends BaseServiceImpl<BasRouteMapper, BasRoute> implements BasRouteService {

    @Autowired
    BasRouteDetailService basRouteDetailService;
    @Autowired
    BasInventoryCategoryService basInventoryCategoryService;
    @Autowired
    BasRouteDetailMapper basRouteDetailMapper;

    public List<InventoryCategoryTreeModel> queryTree() {
        QueryWrapper<BasInventoryCategory> queryWrapper = new QueryWrapper<BasInventoryCategory>()
                .eq("hide_flag", "0")
                .orderByAsc("sort_path", "category_name");
        List<BasInventoryCategory> ist = basInventoryCategoryService.list(queryWrapper);
        List<InventoryCategoryTreeModel> list = FindsInventoryCategoryChildrenUtil.wrapTreeDataToTreeList(ist);
        return list;
    }

    public boolean processMove(Map<String, Object> map) {
        String moveFlag = map.get("moveFlag").toString();
        String routeDetailId = map.get("id").toString();
        BasRouteDetail basRouteDetail = basRouteDetailService.getById(map.get("id").toString());
        String routeId = basRouteDetail.getBrid();
        String sequence = basRouteDetail.getSequence().toString();
        if (moveFlag.equals("-1")) {
            basRouteDetailMapper.sideProcessSequenceReduceOne(routeId, sequence);
            basRouteDetailMapper.nowProcessSequencePlusOne(routeDetailId);
            return true;
        } else if (moveFlag.equals("1")) {
            basRouteDetailMapper.sideProcessSequencePlusOne(routeId, sequence);
            basRouteDetailMapper.nowProcessSequenceReduceOne(routeDetailId);
            return true;
        } else {
            return false;
        }
    }

    public List<BasRoute> queryBasRouteList(Map<String, Object> map) {
        String firstDataId = map.get("firstDataId").toString();
//        String search = params.get("search").toString();
        //将树的子ID封装成 idList
        QueryWrapper<BasInventoryCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("hide_flag", "0");

        List<BasInventoryCategory> ist = basInventoryCategoryService.list(wrapper);
        List<String> idList = FindsInventoryCategoryChildrenUtil.deepDataIdList(ist, firstDataId);

        QueryWrapper<BasRoute> queryWrapper = new QueryWrapper<BasRoute>()
//                .orderByAsc("code")
//                .and(StringUtils.isNoneBlank(search),i -> i.like("code", search).or().like("inventory_name", search))
//                只选择所选项的数据
//                .eq(StringUtils.isNotBlank(firstDataId),"category_id",firstDataId)
//                选择所选项的数据及其子数据
                .in(StringUtils.isNoneBlank(firstDataId), "category_id", idList);
        List<BasRoute> list = this.list(queryWrapper);
        return list;
    }


    public IPage<RouteProcessModel> queryRouteProcessList(Page<RouteProcessModel> page, String search, String routeId) {
        return basRouteDetailMapper.queryRouteProcessList(page, search, routeId);
    }

    public boolean addRouteProcess(Map<String, Object> params) {
        String basRouteId = params.get("routeId").toString();
        String ids = params.get("processIds").toString();
        String isInsert = params.get("isInsert").toString();
        List<String> list = Arrays.asList(ids.split(","));
        String listNum = String.valueOf(list.size());
        Integer frontSequence;
        Integer maxSequence = basRouteDetailService.findMaxSequenceByRouteId(basRouteId);
        if (isInsert.equals("1")) {
            frontSequence = Integer.parseInt(params.get("sequence").toString());
            basRouteDetailService.largeProcessSequencePlusN(basRouteId, frontSequence.toString(), listNum);
        } else {
            frontSequence = maxSequence;
        }
        try {
            for (String dou : list) {
                BasRouteDetail instance = new BasRouteDetail();
                instance.setBrid(basRouteId);
                instance.setId(dou);
                instance.setSequence(++frontSequence);
                basRouteDetailService.save(instance);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
    }

    public boolean deleteProcess(String[] ids) {
        try {
            String[] list = ids;
            for (String dou : list) {
                BasRouteDetail basRouteDetail = basRouteDetailService.getById(dou);
                String routeId = basRouteDetail.getBrid();
                String sequence = basRouteDetail.getSequence().toString();
                basRouteDetailService.removeById(dou);
                basRouteDetailService.largeProcessSequenceReduceOne(routeId, sequence);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return false;
        }
    }

}
