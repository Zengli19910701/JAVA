package com.example.demo.aiControl.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aiControl.model.getInterfaceModel;
import com.example.demo.aiControl.service.getInterfaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;

@RestController
@RequestMapping("/getInterface")
public class getInterfaceController {

    @Autowired
    private getInterfaceService getIntsvr;

    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "stime") String stime,
                  @RequestParam(value = "etime") String etime,
                  @RequestParam(value = "title") String title) throws ParseException, UnsupportedEncodingException {
        Page<getInterfaceModel> page = new Page<>(current, size);
        //String type="";
        String type = java.net.URLDecoder.decode(title,"UTF-8");
//        //调用ERP-领料接口
//        if(title.contains("ERPgetmaterial"))
//        {
//            type ="ERP_领料";
//        }
//        else if(title.contains("subStituteMaterial"))
//        {//调用ERP-物料代用接口
//            type="ERP_物料代用";
//        }
//            else if(title.contains("barCode"))
//        {//条码管理
//            type="ERP_条码管理";
//        }
//        else if(title.contains("craftCoord"))
//        {//工艺指定外协
//            type="ERP_工艺指定外协";
//        }
//        else if(title.contains("backCoordnum"))
//        {//外协回传出厂数量
//            type="ERP_外协回传出厂数量";
//        }
//        else if(title.contains("putPlanOrder"))
//        {//计划订单投放
//            type="ERP_计划订单投放";
//        }
//        else if(title.contains("getMaApproval"))
//        {//获取领料审批结果
//            type="ERP_获取领料审批结果";
//        }
//        else if(title.contains("inCooper"))
//        {//内协委托单
//            type="ERP_内协委托单";
//        }
//        else if(title.contains("delMaterials"))
//        {//领料删除
//            type="ERP_领料删除";
//        }
//        else if(title.contains("diffBOM"))
//        {//BOM差异变更单
//            type="ERP_BOM差异变更单";
//        }
//        else if(title.contains("supplyPlan"))
//        {//供应计划
//            type="ERP_供应计划";
//        }
//        else if(title.contains("backMaterial"))
//        {//领料退料
//            type="ERP_领料退料";
//        }

        IPage<getInterfaceModel> pageList = getIntsvr.queryInterfaceDataList(page, stime,etime,type);

        return R.ok().put("page", pageList);
    }
}
