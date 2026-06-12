package com.example.demo.production.flow.order;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.csicit.ace.common.pojo.domain.OrgOrganizationDO;
import com.csicit.ace.interfaces.service.IOrg;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.WipTask;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.WipTaskService;

import java.util.List;

public class TaskReceiveFinishListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener {
    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {
        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
//        ErpOrder instance = new ErpOrder();
//        instance.setId(taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey());
//        instance.setState("生产");
//        service.updateById(instance);

        String leaderId = taskCompletedEventArgs.getTaskInstance().getAssignee();
        IOrg iOrg = SpringContextUtils.getBean(IOrg.class);
        WipTaskService wipTaskService = SpringContextUtils.getBean(WipTaskService.class);


        OrgOrganizationDO depEntity = iOrg.getEntityDeptByUserId(leaderId);
        WipTask wipTask = new WipTask();
        wipTask.setState("派工");
        wipTask.setGroupId(depEntity.getId());
        wipTask.setGroupName(depEntity.getName());
        wipTaskService.update(wipTask, new QueryWrapper<WipTask>()
                .eq("erp_order_id", taskCompletedEventArgs.getTaskInstance().getFlowBusinessKey()));
    }
}
