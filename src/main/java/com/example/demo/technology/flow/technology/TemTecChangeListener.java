package com.example.demo.technology.flow.technology;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.production.entity.ErpOrder;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.entity.PlanOrder;
import com.example.demo.production.service.ErpOrderService;
import com.example.demo.production.service.ManuOrderService;
import com.example.demo.production.service.NodeService;
import com.example.demo.production.service.PlanOrderService;
import com.example.demo.technology.entity.HisProdplan;
import com.example.demo.technology.entity.TecTempChanged;
import com.example.demo.technology.entity.TecVersion;
import com.example.demo.technology.service.HisProdplanService;
import com.example.demo.technology.service.TecTempChangedService;
import com.example.demo.technology.service.TecVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TemTecChangeListener implements com.csicit.ace.bpm.delegate.TaskCompletedListener {

    @Autowired
    TecTempChangedService tecTempChangedService;

    @Autowired
    PlanOrderService planOrderService;

    @Autowired
    ManuOrderService manuOrderService;

    @Autowired
    HisProdplanService hisProdplanService;

    @Override
    public void notify(TaskCompletedEventArgs taskCompletedEventArgs) {

        ErpOrderService service = SpringContextUtils.getBean(ErpOrderService.class);
        NodeService nodeService = SpringContextUtils.getBean(NodeService.class);
        String businessKey = taskCompletedEventArgs.getWfiFlow().getBusinessKey();
        //1.根据businessKey获取单据信息
        QueryWrapper<TecTempChanged> queryWrapper = new QueryWrapper<TecTempChanged>()
                .eq("id", businessKey)
                .select("changeformno", "olcodice");
        TecTempChanged tecTempChanged = tecTempChangedService.getOne(queryWrapper);
        String olcodice = tecTempChanged.getOlcodice();
        //2.更新生产订单表SC_PLANORDERS 获取最新版本
        // 保存生产订单历史数据表HIS_PRODPLAN
        QueryWrapper<PlanOrder> queryPlan = new QueryWrapper<PlanOrder>()
                .eq("scnum", olcodice);
        List<PlanOrder> listManuOrder = planOrderService.list(queryPlan);
        if(listManuOrder.size()>0){
            PlanOrder planOrder = listManuOrder.get(0);
            //获取当前生产订单版本号,保存生产订单历史数据表HIS_PRODPLAN
            //确定字段
            //更新当前生产订单版本号
        }


        //3.保存生产批次历史数据表HIS_MANUBATCHS
        //临时工艺变更生产批次无变化

        //4.保存工序历史数据表HIS_PROCESS

        //5.保存工序差异变更表HIS_PROCESSCHANGED

        //6.更新工序任务表(流程发起至结束过程中，工序状态发生变化)

        //7.新增历史备料表



        System.out.println(businessKey);
        System.out.println(taskCompletedEventArgs);

    }
}
