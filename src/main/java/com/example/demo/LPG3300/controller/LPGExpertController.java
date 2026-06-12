package com.example.demo.LPG3300.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.LPG3300.entity.Lpg3300RepFaultDiagnosis;
import com.example.demo.LPG3300.model.Lpg3300RepFaultDiagnosisModel;
import com.example.demo.LPG3300.service.Lpg3300RepFaultDiagnosisService;
import com.example.demo.superTools.mqtt.Callback;
import com.example.demo.superTools.mqtt.MqttServer;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/LPGExpertReply")
public class LPGExpertController {
    @Autowired
    private BaseMapper<Lpg3300RepFaultDiagnosis> baseMapper;
    @Autowired
    private Lpg3300RepFaultDiagnosisService lpg3300RepFaultDiagnosisService;
    @Autowired
    private MqttServer server;

    @RequestMapping(value = "/replyDataList", method = RequestMethod.GET)
    public R getExpertReplyDataList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                               @RequestParam(value = "size", defaultValue = "18") Integer size,
                               @RequestParam(value = "stime") String stime,
                               @RequestParam(value = "etime") String etime,
                               @RequestParam(value = "devtype") String devtype,
                               @RequestParam(value = "name") String expert) {
        Page<Lpg3300RepFaultDiagnosisModel> page = new Page<>(current, size);
        IPage<Lpg3300RepFaultDiagnosisModel> pageList = lpg3300RepFaultDiagnosisService.getList(page,stime,etime,devtype,expert);
        return R.ok().put("page", pageList);
    }

    //更改请求是否处理+发送船端
    @RequestMapping(value = "/updateReply",method = RequestMethod.PUT)
    public R update(@RequestBody Map<String, String> formData)
    {
        String ReplyId = formData.get("formRepId");
        String Solutions=formData.get("formIdea");
        UpdateWrapper<Lpg3300RepFaultDiagnosis> updateWrapper=new UpdateWrapper<>();
        updateWrapper.eq("reply_id",ReplyId)
                .set("solutions",Solutions)
                .set("modified",1L)
                .set("ts",System.currentTimeMillis());

        if(lpg3300RepFaultDiagnosisService.update(null,updateWrapper))
        {
            //将处理意见发回船端
            sendSolutions(ReplyId,Solutions);
            //返回处理成功信息
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //查询未回复专家意见的信息数量
    @RequestMapping(value = "/numUndisposed", method = RequestMethod.GET)
    public R getNum(@RequestParam(value = "name") String expert){
        Long state= 0L;
        QueryWrapper<Lpg3300RepFaultDiagnosis> queryWrapper=new QueryWrapper();
        queryWrapper.eq("modified", state).eq("expert_name", expert);
        int num = baseMapper.selectCount(queryWrapper);
        return R.ok().put("numUndisposed", num);
    }

    public void sendSolutions(String replyId,String solutions) {
        Lpg3300RepFaultDiagnosis entity = baseMapper.selectById(replyId);
        String request_id = entity.getRequestId();
        // 创建一个空的 JSON 对象
        JSONObject jsonObject = new JSONObject();
        // 向 JSON 对象中添加键值对
        jsonObject.put("request_id", request_id);
        jsonObject.put("solutions", solutions);
        // 将 JSON 对象转换为字符串
        String msgReply = jsonObject.toString();
        //通过MQTT发布
        try {
            server.setMqttClient("admin", "public", new Callback());
            server.pub("remote/diagnosis/reply",msgReply);
        } catch (MqttException e) {
            log.error(e.getMessage(), e);
        }
    }
}
