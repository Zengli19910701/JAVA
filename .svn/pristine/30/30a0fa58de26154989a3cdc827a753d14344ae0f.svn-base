package com.example.demo.production.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
import com.example.demo.basic.entity.BasDepartment;
import com.example.demo.basic.entity.BasDevice;
import com.example.demo.basic.entity.BasWorkcenter;
import com.example.demo.basic.service.BasDeviceService;
import com.example.demo.basic.service.BasWorkcenterService;
import com.example.demo.basic.service.BaseDeptService;
import com.example.demo.production.entity.*;
import com.example.demo.production.model.ManuNXModel;
import com.example.demo.production.model.ManuNXinfosModel;
import com.example.demo.production.model.ManuWXInfosModel;
import com.example.demo.production.model.ManuWXModel;
import com.example.demo.production.service.*;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/manuNX")
@Slf4j
public class ManuNXController {
    @Autowired
    private SecurityUtils securityUtils;

    @Autowired
    private BaseDeptService basDeptsvr;

    @Autowired
    private ManuNXService manuNXsvr;

    @Autowired
    private ManuNXinfosService manuNXinfosvr;

    @Autowired
    private ManuProcessService manuProcessSvr;

    @Autowired
    private ManuWXService manuWXsvr;

    @Autowired
    private ManuWXInfosService manuWXinfosvr;

    @Autowired
    private BasWorkcenterService bwcSvr;

    @Autowired
    private BasDeviceService bdSvr;

    private SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    //获取内协申请单列表
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "typ") String typ) {

        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        //智能切换查询条件
        if(!search.isEmpty())
        {
            search=AiSeacher(search);
        }

        Page<ManuNXModel> page = new Page<>(current, size);
        IPage<ManuNXModel> pageList=null;
        if(typ.equals("1"))
        {//查询发起的内协申请
            pageList = manuNXsvr.getManuNXList(page,search,deptcode);
        }
        else
        {//查询接收的内协申请
            pageList = manuNXsvr.getManuNXEDList(page,search,deptcode);
        }

        return R.ok().put("page", pageList);
    }

    //获取内协申请单详细信息
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R getNXInfosById(@PathVariable("id") String id) {
        List<ManuNXinfosModel> manuNXinfosList = manuNXinfosvr.getManuNXinfosList(id);
        return R.ok().put("instance", manuNXinfosList);
    }

    //新增内协详细信息
    @RequestMapping(method = RequestMethod.POST)
    public R insertNXInfos(@RequestBody String info)
    {
        JSONObject js_infos = JSONObject.parseObject(info);
        JSONObject js_dataform = js_infos.getJSONObject("dataform");
        if(js_infos!=null)
        {
            String nxnum = js_dataform.getString("nxreqnum");
            String reqdept= js_dataform.getString("reqdept");
            String reqdeptcode= js_dataform.getString("deptcode");
            String reqer= js_dataform.getString("reqer");
            String reqerNum= js_dataform.getString("reqerNum");
            String xzdept= js_dataform.getString("xzdept");
            String xzdeptname= js_dataform.getString("xzdeptname");
            ManuNX manuNX=new ManuNX();
            manuNX.setCreater(reqerNum);
            manuNX.setCreatername(reqer);
            manuNX.setCreatedate(new Date());
            manuNX.setDeptcode(reqdeptcode);
            manuNX.setDeptname(reqdept);
            manuNX.setNxnum(nxnum);
            manuNX.setStatus("2");
            manuNX.setXzdeptcode(xzdept);
            manuNX.setXzdeptname(xzdeptname);
            manuNX.setRemarks(reqer+"发起协作请求。");
            if(manuNXsvr.save(manuNX))
            {
                JSONArray dataArray = js_dataform.getJSONArray("dataList");
                for(int i=0;i<dataArray.size();i++)
                {
                    JSONObject dt = dataArray.getJSONObject(i);
                    String spid = dt.getString("laId");
                    String smnum = dt.getString("olCodice");
                    String wcnum = dt.getString("clCodice");
                    String wcname;
                    String devid =dt.getString("maCodice");
                    String devname;

                    String xzwcnum = dt.getString("xzwcnum");
                    String xzwcname;
                    String xzdev =dt.getString("xzdev");
                    String xzdevname;

                    Date planstime = dt.getDate("laDtinprv");
                    Date planetime = dt.getDate("laDtfiprv");
                    double qty =dt.getDouble("laQntprv");
                    double degs = dt.getDouble("cpRaTime");
                    String checkgroup = dt.getString("checkGroup");
                    wcname = getWcNameByNum(wcnum);
                    xzwcname= getWcNameByNum(xzwcnum);
                    devname =getDevNameByNum(devid);
                    xzdevname=getDevNameByNum(xzdev);

                    ManuNXinfos manuNXinfos =new ManuNXinfos();
                    manuNXinfos.setNxnum(nxnum);
                    manuNXinfos.setSmnum(smnum);
                    manuNXinfos.setSmpid(spid);
                    manuNXinfos.setNxwcnum(xzwcnum);
                    manuNXinfos.setNxwcname(xzwcname);
                    manuNXinfos.setNxdevnum(xzdev);
                    manuNXinfos.setNxdevname(xzdevname);
                    manuNXinfos.setDeptnum(reqdeptcode);
                    manuNXinfos.setDeptname(reqdept);
                    manuNXinfos.setWcnum(wcnum);
                    manuNXinfos.setWcname(wcname);
                    manuNXinfos.setDevnum(devid);
                    manuNXinfos.setDevname(devname);
                    manuNXinfos.setPlanstime(planstime);
                    manuNXinfos.setPlanetime(planetime);
                    manuNXinfos.setQty(qty);
                    manuNXinfos.setWorkhour(degs);
                    manuNXinfos.setCheckgroup(checkgroup);

                    if(!manuNXinfosvr.save(manuNXinfos))
                    {
                        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                    }
                    callBackManuProcess(spid,"已内协");
                }
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //批量审核内协申请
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
                    ManuNX manuNX = manuNXsvr.getById(id);
                    //未查到，已审核，已关闭不允许审核
                    if(manuNX!=null&&!manuNX.getStatus().equals("3")&&!manuNX.getStatus().equals("4"))
                    {
                        manuNX.setStatus("3");
                        manuNX.setAuditdate(new Date());
                        manuNX.setAuditer(securityUtils.getCurrentUser().getUserName());
                        manuNX.setAuditername(securityUtils.getCurrentUser().getRealName());

                        //协作主承制，协作工作中心，协作设备
                        String nxdept=manuNX.getXzdeptcode();
                        String nxnum=manuNX.getNxnum();

                        if(!manuNXsvr.updateById(manuNX))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                        //将新主承制部门，工作中心，设备反写到派工任务表中
                        setManuProcessByNx(nxnum,nxdept);
                        //获取XML
                        String entryXML = getXMLByNXnum(manuNX);
                        //调用接口发布到ERP
                        sendToERP(id,entryXML,"内协申请");
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //批量撤销内协申请
    @RequestMapping(value = "/setcallBackList", method = RequestMethod.PUT)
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
                    ManuNX manuNX = manuNXsvr.getById(id);
                    //未查到，已审核，已关闭不允许撤销内协
                    if(manuNX!=null&&!manuNX.getStatus().equals("3")&&!manuNX.getStatus().equals("4"))
                    {
                        //单据状态置为关闭
                        manuNX.setStatus("4");
                        manuNX.setAuditdate(new Date());
                        manuNX.setAuditer(securityUtils.getCurrentUser().getUserName());
                        manuNX.setAuditername(securityUtils.getCurrentUser().getRealName());
                        manuNX.setRemarks(securityUtils.getCurrentUser().getUserName()+
                                "("+securityUtils.getCurrentUser().getRealName()+")已撤销申请");
                        if(!manuNXsvr.updateById(manuNX))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                        //查询内协详细信息
                        List<ManuNXinfosModel> muinfosList=manuNXinfosvr.getManuNXinfosList(manuNX.getNxnum());
                        for(int j=0;j<muinfosList.size();j++)
                        {
                            //撤销派工单上的协作信息
                            callBackManuProcess(muinfosList.get(j).getSmpid(),"");
                        }
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //新增外协详细信息
    @RequestMapping(value = "/wx",method = RequestMethod.POST)
    public R insertWXInfos(@RequestBody String info)
    {
        JSONObject js_infos = JSONObject.parseObject(info);
        JSONObject js_dataform = js_infos.getJSONObject("dataform");
        if(js_infos!=null)
        {
            UUID uuid = UUID.randomUUID();
            String id = uuid.toString().replace("-","").toLowerCase();
            String wxnum = js_dataform.getString("wxreqnum");
            String reqdept= js_dataform.getString("reqdept");
            String reqdeptcode= js_dataform.getString("deptcode");
            String reqer= js_dataform.getString("reqer");
            String reqerNum= js_dataform.getString("reqerNum");
            String xzdept= js_dataform.getString("047");
            String xzdeptname= js_dataform.getString("物资保障部");
            ManuWX manuWX=new ManuWX();
            manuWX.setId(id);
            manuWX.setCreater(reqerNum);
            manuWX.setCreatername(reqer);
            manuWX.setCreatedate(new Date());
            manuWX.setDeptcode(reqdeptcode);
            manuWX.setDeptname(reqdept);
            manuWX.setWxnum(wxnum);
            manuWX.setStatus("2");
            manuWX.setXzdeptcode(xzdept);
            manuWX.setXzdeptname(xzdeptname);
            manuWX.setRemarks(reqer+"发起协作请求。");
            manuWX.setWlstatus("WMES提交");
            if(manuWXsvr.save(manuWX))
            {
                JSONArray dataArray = js_dataform.getJSONArray("dataList");
                for(int i=0;i<dataArray.size();i++)
                {
                    JSONObject dt = dataArray.getJSONObject(i);
                    String spid = dt.getString("laId");
                    String smnum = dt.getString("olCodice");
                    double qty =dt.getDouble("laQntprv");
                    double degs = dt.getDouble("cpRaTime");
                    String checkgroup = dt.getString("checkGroup");
                    Date planouttime = dt.getDate("planouttime");
                    Date planintime = dt.getDate("planintime");

                    ManuWXInfos manuWXinfos =new ManuWXInfos();
                    manuWXinfos.setWxnum(wxnum);
                    manuWXinfos.setSmnum(smnum);
                    manuWXinfos.setSmpid(spid);
                    manuWXinfos.setOutdate(planouttime);
                    manuWXinfos.setIndate(planintime);
                    manuWXinfos.setOutqty(qty);
                    manuWXinfos.setCheckgroup(checkgroup);
                    manuWXinfos.setWorkhour(degs);

                    if(!manuWXinfosvr.save(manuWXinfos))
                    {
                        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
                    }
                    callBackManuProcess(spid,"已外协");
                }
                //获取XML
                String entryXML = getXMLByWXnum(manuWX);
                //调用接口发布到ERP
                sendToERP(id,entryXML,"外协申请");
                //返回前台界面
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
    }

    //获取外协申请单列表
    @RequestMapping(value = "/WXlist",method = RequestMethod.GET)
    public R getWXlist(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search,
                  @RequestParam(value = "typ") String typ) {

        //获取当前登录人的部门信息
        String docid = securityUtils.getCurrentUser().getPersonDocId();
        BasDepartment basdept =  basDeptsvr.getDeptInfoByCode(docid);
        String deptcode = basdept.getCode();

        //智能切换查询条件
        if(!search.isEmpty())
        {
            search=AiSeacher(search);
        }

        Page<ManuWXModel> page = new Page<>(current, size);
        IPage<ManuWXModel> pageList=null;

        if(typ.equals("1"))
        {//查询发起的外协申请
            pageList = manuWXsvr.getManuWXList(page,search,deptcode);
        }
        else
        {//查询接收的外协申请
            pageList = manuWXsvr.getAllManuWXList(page,search);
        }
        return R.ok().put("page", pageList);
    }

    //智能切换查询条件
    public String AiSeacher(String inStr)
    {
        String outStr="";
        //解析查询框输入内容，智能查询
        if(inStr.contains("保存"))
        {
            outStr="1";
        }else if(inStr.contains("提交"))
        {
            outStr="2";
        }else if(inStr.contains("审核"))
        {
            outStr="3";
        }else if(inStr.contains("关闭"))
        {
            outStr="4";
        }
        return outStr;
    }

    //批量审核外协申请
    @RequestMapping(value = "/setWXAuditList", method = RequestMethod.PUT)
    public R setWXAuditList(@RequestBody String idList)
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
                    ManuWX manuWX = manuWXsvr.getById(id);
                    //未查到，已审核，已关闭不允许审核
                    if(manuWX!=null&&!manuWX.getStatus().equals("3")&&!manuWX.getStatus().equals("4"))
                    {
                        manuWX.setAuditer(securityUtils.getCurrentUser().getUserName());
                        manuWX.setAuditername(securityUtils.getCurrentUser().getRealName());
                        manuWX.setStatus("3");
                        manuWX.setAuditdate(new Date());
                        manuWX.setWlstatus("发送至ERP");

                        //申请单号
                        String wxnum=manuWX.getWxnum();
                        if(!manuWXsvr.updateById(manuWX))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                        //更新派工单上的主承制，工作中心，设备信息，协作属性
                        setManuProcessByWx(wxnum);
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //批量撤销外协申请
    @RequestMapping(value = "/setWXcallBackList", method = RequestMethod.PUT)
    public R setWXcallBackList(@RequestBody String idList)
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
                    ManuWX manuWX = manuWXsvr.getById(id);
                    //未查到，已审核，已关闭不允许撤销内协
                    if(manuWX!=null&&!manuWX.getStatus().equals("3")&&!manuWX.getStatus().equals("4"))
                    {
                        //单据状态置为关闭
                        manuWX.setStatus("4");
                        manuWX.setRemarks(securityUtils.getCurrentUser().getUserName()+
                                "("+securityUtils.getCurrentUser().getRealName()+")已撤销申请");
                        manuWX.setWlstatus("撤销申请");
                        if(!manuWXsvr.updateById(manuWX))
                        {
                            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
                        }
                        //查询外协详细信息
                        List<ManuWXInfosModel> muinfosList=manuWXinfosvr.getManuWXinfosList(manuWX.getWxnum());
                        for(int j=0;j<muinfosList.size();j++)
                        {
                            callBackManuProcess(muinfosList.get(j).getSmpid(),"");
                        }
                    }
                }
                return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
            }
        }
        return R.error(InternationUtils.getInternationalMsg("参数接收异常idList："+idList));
    }

    //标记派工单协作信息
    private void callBackManuProcess(String spid,String notes)
    {
        if(spid!=null)
        {
            ManuProcess manuProcess =manuProcessSvr.getById(spid);
            if(manuProcess!=null)
            {
                manuProcess.setLaNote(notes);
                manuProcess.setBz(notes);
                manuProcessSvr.updateById(manuProcess);
            }
        }
    }

    //根据内协申请，更新派工单上的主承制，工作中心，设备信息
    private void setManuProcessByNx(String billnum,String xzdept)
    {
        QueryWrapper<ManuNXinfos> mxwrap=new QueryWrapper<>();
        mxwrap.eq("nxnum",billnum);
        List<ManuNXinfos> mxlist=manuNXinfosvr.list(mxwrap);
        if(mxlist!=null&&mxlist.size()>0)
        {
            for(int i=0;i<mxlist.size();i++)
            {
                ManuNXinfos mx=mxlist.get(i);
                String laId=mx.getSmpid();
                String nxwcnum=mx.getNxwcnum();
                String nxdevnum=mx.getNxdevnum();
                String nxdevname=mx.getNxdevname();
                ManuProcess mp=manuProcessSvr.getById(laId);
                if(mp!=null)
                {
                    mp.setDepartmentno(xzdept);
                    mp.setClCodice(nxwcnum);
                    mp.setMaCodice(nxdevnum);
                    mp.setDevname(nxdevname);
                    manuProcessSvr.updateById(mp);
                }
            }
        }
    }

    //根据外协申请，更新派工单上的主承制，工作中心，设备信息，协作属性
    private void setManuProcessByWx(String billnum)
    {
        QueryWrapper<ManuWXInfos> mxwrap=new QueryWrapper<>();
        mxwrap.eq("nxnum",billnum);
        List<ManuWXInfos> mxlist=manuWXinfosvr.list(mxwrap);
        if(mxlist!=null&&mxlist.size()>0)
        {
            for(int i=0;i<mxlist.size();i++)
            {
                ManuWXInfos mx=mxlist.get(i);
                String laId=mx.getSmpid();
                ManuProcess mp=manuProcessSvr.getById(laId);
                if(mp!=null)
                {
                    mp.setDepartmentno("0470100");
                    mp.setClCodice("");
                    mp.setMaCodice("");
                    mp.setDevname("");
                    mp.setCpSynergic("产协");
                    manuProcessSvr.updateById(mp);
                }
            }
        }

    }

    //获取外协申请单详细信息
    @RequestMapping(value = "/wx/{id}", method = RequestMethod.GET)
    public R getWXInfosById(@PathVariable("id") String id) {
        List<ManuWXInfosModel> manuWXinfosList = manuWXinfosvr.getManuWXinfosList(id);
        return R.ok().put("instance", manuWXinfosList);
    }

    //根据内协申请单信息拼接并返回XML
    private String getXMLByNXnum(ManuNX nx)
    {
        String xml="";
        String nxnum = nx.getNxnum()==null?"":nx.getNxnum();
        List<ManuNXinfosModel> nxList = manuNXinfosvr.getManuNXToERPList(nxnum);
        if(nxList.size()>0)
        {
            Date crdt = nx.getCreatedate()==null?new Date():nx.getCreatedate();
            String crdate = sf.format(crdt);
            Date audt = nx.getAuditdate()==null?new Date():nx.getAuditdate();
            String audate=sf.format(audt);
            //创建document对象
            org.dom4j.Document document = DocumentHelper.createDocument();
            document.setXMLEncoding("UTF-8");
            //创建根节点
            Element ROOT = DocumentHelper.createElement("ROOT");
            document = DocumentHelper.createDocument(ROOT);
            //HEAD节点
            Element HEAD = ROOT.addElement("HEAD");
            //ID
            Element ID = HEAD.addElement("ID");
            ID.setText(nx.getId()==null?"":nx.getId());
            //NUMBER 单号
            Element NUMBER = HEAD.addElement("NUMBER");
            NUMBER.setText(nxnum);
            //BIZDATE 业务日期
            Element BIZDATE = HEAD.addElement("BIZDATE");
            BIZDATE.setText(crdate);
            //WTDEP 委托人部门编码
            Element WTDEP = HEAD.addElement("WTDEP");
            WTDEP.setText(nx.getDeptcode()==null?"":nx.getDeptcode());
            //WTSQR 申请人编码
            Element WTSQR = HEAD.addElement("WTSQR");
            WTSQR.setText(nx.getCreater()==null?"":nx.getCreater());
            //BILLSTATUS 单据状态
            Element BILLSTATUS = HEAD.addElement("BILLSTATUS");
            BILLSTATUS.setText("3");
            //AUDITORNUMBER 审核人编码
            Element AUDITORNUMBER = HEAD.addElement("AUDITORNUMBER");
            AUDITORNUMBER.setText(nx.getAuditer()==null?"":nx.getAuditer());
            //AUDITDATE 审核时间
            Element AUDITDATE = HEAD.addElement("AUDITDATE");
            AUDITDATE.setText(audate);
            for(int i=0;i<nxList.size();i++)
            {
                ManuNXinfosModel xzinfo = nxList.get(i);
                //ENTRY节点
                Element ENTRY = ROOT.addElement("ENTRY");
                //PROJECT 项目号
                Element PROJECTNUMBER = ENTRY.addElement("PROJECTNUMBER");
                PROJECTNUMBER.setText(xzinfo.getProjectno()==null?"":xzinfo.getProjectno());
                //OPERNUMBER 协作工序编码
                Element XZGXNUMBER = ENTRY.addElement("XZGXNUMBER");
                XZGXNUMBER.setText(xzinfo.getGxnum()==null?"":xzinfo.getGxnum());
                //MATERIAL 零件编码
                Element MATERIALNUMBER = ENTRY.addElement("MATERIALNUMBER");
                MATERIALNUMBER.setText(xzinfo.getArudm()==null?"":xzinfo.getArudm());
                //QTY 数量
                Element QTY = ENTRY.addElement("QTY");
                QTY.setText(String.valueOf(xzinfo.getQty()));
                //XZGZNR 协作工作内容
                Element XZGZNR = ENTRY.addElement("XZGZNR");
                XZGZNR.setText(xzinfo.getSmnum()==null?"":xzinfo.getSmnum());
                //WTDEP 委托部门编码
                ENTRY.addElement("WTDEP");
                //GZZX 工作中心编码
                Element GZZX = ENTRY.addElement("GZZX");
                GZZX.setText(xzinfo.getWcnum()==null?"":xzinfo.getWcnum());
                //JYGROUP 检验组编码
                Element JYGROUP = ENTRY.addElement("JYGROUP");
                JYGROUP.setText(xzinfo.getCheckgroup()==null?"":xzinfo.getCheckgroup());
                //STDEP 受托部门编码
                Element STDEP = ENTRY.addElement("STDEP");
                STDEP.setText(nx.getXzdeptcode()==null?"":nx.getXzdeptcode());
                //STGZZX 受托工作中心编码
                Element STGZZX = ENTRY.addElement("STGZZX");
                STGZZX.setText(xzinfo.getNxwcnum()==null?"":xzinfo.getNxwcnum());
                //STSB 受托设备编码
                Element STSB = ENTRY.addElement("STSB");
                STSB.setText(xzinfo.getNxdevnum()==null?"":xzinfo.getNxdevnum());
                //MZ 毛重
                Element MZ = ENTRY.addElement("MZ");
                MZ.setText(String.valueOf(xzinfo.getWeights()*1.21));
                //JZ 重量-净重
                Element JZ = ENTRY.addElement("WEIGHTS");
                JZ.setText(String.valueOf(xzinfo.getWeights()));
                //WORKHOUR 定额工时
                Element WORKHOUR = ENTRY.addElement("WORKHOUR");
                WORKHOUR.setText(String.valueOf(xzinfo.getWorkhour()));
            }
            xml = document.asXML();
        }
        return xml;
    }

    //根据外协申请单信息拼接并返回XML
    private String getXMLByWXnum(ManuWX wx)
    {
        String xml="";
        String wxnum = wx.getWxnum();
        List<ManuWXInfosModel> wxList = manuWXinfosvr.getManuWXToERPList(wxnum);
        if(wxList.size()>0)
        {
            Date crdt = wx.getCreatedate()==null?new Date():wx.getCreatedate();
            String crdate = sf.format(crdt);
            //创建document对象
            org.dom4j.Document document = DocumentHelper.createDocument();
            document.setXMLEncoding("UTF-8");
            //创建根节点
            Element ROOT = DocumentHelper.createElement("ROOT");
            document = DocumentHelper.createDocument(ROOT);
            //HEAD节点
            Element HEAD = ROOT.addElement("HEAD");
            //ID
            Element ID = HEAD.addElement("ID");
            ID.setText(wx.getId()==null?"":wx.getId());
            //NUMBER
            Element NUMBER = HEAD.addElement("NUMBER");
            NUMBER.setText(wxnum==null?"":wxnum);
            //REQDEP
            Element REQDEP = HEAD.addElement("REQDEP");
            REQDEP.setText(wx.getDeptcode()==null?"":wx.getDeptcode());
            //REQPER
            Element REQPER = HEAD.addElement("REQPER");
            REQPER.setText(wx.getCreater()==null?"":wx.getCreater());
            //REQDATE
            Element REQDATE = HEAD.addElement("REQDATE");
            REQDATE.setText(crdate);
            for(int i=0;i<wxList.size();i++)
            {
                ManuWXInfosModel wxinfo = wxList.get(i);
                //ENTRY节点
                Element ENTRY = ROOT.addElement("ENTRY");
                //ENTRYID 外协子表行ID
                Element ENTRYID = ENTRY.addElement("ENTRYID");
                ENTRYID.setText(wxinfo.getId()==null?"":wxinfo.getId());
                //PROJECT 项目号
                Element PROJECT = ENTRY.addElement("PROJECT");
                PROJECT.setText(wxinfo.getProjectno()==null?"":wxinfo.getProjectno());
                //MEANUORDER 生产订单号
                Element MEANUORDER = ENTRY.addElement("MEANUORDER");
                MEANUORDER.setText(wxinfo.getScnum()==null?"":wxinfo.getScnum());
                //COLLTYPE 协作类型----- 1工艺指定  3临时
                Element COLLTYPE = ENTRY.addElement("COLLTYPE");
                MEANUORDER.setText("3");
                //MATERIAL 零件编码
                Element MATERIAL = ENTRY.addElement("MATERIAL");
                MATERIAL.setText(wxinfo.getArudm()==null?"":wxinfo.getArudm());
                //LOTNO 批次号
                Element LOTNO = ENTRY.addElement("LOTNO");
                LOTNO.setText(wxinfo.getSmnum()==null?"":wxinfo.getSmnum());
                //WEIGHTS 重量
                Element WEIGHTS = ENTRY.addElement("WEIGHTS");
                WEIGHTS.setText(String.valueOf(wxinfo.getWeights()));
                //OPERNO 工序号
                Element OPERNO = ENTRY.addElement("OPERNO");
                OPERNO.setText(wxinfo.getGxseq()==null?"":wxinfo.getGxseq());
                //OPERNUMBER 工序编号
                Element OPERNUMBER = ENTRY.addElement("OPERNUMBER");
                OPERNUMBER.setText(wxinfo.getGxnum()==null?"":wxinfo.getGxnum());
                //QTY 数量
                Element QTY = ENTRY.addElement("QTY");
                QTY.setText(String.valueOf(wxinfo.getOutqty()));
                //SECDNUMBER 二级部套编码
                Element SECDNUMBER = ENTRY.addElement("SECDNUMBER");
                SECDNUMBER.setText(wxinfo.getPartnum()==null?"":wxinfo.getPartnum());
                //OLDDUTY 原责任中心（部门）编码
                Element OLDDUTY = ENTRY.addElement("OLDDUTY");
                OLDDUTY.setText(wx.getDeptcode()==null?"":wx.getDeptcode());
                //OLDWORK 原工作中心
                Element OLDWORK = ENTRY.addElement("OLDWORK");
                OLDWORK.setText(wxinfo.getWcno()==null?"":wxinfo.getWcno());
                //PLANOUTDATE 计划出厂时间
                Date odt=wxinfo.getOutdate()==null?new Date():wxinfo.getOutdate();
                Element PLANOUTDATE = ENTRY.addElement("PLANOUTDATE");
                PLANOUTDATE.setText(sf.format(odt));
                //PLANBACKDATE 计划回厂时间
                Date idt=wxinfo.getIndate()==null?new Date():wxinfo.getIndate();
                Element PLANBACKDATE = ENTRY.addElement("PLANBACKDATE");
                PLANBACKDATE.setText(sf.format(idt));
                //HOUR 定额工时
                Element HOUR = ENTRY.addElement("HOUR");
                HOUR.setText(String.valueOf(wxinfo.getWorkhour()));
                //NEWDUTY 现责任中心（部门）
                Element NEWDUTY = ENTRY.addElement("NEWDUTY");
                NEWDUTY.setText(wx.getXzdeptcode()==null?"":wx.getXzdeptcode());
                //NEWWORK 现工作中心
                Element NEWWORK = ENTRY.addElement("NEWWORK");
                NEWWORK.setText(wxinfo.getWxwc()==null?"":wxinfo.getWxwc());
            }
            xml = document.asXML();
        }
        return xml;
    }

    //发布到ERP接口
    private void sendToERP(String billid,String entryXML,String ty)
    {
        //调用接口
        String config;
        ManuWX wx = new ManuWX();
        ManuNX nx = new ManuNX();
        if(ty.contains("外协申请"))
        {
            config = "{\"interfaceId\":\"RecvColl\"}";
            wx = manuWXsvr.getById(billid);
        }
        else
        {
            config = "{\"interfaceId\":\"ADDnxwt\"}";
            nx = manuNXsvr.getById(billid);
        }
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("config", config);
        info.put("data", entryXML);
        String xml = WSSoapClient.SoapClientParams("http://192.168.7.15:7800/wmmp-zs/services/WmmpWebservice",
                "bussnessAdapter",
                "http://services.wmmp.com", info);
        try {
            Map<String, Object> code = XmlUtils.parse(xml);
            if ("0".equals(code.get("ERRCODE")))
            {
                if(ty.contains("外协申请"))
                {
                    wx.setRemarks("提交ERP");
                    manuWXsvr.updateById(wx);
                }
                else
                {
                    nx.setRemarks("提交ERP");
                    manuNXsvr.updateById(nx);
                }
                //写日志
                log.info(ty+"ERP传递成功。");
            }
            else
                {
                String ERRTEXT=code.get("ERRTEXT").toString();
                log.info(ty+"ERP接口调用失败："+ERRTEXT);
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }

    //根据工作中心编码获取工作中心名称
    private String getWcNameByNum(String num)
    {
        String wcname;
        QueryWrapper<BasWorkcenter> bcwrapper = new QueryWrapper<BasWorkcenter>().eq("wcno",num);
        BasWorkcenter bc = bwcSvr.getOne(bcwrapper);
        if(bc!=null)
        {
            wcname = bc.getWcname();
        }
        else
        {
            wcname="";
        }
        return wcname;
    }

    //根据设备编码获取设备名称
    private String getDevNameByNum(String num)
    {
        String devname;
        QueryWrapper<BasDevice> bdwrapper = new QueryWrapper<BasDevice>().eq("deviceid",num);
        BasDevice bd = bdSvr.getOne(bdwrapper);
        if(bd!=null)
        {
            devname = bd.getFname();
        }
        else
        {
            devname="";
        }
        return devname;
    }
}
