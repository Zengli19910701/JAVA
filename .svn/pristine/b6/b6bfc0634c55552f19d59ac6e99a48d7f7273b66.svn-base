package com.example.demo.aps.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.aps.service.ApsBasWcDeviceService;
import com.example.demo.aps.service.ApsBasWorkcenterService;
import com.example.demo.aps.service.ApsManuProcessService;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.entity.BasTestgroup;
import com.example.demo.aps.entity.ApsBasWcDevice;
import com.example.demo.aps.model.ApsBasWorkcenterModel;
import com.example.demo.basic.service.*;
import com.example.demo.aps.entity.ApsManuProcess;
import com.example.demo.aps.model.ApsManuProcessModel;
import com.example.demo.aps.service.ApsManuProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/ApsManuProcess")
public class ApsManuProcessController {
    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ApsManuProcessService apsmanuProcessSvr;

    @Autowired
    private ApsBasWcDeviceService apsbasWcDeviceService;

    @Autowired
    private BaseDeptService basDeptsvr;

    @Autowired
    private IAceCode iAceCode;

    @Autowired
    private ApsBasWorkcenterService apsbasWCsvr;

    @Autowired
    private BasTestgroupService ckCsvr;

    @Autowired
    private BasSingleinfoService basSingleSvr;

    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");
    //获取列表
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptCode = basdept.getCode();

        //解析查询框输入内容，智能查询
        if(search.contains("未计划"))
        {
            search="5";
        }else if(search.contains("已计划"))
        {
            search="10";
        }else if(search.contains("已派工"))
        {
            search="15";
        }

        Page<ApsManuProcessModel> page = new Page<>(current, size);
        IPage<ApsManuProcessModel> pageList = apsmanuProcessSvr.getManuProcessList(page,search,deptCode);
        return R.ok().put("page", pageList);
    }

    //获取单个生产订单详细信息
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ApsManuProcessModel manuProcess = apsmanuProcessSvr.getManuProcessByID(id);
        return R.ok().put("instance", manuProcess);
    }

    //保存计划开工时间，计划完工时间，工作中心，设备，检验组，备注信息
    @RequestMapping(value = "/upInfo", method = RequestMethod.GET)
    public R takeApart(@RequestParam(value = "id") String id,
                       @RequestParam(value = "planstime") String planstime,
                       @RequestParam(value = "planetime") String planetime,
                       @RequestParam(value = "devid") String devnum,
                       @RequestParam(value = "devname") String devname,
                       @RequestParam(value = "wcno") String wcno,
                       @RequestParam(value = "ckno") String ckno,
                       @RequestParam(value = "remark") String remark)
    {
        ApsManuProcess manuProcess = apsmanuProcessSvr.getById(id);
        if(manuProcess!=null)
        {
            try
            {
                Date scdti = sdf.parse(planstime);
                Date scdtc = sdf.parse(planetime);

                manuProcess.setLaDtinprv(scdti);
                manuProcess.setLaDtfiprv(scdtc);
                manuProcess.setMaCodice(devnum);
                manuProcess.setDevname(devname);
                manuProcess.setClCodice(wcno);
                manuProcess.setCheckGroup(ckno);
                manuProcess.setBz(remark);
                //派工状态改为“已派工”，修改计划开始时间，如果计划开始时间晚于当前时间7天以上，派工状态改为“已计划”
                String pgSta = manuProcess.getLaStatus();
                Date dt = new Date();
                long diff = (scdti.getTime()-dt.getTime())/(1000*3600*24);
                if(pgSta.equals("15")&&diff>7)
                {
                    manuProcess.setLaStatus("10");
                }else if(pgSta.equals("10")&&diff<7)
                {
                    manuProcess.setLaStatus("15");
                }

                if(apsmanuProcessSvr.updateById(manuProcess))
                {
                    return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
                } else {
                    return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                }

            }
            catch (Exception e)
            {
                System.out.println(e.getMessage()+".字符串转换出错planstime："+planstime+",planetime:"+planetime);
            }
        }

        return R.error(InternationUtils.getInternationalMsg(id+"无此记录，无法更新"));
    }

    //根据部门编码获取工作中心信息
    @RequestMapping(value = "/wcInfoByDept", method = RequestMethod.GET)
    public R getwcInfoByDept(@RequestParam("deptnum") String deptnum) {
        List<ApsBasWorkcenterModel> wcList = apsbasWCsvr.getWCByDeptNo(deptnum);
        return R.ok().put("wcList",wcList);
    }

    //根据工作中心编码获取设备信息
    @RequestMapping(value = "/devInfoByWC", method = RequestMethod.GET)
    public R getdevInfoByWC(@RequestParam("wcnum") String wcnum) {
        List<ApsBasWcDevice> wcDevList = apsbasWcDeviceService.list(new QueryWrapper<ApsBasWcDevice>().eq("wcno", wcnum));
        return R.ok().put("devlist",wcDevList);
    }

    //获取检验组信息
    @RequestMapping(value = "/ckInfo", method = RequestMethod.GET)
    public R getckInfo() {
        QueryWrapper<BasTestgroup> queryWrapper = new QueryWrapper<BasTestgroup>()
                .select("testgroupno","testgroupname")
                .groupBy("testgroupno","testgroupname")
                .orderByAsc("testgroupno");
        List<BasTestgroup> ckList = ckCsvr.list(queryWrapper);
        return R.ok().put("ckList",ckList);
    }



    //获取派工单单号
    @RequestMapping(value = "getPGRequestNo", method = RequestMethod.GET)
    public R getPGRequestNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "pgRequestCode");
        Date dt =new Date();
        String pgNum = "PG"+sdf1.format(dt)+code;
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String dept = basdept.getName();
        String deptCode = basdept.getCode();
        return R.ok().put("pgNum",pgNum).put("dept",dept).put("deptcode",deptCode);
    }

    //获取内协申请单号
    @RequestMapping(value = "getNxRequestNo", method = RequestMethod.GET)
    public R getNxRequestNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "nxRequestCode");
        Date dt =new Date();
        String reqNum = "NX"+sdf1.format(dt)+code;
        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String dept = basdept.getName();
        String deptCode = basdept.getCode();
        return R.ok().put("reqNum",reqNum).put("dept",dept).put("deptcode",deptCode);
    }




}
