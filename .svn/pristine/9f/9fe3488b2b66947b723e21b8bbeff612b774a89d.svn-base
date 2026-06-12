package com.example.demo.cargoDataAnalysis.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.cargoDataAnalysis.entity.RDNH426APPEAL;
import com.example.demo.cargoDataAnalysis.model.RDNH426APPEALModel;
import com.example.demo.cargoDataAnalysis.service.RDNH426APPEALService;
import com.example.demo.superTools.mqtt.Callback;
import com.example.demo.superTools.mqtt.MqttServer;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/NH426")
public class NH426RtController {
    @Autowired
    private RDNH426APPEALService rdnh426APPEALService;
    @Autowired
    private MqttServer server;

    @RequestMapping(value = "/rtdata/hcjk", method = RequestMethod.GET)
    public R getHcjkRtData() {
        return R.ok().put("realdataFM",Callback.rdNH426FM).put("realdataYWA",Callback.rdNH426YWA);
    }

    @RequestMapping(value = "/rtdata/sbjk", method = RequestMethod.GET)
    public R getSbjkRtData() {
        return R.ok().put("realdataSJB",Callback.rdNH426SJB).put("realdataYWB",Callback.rdNH426YWB);
    }

    @RequestMapping(value = "/rtdata/ryjk", method = RequestMethod.GET)
    public R getRyjkRtData() {
        return R.ok().put("realdataLLJ",Callback.rdNH426LLJ).put("realdataYWB",Callback.rdNH426YWB);
    }

    @RequestMapping(value = "/rtdata/krqtjk", method = RequestMethod.GET)
    public R getKrqtjkRtData() {
        return R.ok().put("realdataXH",Callback.rdNH426XH);
    }

    @RequestMapping(value = "/video", method = RequestMethod.GET)
    public R getLastVideo()
    {
        String imgA = "";
        String imgB = "";
        String imgC = "";
        String imgD = "";
        String imgE = "";
        String imgF = "";

        Map<String,Object> imgMap=new HashMap<>();

        imgA = Callback.imgCargoA;

        imgB = Callback.imgCargoB;

        imgC = Callback.imgCargoC;

        imgD = Callback.imgCargoD;

        imgE = Callback.imgCargoE;

        imgF = Callback.imgCargoF;

        if(!imgA.equals(null)&&!imgA.isEmpty())
        {
            JSONObject rmA = JSON.parseObject(imgA);
            JSONObject rmB = JSON.parseObject(imgB);
            JSONObject rmC = JSON.parseObject(imgC);
            JSONObject rmD = JSON.parseObject(imgD);
            JSONObject rmE = JSON.parseObject(imgE);
            JSONObject rmF = JSON.parseObject(imgF);

            String title_str = "data:image/png;base64,";
            String imgA_str = "";
            String imgB_str = "";
            String imgC_str = "";
            String imgD_str = "";
            String imgE_str = "";
            String imgF_str = "";

            imgA_str = title_str + rmA.getString("pic");
            imgB_str = title_str + rmB.getString("pic");
            imgC_str = title_str + rmC.getString("pic");
            imgD_str = title_str + rmD.getString("pic");
            imgE_str = title_str + rmE.getString("pic");
            imgF_str = title_str + rmF.getString("pic");

            imgMap.put("videoA",imgA_str);
            imgMap.put("videoB",imgB_str);
            imgMap.put("videoC",imgC_str);
            imgMap.put("videoD",imgD_str);
            imgMap.put("videoE",imgE_str);
            imgMap.put("videoF",imgF_str);

            return R.ok(imgMap);
        }
        else
        {
            return R.error();
        }

    }

    @RequestMapping(value = "/appealList", method = RequestMethod.GET)
    public R getAllappealList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "18") Integer size,
                             @RequestParam(value = "stime") String stime,
                             @RequestParam(value = "etime") String etime) {
        Page<RDNH426APPEALModel> page = new Page<>(current, size);
        IPage<RDNH426APPEALModel> pageList = rdnh426APPEALService.getAppealList(page,stime,etime);
        return R.ok().put("page", pageList);
    }

    //同意申诉
    @RequestMapping(value = "/Appeal-agree",method = RequestMethod.PUT)
    public R update_agree(@RequestBody String alarmid)
    {
        UpdateWrapper<RDNH426APPEAL> updateWrapper=new UpdateWrapper<>();
        updateWrapper.eq("alarmid",alarmid).set("isagree",1);
        if(rdnh426APPEALService.update(null,updateWrapper))
        {
            //将处理意见发回船端
            String result = "同意";
            sendSolutions(alarmid,result);
            //返回处理成功信息
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }
    //驳回申诉
    @RequestMapping(value = "/Appeal-reject",method = RequestMethod.PUT)
    public R update_reject(@RequestBody String alarmid)
    {
        UpdateWrapper<RDNH426APPEAL> updateWrapper=new UpdateWrapper<>();
        updateWrapper.eq("alarmid",alarmid).set("isagree",2);
        if(rdnh426APPEALService.update(null,updateWrapper))
        {
            //将处理意见发回船端
            String result = "驳回";
            sendSolutions(alarmid,result);
            //返回处理成功信息
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    public void sendSolutions(String alarmid,String result) {
        // 创建一个空的 JSON 对象
        JSONObject jsonObject = new JSONObject();
        // 向 JSON 对象中添加键值对
        jsonObject.put("alarm_id", alarmid);
        jsonObject.put("result", result);
        // 将 JSON 对象转换为字符串
        String msgReply = jsonObject.toString();
        //通过MQTT发布
        try {
            //server.setMqttClient("admin", "public", new Callback());
            server.pub("remote/NH426/appeal_reply",msgReply);
        } catch (MqttException e) {
            log.error(e.getMessage(), e);
        }
    }
}
