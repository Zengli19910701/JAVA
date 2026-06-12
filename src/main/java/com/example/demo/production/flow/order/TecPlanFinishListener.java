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

public class TecPlanFinishListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener{
    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {
                ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        NodeService nodeService = SpringContextUtils.getBean(NodeService.class);

        System.out.println(taskCompletedEventArgs);
        ErpOrder instance = new ErpOrder();
        instance.setId(taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey());
        instance.setState("工艺编制");
        service.updateById(instance);

        List<String> nodeNameList = new ArrayList<>();
        nodeNameList.add("工艺");
        nodeNameList.add("BOM编制");
        nodeNameList.add("工艺编制");
        nodeNameList.add("图纸编制");

        Node node = new Node();
        node.setActualStartTime(new Date());
        nodeService.update(node, new QueryWrapper<Node>()
                .eq("joint_id", instance.getId())
        .in("node_name",nodeNameList));

    }
}
