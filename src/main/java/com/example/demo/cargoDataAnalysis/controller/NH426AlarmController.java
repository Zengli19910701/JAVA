package com.example.demo.cargoDataAnalysis.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.cargoDataAnalysis.entity.Alarm426;
import com.example.demo.cargoDataAnalysis.entity.AlarmShips;
import com.example.demo.cargoDataAnalysis.entity.RdNH426YWA;
import com.example.demo.cargoDataAnalysis.model.Alarm426Model;
import com.example.demo.cargoDataAnalysis.service.Alarm426S1Service;
import com.example.demo.cargoDataAnalysis.service.Alarm426Service;
import com.example.demo.superTools.mqtt.Callback;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Slf4j
@RestController
@RequestMapping("/alarm426")
public class NH426AlarmController {
    @Autowired
    private Alarm426Service alarm426Svr;

//    @Autowired
//    private Alarm426S1Service alarm426S1Svr;

    //请求正在报警的数据
    @RequestMapping(value = "/alarmList", method = RequestMethod.GET)
    public R getalarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                          @RequestParam(value = "size", defaultValue = "18") Integer size,
                          @RequestParam(value = "stime") String stime,
                          @RequestParam(value = "etime") String etime)
    {
        RdNH426YWA ywa = Callback.rdNH426YWA;
        String sta="false";
        if(ywa!=null)
        {
            double p1wd=ywa.getCot1paveragetemp();
            double p1yl=ywa.getCot1ppressure();
            if(p1wd!=0||p1yl!=0)
            {
                sta="true";
            }
            else
            {
                sta="false";
            }
        }
        else
        {
            sta="false";
        }

        Page<Alarm426Model> page = new Page<>(current, size);
        IPage<Alarm426Model> pageList = alarm426Svr.getAlarmingList(page,stime,etime);
        //首页饼图数据
        QueryWrapper<Alarm426> queryWrapper=new QueryWrapper();
        queryWrapper.select("ALARMTYPE","count(1) AS NUM ")
               .eq("state","未处理")
                .groupBy("ALARMTYPE");
        List<Map<String, Object>> maps = alarm426Svr.listMaps(queryWrapper);
        return R.ok().put("page", pageList).put("chartData",maps).put("sta",sta).put("zj",Callback.rdNH426ZJ);
    }

    //请求所有报警信息
    @RequestMapping(value = "/allalarmList", method = RequestMethod.GET)
    public R getAllalarmList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                          @RequestParam(value = "size", defaultValue = "18") Integer size,
                          @RequestParam(value = "stime") String stime,
                          @RequestParam(value = "etime") String etime) {
        Page<Alarm426Model> page = new Page<>(current, size);
        IPage<Alarm426Model> pageList = alarm426Svr.getRDList(page,stime,etime);
        return R.ok().put("page", pageList);
    }

    //岸基提交 确认，标记该报警信息状态
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody String id)
    {
        JSONObject jobj = JSON.parseObject(id);
        Alarm426 alarminfo=alarm426Svr.getById(jobj.getString("id"));
        if(alarminfo!=null)
        {
            alarminfo.setQrdate(new Date());
            alarminfo.setQrflag("1");
            if (alarm426Svr.updateById(alarminfo)) {
                     return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
            else {
                return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
            }
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //删除该条报警信息
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<Alarm426> wrapper = new QueryWrapper<>();
        wrapper.in("alarmid", idList);
        if (alarm426Svr.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }

    @RequestMapping(value = "/alarmtype",method = RequestMethod.GET)
    public R getalarmtype() {

        Map<String, Object> msgMap = new HashMap<>();

        msgMap.put("m1",false);
        msgMap.put("m2",false);
        msgMap.put("m3",false);
        msgMap.put("m4",false);
        msgMap.put("m5",false);
        msgMap.put("m6",false);

        return R.ok(msgMap);
    }

    @RequestMapping(value = "/setAlarmDone", method = RequestMethod.GET)
    public R setAlarmDone()
    {
        QueryWrapper<Alarm426> awrap=new QueryWrapper<>();
        awrap.isNull("qrdate");
        List<Alarm426> alist=alarm426Svr.list(awrap);
        if(alist!=null&&alist.size()>0)
        {
            for(int i=0;i<alist.size();i++)
            {
                Alarm426 a=alist.get(i);
                a.setQrflag("1");
                a.setQrdate(new Date());
                alarm426Svr.updateById(a);
            }
        }
        return R.ok();
    }
//    @RequestMapping(value = "/video", method = RequestMethod.GET)
//    public R getLastVideo() {
//        String imgA = "";
//        String imgB = "";
//        String imgC = "";
//        String imgD = "";
//        String imgE = "";
//        String imgF = "";
//
//        Map<String, Object> imgMap = new HashMap<>();
//
//        imgA = Callback.imgA;
//
//        imgB = Callback.imgB;
//
//        imgC = Callback.imgC;
//
//        imgD = Callback.imgD;
//
//        imgE = Callback.imgE;
//
//        imgF = Callback.imgF;
//
//        if (!imgA.equals(null) && !imgA.isEmpty()) {
//            JSONObject rmA = JSON.parseObject(imgA);
//            JSONObject rmB = JSON.parseObject(imgB);
//            JSONObject rmC = JSON.parseObject(imgC);
//            JSONObject rmD = JSON.parseObject(imgD);
//            JSONObject rmE = JSON.parseObject(imgE);
//            JSONObject rmF = JSON.parseObject(imgF);
//
//            String title_str = "data:image/png;base64,";
//            String imgA_str = "";
//            String imgB_str = "";
//            String imgC_str = "";
//            String imgD_str = "";
//            String imgE_str = "";
//            String imgF_str = "";
//
//            imgA_str = title_str + rmA.getString("pic");
//            imgB_str = title_str + rmB.getString("pic");
////            imgC_str = title_str + rmC.getString("pic");
//            imgD_str = title_str + rmD.getString("pic");
//            imgE_str = title_str + rmE.getString("pic");
////            imgF_str = title_str + rmF.getString("pic");
//
//            imgMap.put("videoA", imgA_str);
//            imgMap.put("videoB", imgB_str);
//            imgMap.put("videoD", imgD_str);
//            imgMap.put("videoE", imgE_str);
//
////            long ts = rm.getLong("ts");
////            if(ts>dataTime)
////            {
////                dataTime  = ts;
////
////                if(id.equalsIgnoreCase(rm.getString("id")))
////                {
////                    img_str+=rm.getString("pic");
////                    t_img =img_str;
////                }
////                imgMap.put(id,t_img);
////            }
////            else
////            {
////                imgMap.put(id,t_img);
////            }
//            return R.ok(imgMap);
//        } else {
//            return R.error();
//        }
//
//    }
}
