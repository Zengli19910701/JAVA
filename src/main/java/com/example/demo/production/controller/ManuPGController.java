package com.example.demo.production.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.basic.entity.BasSingleinfo;
import com.example.demo.basic.service.BasSingleinfoService;
import com.example.demo.production.entity.ManuPG;
import com.example.demo.production.entity.ManuPGInfos;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.model.ManuPGInfosModel;
import com.example.demo.production.model.ManuPGModel;
import com.example.demo.production.service.ManuPGInfosService;
import com.example.demo.production.service.ManuPGService;
import com.example.demo.production.service.ManuProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/manuPG")
public class ManuPGController {
    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private ManuPGService manuPGsvr;

    @Autowired
    private ManuPGInfosService manuPGInfossvr;

    @Autowired
    private ManuProcessService manuProcessSvr;

    @Autowired
    private BasSingleinfoService basSingleSvr;

    @Autowired
    private IAceCode iAceCode;

    //获取派工单列表
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "typ") String typ) {

        //获取当前登录人的部门信息
        OrgDepartmentDO dept = securityUtils.getDept();
        String deptcode = dept.getCode();
        deptcode=deptcode.substring(0,3);

        String usercode = securityUtils.getCurrentUser().getUserName();


        Page<ManuPGModel> page = new Page<>(current, size);
        IPage<ManuPGModel> pageList;
        if(typ.equals("1"))
        {//查询发起的派工请
            pageList = manuPGsvr.getManuPGByUserList(page,search,usercode);
        }
        else
        {//查询接收的派工单请
            pageList = manuPGsvr.getManuPGByDeptList(page,search,deptcode);
        }

        return R.ok().put("page", pageList);
    }

    //获取派工单详细信息
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R getPGInfosById(@PathVariable("id") String num) {
        List<ManuPGInfosModel> manuPGInfosModels = manuPGInfossvr.getPGInfosByNum(num);
        return R.ok().put("instance", manuPGInfosModels);
    }

    //新增派工详细信息
    @RequestMapping(method = RequestMethod.POST)
    public R insertPGInfos(@RequestBody String info)
    {
        JSONObject js_infos = JSONObject.parseObject(info);
        JSONObject js_dataform = js_infos.getJSONObject("dataform");
        if(js_infos!=null)
        {
            String pgnum = js_dataform.getString("pgreqnum");
            String reqdept= js_dataform.getString("reqdept");
            String reqdeptcode= js_dataform.getString("deptcode");
            String reqer= js_dataform.getString("reqer");
            String reqerNum= js_dataform.getString("reqerNum");

            ManuPG manuPG=new ManuPG();
            manuPG.setPgnum(pgnum);
            manuPG.setDeptcode(reqdeptcode);
            manuPG.setDeptname(reqdept);
            manuPG.setCreater(reqerNum);
            manuPG.setCreatername(reqer);
            manuPG.setCreatedate(new Date());
            manuPG.setStatus("2");
            if(manuPGsvr.save(manuPG))
            {
                JSONArray dataArray = js_dataform.getJSONArray("dataList");
                for(int i=0;i<dataArray.size();i++)
                {
                    JSONObject dt = dataArray.getJSONObject(i);
                    String smpid = dt.getString("laId");
                    String devid = dt.getString("maCodice");
                    String devname = dt.getString("devname");

                    String wcnum = dt.getString("wcnum");
                    Date planstime = dt.getDate("laDtinprv");
                    Date planetime = dt.getDate("laDtfiprv");

                    String checkgroup = dt.getString("checkGroup");

                    ManuPGInfos manuPGInfos=new ManuPGInfos();
                    manuPGInfos.setPgnum(pgnum);
                    manuPGInfos.setSmpid(smpid);
                    manuPGInfos.setDevid(devid);
                    manuPGInfos.setDevname(devname);
                    manuPGInfos.setWcnum(wcnum);
                    manuPGInfos.setPlanstime(planstime);
                    manuPGInfos.setPlanetime(planetime);
                    manuPGInfos.setCknum(checkgroup);
                    manuPGInfos.setHstatus("2");
                    if(!manuPGInfossvr.save(manuPGInfos))
                    {
                        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //批量审核派工单
    @RequestMapping(value = "/setAuditList", method = RequestMethod.PUT)
    public R setAuditList(@RequestBody String idList)
    {
        if(idList!=null && !idList.isEmpty())
        {
            JSONObject idObject = JSONObject.parseObject(idList);
            if(idObject!=null)
            {
                JSONArray idArray= idObject.getJSONArray("idList");

                for(int i=0;i<idArray.size();i++)
                {
                    String id = idArray.get(i).toString();
                    ManuPG manuPg = manuPGsvr.getById(id);
                    //未查到，已审核，已关闭不允许审核
                    if(manuPg!=null&&!manuPg.getStatus().equals("3")&&!manuPg.getStatus().equals("4"))
                    {
                        manuPg.setAuditdate(new Date());
                        manuPg.setStatus("3");
                        manuPg.setAuditer(securityUtils.getCurrentUser().getUserName());
                        manuPg.setAuditername(securityUtils.getCurrentUser().getRealName());
                        if(!manuPGsvr.updateById(manuPg))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                    }
                    //查询派工单详细信息
                    List<ManuPGInfosModel> muinfosList=manuPGInfossvr.getPGInfosByNum(manuPg.getPgnum());
                    for(int j=0;j<muinfosList.size();j++)
                    {
                        //设置派工单上任务状态
                        setManuProcess(muinfosList.get(j).getSmpid());
                        //设置派工申请单分录状态
                        setManuPgInfosStatus(muinfosList.get(j).getId(),"3");
                        //生成单件表记录
                        //派工数量
                        int qty = (int)muinfosList.get(j).getQty();
                        //每个数量生成一个单件码
                        for(int k=0;k<qty;k++)
                        {
                            String singelNo="P"+iAceCode.getNextNum("znzz-szf-a", "singleInfos");
                            String laId =muinfosList.get(j).getSmpid();
                            String spnum="";
                            ManuProcess mp = manuProcessSvr.getById(laId);
                            if(mp!=null)
                            {
                                spnum = mp.getOlCodice();
                            }

                            BasSingleinfo bs = new BasSingleinfo();
                            bs.setOlCodice(spnum);
                            bs.setSingleNo(singelNo);
                            bs.setOrderno(k+1);
                            bs.setIsVaild("1");
                            basSingleSvr.save(bs);
                        }
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //批量撤销派工单
    @RequestMapping(value = "/setBackList", method = RequestMethod.PUT)
    public R setCallBackList(@RequestBody String idList)
    {
        if(idList!=null && !idList.isEmpty())
        {
            JSONObject idObject = JSONObject.parseObject(idList);
            if(idObject!=null)
            {
                JSONArray idArray= idObject.getJSONArray("idList");

                for(int i=0;i<idArray.size();i++)
                {
                    String id = idArray.get(i).toString();
                    ManuPG manuPg = manuPGsvr.getById(id);
                    //未查到，已审核，已关闭不允许回退
                    if(manuPg!=null&&!manuPg.getStatus().equals("3")&&!manuPg.getStatus().equals("4"))
                    {
                        //单据状态置为关闭
                        manuPg.setAuditdate(new Date());
                        manuPg.setStatus("4");
                        manuPg.setAuditer(securityUtils.getCurrentUser().getUserName());
                        manuPg.setAuditername(securityUtils.getCurrentUser().getRealName());
                        manuPg.setRemarks(securityUtils.getCurrentUser().getUserName()+
                                "("+securityUtils.getCurrentUser().getRealName()+")已撤销申请");
                        if(!manuPGsvr.updateById(manuPg))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                        //查询派工单详细信息
                        List<ManuPGInfosModel> muinfosList=manuPGInfossvr.getPGInfosByNum(manuPg.getPgnum());
                        for(int j=0;j<muinfosList.size();j++)
                        {
                            //设置派工申请单分录状态
                            setManuPgInfosStatus(muinfosList.get(j).getId(),"4");
                        }
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    private  void setManuProcess(String spid)
    {
        if(spid!=null)
        {
            ManuProcess manuProcess =manuProcessSvr.getById(spid);
            if(manuProcess!=null)
            {
                //计划开工时间晚于当前时间7天以上，则设置为 “已计划”，否则设置为“已派工”
                String sta = "10";
                Date stime = manuProcess.getLaDtinprv();
                Date dt = new Date();
                long diff = (stime.getTime()-dt.getTime())/(1000*3600*24);
                if(diff<7)
                {
                    sta = "15";
                }
                manuProcess.setLaStatus(sta);
                manuProcess.setLaDtinprv(dt);
                manuProcess.setPaigongren(securityUtils.getCurrentUser().getUserName());
                manuProcessSvr.updateById(manuProcess);
            }
        }
    }

    private void setManuPgInfosStatus(String pginfosId,String sta)
    {
        if(pginfosId!=null)
        {
            ManuPGInfos manuPg=manuPGInfossvr.getById(pginfosId);
            manuPg.setHstatus(sta);
            manuPGInfossvr.updateById(manuPg);
        }

    }

}
