package com.example.demo.production.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.FlowInstance;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.aps.service.IApsDhtService;
import com.example.demo.config.service.EncodingRuleService;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.Node;
import com.example.demo.production.entity.Offer;
import com.example.demo.production.mapper.ErpOrderMapper;
import com.example.demo.production.model.ErpOrderModel;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.NodeService;
import com.example.demo.production.service.OfferService;
import com.example.demo.production.service.ScBOMService;
import com.example.demo.technology.service.BOMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ErpOrderServiceImpl extends BaseServiceImpl<ErpOrderMapper, ErpOrder> implements ErpOrderService {
    @Autowired
    ErpOrderService erpOrderService;
    @Autowired
    BOMService bomService;
    @Autowired
    private IApsDhtService apsDhtService;
    @Autowired
    EncodingRuleService encodingRuleService;
    @Autowired
    ScBOMService scBOMService;
    @Autowired
    OfferService offerService;
    @Autowired
    NodeService nodeService;
    @Autowired
    BpmManager bpmManager;

    public IPage<ErpOrderModel> queryErpOrderList(Page<ErpOrderModel> page, List<String> idList, String search) {
        return baseMapper.queryErpOrderList(page, idList, search);
    }


    public boolean addErpOrder(JSONObject jsonObject) {
        String addFlag = jsonObject.getString("addFlag");
        ErpOrder erpOrder = JSON.parseObject(jsonObject.getString("instance"),ErpOrder.class);
        //添加供货商信息
        List<Offer> addOrUpdateRecords = JSON.parseArray(jsonObject.getString("insertRecords"), Offer.class);
        addOrUpdateRecords.addAll(JSON.parseArray(jsonObject.getString("updateRecords"), Offer.class));
        List<Offer> removeRecords = JSON.parseArray(jsonObject.getString("removeRecords"), Offer.class);
        if (addOrUpdateRecords.size() > 0) {
            offerService.saveOrUpdateBatch(addOrUpdateRecords);
        }
        if (removeRecords.size() > 0) {
            offerService.removeByIds(removeRecords.stream().map(Offer::getId).collect(Collectors.toList()));
        }
        //添加节点信息
        List<Node> addOrUpdateRecords1 = JSON.parseArray(jsonObject.getString("insertRecords1"), Node.class);
        addOrUpdateRecords1.addAll(JSON.parseArray(jsonObject.getString("updateRecords1"), Node.class));
        List<Node> removeRecords1 = JSON.parseArray(jsonObject.getString("removeRecords1"), Node.class);
        if (addOrUpdateRecords1.size() > 0) {
            nodeService.saveOrUpdateBatch(addOrUpdateRecords1);
        }
        if (removeRecords1.size() > 0) {
            nodeService.removeByIds(removeRecords1.stream().map(Node::getId).collect(Collectors.toList()));
        }
        //新的订单在编织申请时候先隐藏
//        erpOrder.setHideFlag(1);
        erpOrder.setState("订单编制");
        erpOrder.setCreateTime(new Date());
        erpOrder.setCreateUserId(securityUtils.getCurrentUserId());
        erpOrder.setCreateUserName(securityUtils.getCurrentUser().getRealName());
        erpOrder.setRemainQty(erpOrder.getQty());
        erpOrderService.saveOrUpdate(erpOrder);
        if (addFlag.equals("1")) {
            List<Node> nodeList = new ArrayList<>();

            /**
             * 添加工艺节点
             */
            Node node1 = new Node();
            node1.setId(UUID.randomUUID().toString());
            node1.setNodeName("工艺");
            node1.setParentId("0");
            node1.setSequence(1);
            node1.setJointId(erpOrder.getId());
            nodeList.add(node1);
            //添加工艺下级节点
            Node node11 = new Node();
            node11.setJointId(erpOrder.getId());
            node11.setNodeName("项目策划");
            node11.setSequence(11);
            node11.setParentId(node1.getId());
            nodeList.add(node11);

            Node node12 = new Node();
            node12.setJointId(erpOrder.getId());
            node12.setNodeName("电气工艺");
            node12.setSequence(12);
            node12.setParentId(node1.getId());
            nodeList.add(node12);

            Node node13 = new Node();
            node13.setJointId(erpOrder.getId());
            node13.setNodeName("结构工艺");
            node13.setSequence(13);
            node13.setParentId(node1.getId());
            nodeList.add(node13);

            Node node14 = new Node();
            node14.setJointId(erpOrder.getId());
            node14.setNodeName("BOM编制");
            node14.setSequence(14);
            node14.setParentId(node1.getId());
            nodeList.add(node14);

            Node node15 = new Node();
            node15.setJointId(erpOrder.getId());
            node15.setNodeName("工艺评定");
            node15.setSequence(13);
            node15.setParentId(node1.getId());
            nodeList.add(node15);


            /**
             * 添加采购节点
             */
            Node node2 = new Node();
            node2.setId(UUID.randomUUID().toString());
            node2.setNodeName("采购");
            node2.setJointId(erpOrder.getId());
            node2.setSequence(2);
            node2.setParentId("0");
            nodeList.add(node2);

            Node node21 = new Node();
            node21.setNodeName("订单梳理");
            node21.setJointId(erpOrder.getId());
            node21.setSequence(21);
            node21.setParentId(node2.getId());
            nodeList.add(node21);

            Node node22 = new Node();
            node22.setNodeName("执行采购");
            node22.setJointId(erpOrder.getId());
            node22.setSequence(22);
            node22.setParentId(node2.getId());
            nodeList.add(node22);

            Node node23 = new Node();
            node23.setNodeName("标准件到货入库");
            node23.setJointId(erpOrder.getId());
            node23.setSequence(23);
            node23.setParentId(node2.getId());
            nodeList.add(node23);

            Node node24 = new Node();
            node24.setNodeName("非标准件到货入库");
            node24.setJointId(erpOrder.getId());
            node24.setSequence(23);
            node24.setParentId(node2.getId());
            nodeList.add(node24);

            Node node25 = new Node();
            node25.setNodeName("成本归集");
            node25.setJointId(erpOrder.getId());
            node25.setSequence(24);
            node25.setParentId(node2.getId());
            nodeList.add(node25);

            /**
             * 添加生产节点
             */
            Node node3 = new Node();
            node3.setId(UUID.randomUUID().toString());
            node3.setNodeName("生产");
            node3.setJointId(erpOrder.getId());
            node3.setSequence(3);
            node3.setParentId("0");
            nodeList.add(node3);

            Node node31 = new Node();
            node31.setNodeName("装配");
            node31.setJointId(erpOrder.getId());
            node31.setSequence(31);
            node31.setParentId(node3.getId());
            nodeList.add(node31);

            Node node32 = new Node();
            node32.setNodeName("接线");
            node32.setJointId(erpOrder.getId());
            node32.setSequence(32);
            node32.setParentId(node3.getId());
            nodeList.add(node32);

            Node node33 = new Node();
            node33.setNodeName("调试");
            node33.setJointId(erpOrder.getId());
            node33.setSequence(33);
            node33.setParentId(node3.getId());
            nodeList.add(node33);

            Node node4 = new Node();
            node4.setId(UUID.randomUUID().toString());
            node4.setNodeName("报验");
            node4.setJointId(erpOrder.getId());
            node4.setSequence(4);
            node4.setParentId("0");
            nodeList.add(node4);

            Node node41 = new Node();
            node41.setId(UUID.randomUUID().toString());
            node41.setNodeName("报验准备");
            node41.setJointId(erpOrder.getId());
            node41.setSequence(41);
            node41.setParentId(node4.getId());
            nodeList.add(node41);

            Node node42 = new Node();
            node42.setId(UUID.randomUUID().toString());
            node42.setNodeName("提交报验");
            node42.setJointId(erpOrder.getId());
            node42.setSequence(42);
            node42.setParentId(node4.getId());
            nodeList.add(node42);

            Node node43 = new Node();
            node43.setId(UUID.randomUUID().toString());
            node43.setNodeName("提交报验");
            node43.setJointId(erpOrder.getId());
            node43.setSequence(43);
            node43.setParentId(node4.getId());
            nodeList.add(node43);

            Node node44 = new Node();
            node44.setId(UUID.randomUUID().toString());
            node44.setNodeName("报验反馈");
            node44.setJointId(erpOrder.getId());
            node44.setSequence(44);
            node44.setParentId(node4.getId());
            nodeList.add(node44);

            nodeService.saveBatch(nodeList);

            FlowInstance application = bpmManager.createFlowInstanceByCode("orderAddApplication", erpOrder.getId());
            if (application.getId().length() > 0) {
                return true;
            } else {
                throw new RuntimeException();
            }
        }
        return true;
    }

    public boolean orderCarryOut(String erpOrderId) {
        return true;
    }

    public ErpOrderModel findErpOrderInfo(String id) {
        return baseMapper.findErpOrderInfo(id);
    }

}
