package com.example.demo.production.flow.order;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.Node;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.NodeService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TecBomFinishListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener{
    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {
        NodeService nodeService = SpringContextUtils.getBean(NodeService.class);

        List<String> nodeNameList = new ArrayList<>();
        nodeNameList.add("BOM编制");

        Node node = new Node();
        node.setActualEndTime(new Date());
        nodeService.update(node, new QueryWrapper<Node>()
                .eq("joint_id", taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey())
        .in("node_name",nodeNameList));

    }
}
