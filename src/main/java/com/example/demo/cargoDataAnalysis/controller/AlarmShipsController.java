package com.example.demo.cargoDataAnalysis.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.cargoDataAnalysis.entity.AlarmShips;
import com.example.demo.cargoDataAnalysis.model.AlarmShipsModel;
import com.example.demo.cargoDataAnalysis.service.AlarmShipsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/alarmShips")
public class AlarmShipsController {
    @Autowired
    private AlarmShipsService alarmShipsSvr;

//    @Autowired
//    private AlarmShipsS1Service alarmShipsS1Svr;

    @Autowired
    private SecurityUtils securityUtils;

    //请求指定船的报警信息-获取手机APP库里的数据
    @RequestMapping(value = "/alarmList", method = RequestMethod.GET)
    public R getalarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                          @RequestParam(value = "size", defaultValue = "18") Integer size,
                          @RequestParam(value = "stime") String stime,
                          @RequestParam(value = "etime") String etime,
                          @RequestParam(value = "shipname") String shipname)
    {
        Page<AlarmShipsModel> page = new Page<>(current, size);
        IPage<AlarmShipsModel> pageList = alarmShipsSvr.getAlarmList(page,shipname,stime,etime);
        return R.ok().put("page", pageList);
    }

    //岸基提交 确认，标记该报警信息状态
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody String id)
    {
        JSONObject jobj = JSON.parseObject(id);
        AlarmShips as=alarmShipsSvr.getById(jobj.getString("id"));
        if(as!=null)
        {
            String username=securityUtils.getCurrentUser().getRealName();
            as.setQrflag("1");
            as.setQrr(username);
            as.setQrdate(new Date());
            as.setState("0");
            alarmShipsSvr.updateById(as);
            //alarmShipsS1Svr.updateById(as);
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //批量确认
    @RequestMapping(value = "/setList", method = RequestMethod.PUT)
    public R setList(@RequestBody String idlist)
    {
        List<String> idList=(List<String>)JSON.parse(idlist);
        for(int i=0;i<idList.size();i++)
        {
            String id=idList.get(i);
            AlarmShips as=alarmShipsSvr.getById(id);
            if(as!=null)
            {
                String username=securityUtils.getCurrentUser().getRealName();
                as.setQrflag("1");
                as.setQrr(username);
                as.setQrdate(new Date());
                as.setState("0");
                alarmShipsSvr.updateById(as);
                //alarmShipsS1Svr.updateById(as);
            }
            else
            {
                return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
            }
        }
        return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
    }
}
