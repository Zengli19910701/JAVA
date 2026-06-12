package com.example.demo.technology.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.technology.entity.BomManagement;
import com.example.demo.technology.mapper.BomManagemenSfMapper;
import com.example.demo.technology.model.ProductionSfBomModel;
import com.example.demo.technology.model.ProductionSfTreeBomModel;
import com.example.demo.technology.service.IBomManagementSfService;
import com.example.demo.technology.util.FindsBomTreeChildrenUtil;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description: 生产Bom管理    BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Date:   2020-02-11
 * @Version: V1.0
 */
@Service
public class BomManagementSfServiceImpl extends ServiceImpl<BomManagemenSfMapper, BomManagement> implements IBomManagementSfService {



    public List<ProductionSfTreeBomModel> queryProductionBomTreeList(String orderId) {
        List<ProductionSfBomModel> list = baseMapper.queryProductionBomModelList(orderId);
        // ProductionBomTreeModel
        List<ProductionSfTreeBomModel> listResult = FindsBomTreeChildrenUtil.wrapTreeDataToTreeList2(list);
        int i=0;
        return listResult;
    }

    @Override
    public List<String> queryBomChildren(String bomId, String orderId) {
        return baseMapper.queryBomChildren(bomId,orderId);
    }

    @Override
    public Boolean queryBomChildrenExistByBoomIdandOrder(String bomId, String orderId) {
        return  baseMapper.queryBomChildrenExistByBoomIdandOrder(bomId,orderId);
    }


//    public List<String> queryDeepVehicleTableList(String id) {
//        List<ProductionBomModel> list = baseMapper.queryProductionBomModelList();
//        List<String> ist = FindsBomTreeChildrenUtil.deepDataIdList(list,id);
//        return ist;
//    }
}
