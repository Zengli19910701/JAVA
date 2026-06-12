package com.example.demo.LPG3300.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.LPG3300.entity.Lpg3300RepFaultDiagnosis;
import com.example.demo.LPG3300.entity.Lpg3300ReqFaultDiagnosis;
import com.example.demo.LPG3300.model.*;
import com.example.demo.LPG3300.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/LPGExpert")
public class LPGExpertAdminController {
    @Autowired
    private BaseMapper<Lpg3300ReqFaultDiagnosis> baseMapper;
    @Autowired
    private Lpg3300cjdr01Service lpg3300cjdr01Service;
    @Autowired
    private Lpg3300djzt02Service lpg3300djzt02Service;
    @Autowired
    private Lpg3300djzt01Service lpg3300djzt01Service;
    @Autowired
    private Lpg3300ReqFaultDiagnosisService lpg3300ReqFaultDiagnosisService;
    @Autowired
    private Lpg3300RepFaultDiagnosisService lpg3300RepFaultDiagnosisService;

    //历史数据
    @RequestMapping(value = "/historyDataList", method = RequestMethod.GET)
    public R getHistoryDataList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "18") Integer size,
                                @RequestParam(value = "stime") String stime,
                                @RequestParam(value = "etime") String etime,
                                @RequestParam(value = "dev") String devname){
        if(Objects.equals(devname, "DJZT01")){
            Page<Lpg3300djzt01Model> page = new Page<>(current, size);
            IPage<Lpg3300djzt01Model> pageList = lpg3300djzt01Service.getHistoryList(page,stime,etime);
            return R.ok().put("page", pageList);
        } else if (Objects.equals(devname, "DJZT02")) {
            Page<Lpg3300djzt02Model> page = new Page<>(current, size);
            IPage<Lpg3300djzt02Model> pageList = lpg3300djzt02Service.getHistoryList(page,stime,etime);
            return R.ok().put("page", pageList);
        } else if (Objects.equals(devname, "CJDR01")){
            Page<Lpg3300cjdr01Model> page = new Page<>(current, size);
            IPage<Lpg3300cjdr01Model> pageList = lpg3300cjdr01Service.getHistoryList(page,stime,etime);
            return R.ok().put("page", pageList);
        }
        return R.error("无对应数据");
    }

    //专家诊断请求列表
    @RequestMapping(value = "/expertDataList", method = RequestMethod.GET)
    public R getExpertDataList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "18") Integer size,
                                @RequestParam(value = "stime") String stime,
                                @RequestParam(value = "etime") String etime,
                                @RequestParam(value = "devtype") String devtype) {
        Page<Lpg3300ReqFaultDiagnosisModel> page = new Page<>(current, size);
        IPage<Lpg3300ReqFaultDiagnosisModel> pageList = lpg3300ReqFaultDiagnosisService.getList(page,stime,etime,devtype);
        return R.ok().put("page", pageList);
    }

    //更改请求的处理状态
    @RequestMapping(value = "/updateExpertReq",method = RequestMethod.PUT)
    public R update(@RequestBody String id)
    {
        UpdateWrapper<Lpg3300ReqFaultDiagnosis> updateWrapper=new UpdateWrapper<>();
        updateWrapper.eq("request_id", id).set("modified", 1L);

        if(lpg3300ReqFaultDiagnosisService.update(null,updateWrapper))
        {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }

    //选择专家后保存信息到回复表中
    @RequestMapping(value = "/saveExpertReply",method = RequestMethod.POST)
    public R save(@RequestBody Map<String, String> formData)
    {

        // 创建对象并保存到数据库
        Lpg3300RepFaultDiagnosis lpg3300RepFaultDiagnosis = new Lpg3300RepFaultDiagnosis();
        lpg3300RepFaultDiagnosis.setReplyId(UUID.randomUUID().toString());
        lpg3300RepFaultDiagnosis.setRequestId(formData.get("formReqId"));
        lpg3300RepFaultDiagnosis.setReplyType(formData.get("formReqType"));
        lpg3300RepFaultDiagnosis.setTs(System.currentTimeMillis());
        lpg3300RepFaultDiagnosis.setDevId(formData.get("formDevId"));
        lpg3300RepFaultDiagnosis.setDevModelId(formData.get("formPropId"));
        lpg3300RepFaultDiagnosis.setDevType(formData.get("formDevType"));
        lpg3300RepFaultDiagnosis.setExpertName(formData.get("foemExpert"));
        lpg3300RepFaultDiagnosis.setPhenomenon(formData.get("formPheno"));
        boolean row =lpg3300RepFaultDiagnosisService.save(lpg3300RepFaultDiagnosis);

        //Lpg3300RepFaultDiagnosis(replyId=9d5a272f-5dd6-4351-96c8-bebc9ffed3b3, requestId=1, replyType=故障诊断,
        // ts=1722499787063, devId=3300m3LPGDJZT01, devModelId=3300m3LPGSBMX01, devType=电动舵机, productModel=null,
        // multiAlarmModelId=null, multiAlarmAlarmId=null, faultCa=null, alarmType=null, hazardLevel=null,
        // expertId=null, expertName=specialist01, description=null, modified=null, solutions=null, phenomenon=舵机过热)
        /*
        数据库字段为小写，需要自己写插入语句
        String ReplyId = UUID.randomUUID().toString();
        String RequestId=formData.get("formReqId");
        String ReplyType=formData.get("formReqType");
        Long Ts=System.currentTimeMillis();
        String DevId=formData.get("formDevId");
        String DevModelId=formData.get("formPropId");
        String DevType=formData.get("formDevType");
        String ExpertName=formData.get("foemExpert");
        String Phenomenon=formData.get("formPheno");
        Integer row =lpg3300RepFaultDiagnosisService.saveReply(ReplyId,RequestId,ReplyType,Ts,DevId,
                DevModelId,DevType,ExpertName,Phenomenon);
        */
        if(row)
        {
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        }
        else
        {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //查询未分配专家的请求信息数量
    @RequestMapping(value = "/numUndisposed", method = RequestMethod.GET)
    public R getNum(){
        Long state= 0L;
        QueryWrapper<Lpg3300ReqFaultDiagnosis> queryWrapper=new QueryWrapper();
        queryWrapper.eq("modified", state);
        int num = baseMapper.selectCount(queryWrapper);
        return R.ok().put("numUndisposed", num);
    }

    //查询专家诊断的请求信息总数量
    @RequestMapping(value = "/numAll", method = RequestMethod.GET)
    public R getNumAll(){
        QueryWrapper<Lpg3300ReqFaultDiagnosis> queryWrapper=new QueryWrapper();
        int numAll = baseMapper.selectCount(queryWrapper);
        return R.ok().put("numAll", numAll);
    }

}
