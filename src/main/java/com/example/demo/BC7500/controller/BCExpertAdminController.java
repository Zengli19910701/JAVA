package com.example.demo.BC7500.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.BC7500.entity.*;
import com.example.demo.BC7500.model.Bc7500ReqFaultDiagnosisModel;
import com.example.demo.BC7500.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/BC-Expert")
public class BCExpertAdminController {
    @Autowired
    private BaseMapper<Bc7500ReqFaultDiagnosis> baseMapper;
    @Autowired
    private Bc7500Zydjp11Service bc7500Zydjp11Service;
    @Autowired
    private Bc7500Zydjp12Service bc7500Zydjp12Service;
    @Autowired
    private Bc7500Zydjp21Service bc7500Zydjp21Service;
    @Autowired
    private Bc7500Zydjp22Service bc7500Zydjp22Service;
    @Autowired
    private Bc7500ReqFaultDiagnosisService bc7500ReqFaultDiagnosisService;
    @Autowired
    private Bc7500RepFaultDiagnosisService bc7500RepFaultDiagnosisService;


    //历史数据
    @RequestMapping(value = "/historyDataList", method = RequestMethod.GET)
    public R getHistoryDataList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "18") Integer size,
                                @RequestParam(value = "stime") String stime,
                                @RequestParam(value = "etime") String etime,
                                @RequestParam(value = "dev") String devname){
        if(Objects.equals(devname, "p11")){
            Page<Bc7500Zydjp11> page = new Page<>(current, size);
            IPage<Bc7500Zydjp11> pageList = bc7500Zydjp11Service.getHistoryList(page,stime,etime);
            return R.ok().put("page", pageList);
        } else if (Objects.equals(devname, "p12")) {
            Page<Bc7500Zydjp12> page = new Page<>(current, size);
            IPage<Bc7500Zydjp12> pageList = bc7500Zydjp12Service.getHistoryList(page,stime,etime);
            return R.ok().put("page", pageList);
        } else if (Objects.equals(devname, "p21")){
            Page<Bc7500Zydjp21> page = new Page<>(current, size);
            IPage<Bc7500Zydjp21> pageList = bc7500Zydjp21Service.getHistoryList(page,stime,etime);
            return R.ok().put("page", pageList);
        }else if (Objects.equals(devname, "p22")){
            Page<Bc7500Zydjp22> page = new Page<>(current, size);
            IPage<Bc7500Zydjp22> pageList = bc7500Zydjp22Service.getHistoryList(page,stime,etime);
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
        Page<Bc7500ReqFaultDiagnosisModel> page = new Page<>(current, size);
        IPage<Bc7500ReqFaultDiagnosisModel> pageList = bc7500ReqFaultDiagnosisService.getList(page,stime,etime,devtype);
        return R.ok().put("page", pageList);
    }

    //更改请求的处理状态
    @RequestMapping(value = "/updateExpertReq",method = RequestMethod.PUT)
    public R update(@RequestBody String id)
    {
        UpdateWrapper<Bc7500ReqFaultDiagnosis> updateWrapper=new UpdateWrapper<>();
        updateWrapper.eq("request_id", id).set("modified", 1L);

        if(bc7500ReqFaultDiagnosisService.update(null,updateWrapper))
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
        Bc7500RepFaultDiagnosis bc7500RepFaultDiagnosis=new Bc7500RepFaultDiagnosis();
        bc7500RepFaultDiagnosis.setReplyId(UUID.randomUUID().toString());
        bc7500RepFaultDiagnosis.setRequestId(formData.get("formReqId"));
        bc7500RepFaultDiagnosis.setReplyType(formData.get("formReqType"));
        bc7500RepFaultDiagnosis.setTs(System.currentTimeMillis());
        bc7500RepFaultDiagnosis.setDevId(formData.get("formDevId"));
        bc7500RepFaultDiagnosis.setDevModelId(formData.get("formPropId"));
        bc7500RepFaultDiagnosis.setDevType(formData.get("formDevType"));
        bc7500RepFaultDiagnosis.setExpertName(formData.get("foemExpert"));
        bc7500RepFaultDiagnosis.setPhenomenon(formData.get("formPheno"));
        boolean row =bc7500RepFaultDiagnosisService.save(bc7500RepFaultDiagnosis);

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
        QueryWrapper<Bc7500ReqFaultDiagnosis> queryWrapper=new QueryWrapper();
        queryWrapper.eq("modified", state);
        int num = baseMapper.selectCount(queryWrapper);
        return R.ok().put("numUndisposed", num);
    }

    //查询专家诊断的请求信息总数量
    @RequestMapping(value = "/numAll", method = RequestMethod.GET)
    public R getNumAll(){
        QueryWrapper<Bc7500ReqFaultDiagnosis> queryWrapper=new QueryWrapper();
        int numAll = baseMapper.selectCount(queryWrapper);
        return R.ok().put("numAll", numAll);
    }

}
