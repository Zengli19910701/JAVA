package com.example.demo.webservice.icxf.icxfimpl;

import cn.hutool.extra.pinyin.PinyinUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.interfaces.service.ISecurity;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.basic.entity.*;
import com.example.demo.basic.service.*;
import com.example.demo.storage.service.MaterialQCodeService;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.MDMService;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.text.SimpleDateFormat;
import java.util.*;

@WebService
@Service
@AutoPublishWS(publishPath = "GetMDMBaseInfos")
@Slf4j
public class MDMServiceImpl implements MDMService {
    @Autowired
    private IUser iUser;
    @Autowired
    public ISecurity iSecurity;
    @Autowired
    private BasMDMService basMDMService;

    //工号信息
    @Autowired
    private BasProjectService basProjectService;
    //零件信息
    @Autowired
    private BasPartsService basPartsService;
    //工作中心信息
    @Autowired
    private BasWorkcenterService basWorkcenterService;
    //工作中心与设备信息
    @Autowired
    private BasWcDeviceService basWcDeviceService;
    //设备信息-基础
    @Autowired
    private BasDeviceService basDeviceService;
    //班组
    @Autowired
    private TeamService teamService;
    //班组-人员
    @Autowired
    private TeamStaffService teamStaffService;
    //设备分类
    @Autowired
    private BasDeviceTypeService basDeviceTypeService;
    //工装工具分类   现为物料分类
    @Autowired
    private BasKniftoolsTypeService basKniftoolsTypeService;
    //物料信息
    @Autowired
    private BasMaterialService basMaterialService;
    //物料条码信息
    @Autowired
    private MaterialQCodeService materialQCodeService;
    //工装工具
    @Autowired
    private BasKniftoolsService basKniftoolsService;
    //工序信息
    @Autowired
    private BasProcessService basProcessService;
    //产成品信息
    @Autowired
    private BasProducesService basProducesService;

    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    String head = "<?xml version=\"1.0\" encoding=\"utf-8\"?> ";
    //获取主数据 工号信息
    @Override
    public String setProjectsInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String projects)  {
        String rus = errorXML("1", "未解析");
        try
        {
//            projects = head.concat(projects);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(projects);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取项目完整信息
            Iterator it = rootElment.elementIterator("ZZ_PROJECT");
                while (it.hasNext()) {
                    count++;
                    //逐一解析
                    Element element = (Element) it.next();

                    BasProject basProject = new BasProject();
                    //项目编号
                    String pronumber = element.element("CO_CODICE").getTextTrim();
                    basProject.setProjectNo(pronumber);
                    //项目名称
                    String proname = element.element("CO_DESCOM").getTextTrim();
                    basProject.setProjectName(proname);
                    //计划数量
                    String jhsl = element.element("JHSL").getTextTrim();
                    basProject.setJhsl(jhsl);
                    //主制车间
                    String zzcj = element.element("ZZCJBM").getTextTrim();
                    basProject.setMainDept(zzcj);
                    //计量单位
                    String jldw = element.element("JLDW").getTextTrim();
                    basProject.setJldw(jldw);
                    //船东
                    String cd = element.element("CHUANDONG").getTextTrim();
                    basProject.setShipOwner(cd);
                    //船号
                    String ch = element.element("CHUANHAO").getTextTrim();
                    basProject.setShipNo(ch);
                    //订货客户
                    String dhkh = element.element("DHKH").getTextTrim();
                    basProject.setDhkh(dhkh);
                    //工期
                    String gq = element.element("GONGQI").getTextTrim();
                    int timelimit = Integer.parseInt(gq);
                    basProject.setTimeLimit(timelimit);
                    //计划开工时间
                    String jhkgsj = element.element("JHKGSJ").getTextTrim();
                    basProject.setJhkgsj(jhkgsj);
                    //计划完工时间
                    String jhwgsj = element.element("JHWGSJ").getTextTrim();
                    basProject.setJhwgsj(jhwgsj);
                    //交付产品编码
                    String jfcpbm = element.element("JFCPBM").getTextTrim();
                    basProject.setProductNo(jfcpbm);
                    //交付产品名称
                    String jfcpmc = element.element("JFCPMC").getTextTrim();
                    basProject.setProductName(jfcpmc);
                    //是否MES上线
                    String ismes = element.element("ISMES").getTextTrim();
                    basProject.setIsOnMes(ismes);
                    //项目状态
                    String status = element.element("GH_STATUS").getTextTrim();
                    basProject.setProjectState(status);
                    //数据状态
                    String datastatus1 = element.element("DATASTATUS").getTextTrim();
                    int datastatus = Integer.parseInt(datastatus1);
                    basProject.setDatastatus(datastatus);

                    //创建时间
                    basProject.setCreateTime(new Date());

                    List<Object> basProject1 = basProjectService.listObjs(new QueryWrapper<BasProject>().eq("project_no", pronumber));
                    if (basProject1.size() > 0) {
                        BasProject getid = basProjectService.getOne(new QueryWrapper<BasProject>().eq("project_no", pronumber));
                        basProject.setId(getid.getId());
                        basProjectService.updateById(basProject);
                    } else {
                        //添加工号信息表信息
                        basProjectService.save(basProject);
                    }
                }
            log.info("主数据 工号信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;

    }

    //获取主数据 零件信息
    @Override
    public String setPartsInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String parts){
        String rus = errorXML("1", "未解析");
        try
        {
//            parts = head.concat(parts);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(parts);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("ROOT");
            while (it.hasNext()) {
                count++;

                //逐一解析
                Element element = (Element) it.next();

                BasParts basParts =new BasParts();
                //零部件编号
                String arcodice = element.element("ARCODICE").getTextTrim();
                basParts.setArcodice(arcodice);
                //零部件名称
                String arDesart = element.element("AR_DESART").getTextTrim();
                basParts.setArdesart(arDesart);
                //工程图号
                String drawno = element.element("DRAWNO").getTextTrim();
                basParts.setDrawno(drawno);
                //分类_分类名称
                String type = element.element("TYPE").getTextTrim();
                basParts.setType(type);
                //物料属性_名称
                String property = element.element("PROPERTY").getTextTrim();
                basParts.setProperty(property);
                //数据状态
                String status = element.element("STATUS").getTextTrim();
                basParts.setStatus(status);

                List<Object> basParts1 = basPartsService.listObjs(new QueryWrapper<BasParts>().eq("arcodice", arcodice));
                if (basParts1.size() > 0) {
                    BasParts getid = basPartsService.getOne(new QueryWrapper<BasParts>().eq("arcodice", arcodice));
                    basParts.setId(getid.getId());
                    basPartsService.updateById(basParts);
                } else {
                    List<Object> flmc = basKniftoolsTypeService.listObjs(new QueryWrapper<BasKniftoolsType>().eq("mt_name", type));
                    //添加零部件信息表信息
                    if (flmc.size()>0){
                        basPartsService.save(basParts);
                    }else {
                        throw new DocumentException("零部件编码为"+arcodice+"的 分类名称 "+type+" 不存在,请先添加分类");
                    }
                }
            }
            log.info("主数据 零件信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 工作中心信息
    @Override
    public String setWorkCentersInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String workcenters) {
        String rus = errorXML("1", "未解析");
        try
        {
//            workcenters = head.concat(workcenters);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(workcenters);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("CENTRIDILAVORO_S");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                BasWorkcenter basWorkcenter =new BasWorkcenter();
                //工作中心编号
                String gzzxFnumber = element.element("GZZX_FNUMBER").getTextTrim();
                basWorkcenter.setWcno(gzzxFnumber);
                //工作中心名称
                String fname = element.element("FNAME").getTextTrim();
                basWorkcenter.setWcname(fname);
                //所属部门
                String fdepartment = element.element("FDEPARTMENT").getTextTrim();
                basWorkcenter.setDeptno(fdepartment);
                String dept = basMDMService.getDeptName(fdepartment);
                basWorkcenter.setDeptname(dept);
                //所属类别名称
                String lb = element.element("LB").getTextTrim();
                //是否关键中心
                String fiskeyworkcenter = element.element("FISKEYWORKCENTER").getTextTrim();
                basWorkcenter.setFiskeyworkcenter(fiskeyworkcenter);
                //数据状态
                String datastatus1 = element.element("DATASTATUS").getTextTrim();

                //创建时间
                basWorkcenter.setCreateTime(new Date());

                List<Object> BasWc = basWorkcenterService.listObjs(new QueryWrapper<BasWorkcenter>().eq("wcno", gzzxFnumber));
                if (BasWc.size()>0){
                    //更新工作中心信息表信息
                    BasWorkcenter getid = basWorkcenterService.getOne(new QueryWrapper<BasWorkcenter>().eq("wcno", gzzxFnumber));
                    basWorkcenter.setId(getid.getId());
                    basWorkcenterService.updateById(basWorkcenter);
                }else {
                    //添加工作中心信息表信息
                    basWorkcenterService.save(basWorkcenter);
                    //传输成功之后往aps更新最新的设备和工作中心，暂时未考虑设备停用的问题  20180130 曹杰
                }

                List<BasWcDevice> workcenterList = basWcDeviceService.list(new QueryWrapper<BasWcDevice>().eq("wcno", gzzxFnumber));
                if (workcenterList.size()>0){
                    QueryWrapper<BasWcDevice> wrapper = new QueryWrapper<>();
                    wrapper.eq("wcno", gzzxFnumber);
                    basWcDeviceService.remove(wrapper);
                }

                if (lb.equals("设备")) {
                    //分录信息
                    Element itemList = element.element("ROOT");
                    if(itemList!=null){
                        //获取完整信息
                        Iterator it1 = itemList.elementIterator("CENTRIDILAVORO");
                        while (it1.hasNext()) {
                            //逐一解析
                            Element element1 = (Element) it1.next();

                            //工作中心与设备
                            BasWcDevice basWcDevice = new BasWcDevice();

                            basWcDevice.setWcno(gzzxFnumber);
                            basWcDevice.setWcname(fname);
                            basWcDevice.setDeptnum(fdepartment);

                            //资源编码
                            String maCodice = element1.element("MA_CODICE").getTextTrim();
                            if (!maCodice.equals("")){
                                BasDevice basDevice = basDeviceService.getOne(new QueryWrapper<BasDevice>().eq("deviceid", maCodice));
                                if (basDevice == null) {
                                    log.info("设备编码为 " + maCodice + " 的设备不存在");
                                } else {
                                    basWcDevice.setDevnum(maCodice);
                                    basWcDevice.setDevname(basDevice.getFname());

                                    List<Object> BasWcDev = basWcDeviceService.listObjs(new QueryWrapper<BasWcDevice>().eq("wcno", gzzxFnumber).eq("devnum", maCodice));
                                    if (BasWcDev.size() == 0) {
                                        basWcDeviceService.save(basWcDevice);
                                    }
                                }
                            }
                        }
                    }
                }else if(lb.equals("人员")){
                    //分录信息
                    Element itemList = element.element("ROOT");
                    if (itemList!=null){
                        //获取完整信息
                        Iterator it1 = itemList.elementIterator("CENTRIDILAVORO");
                        while (it1.hasNext()) {
                            //逐一解析
                            Element element1 = (Element) it1.next();

                            //工作中心与设备
                            BasWcDevice basWcDevice = new BasWcDevice();

                            basWcDevice.setWcno(gzzxFnumber);
                            basWcDevice.setWcname(fname);
                            basWcDevice.setDeptnum(fdepartment);

                            //资源编码
                            String maCodice = element1.element("MA_CODICE").getTextTrim();
                            if (!maCodice.equals("")){
                                Team basDevice = teamService.getOne(new QueryWrapper<Team>().eq("TEAM_NO", maCodice));
                                if (basDevice == null) {
                                    log.info("班组编码为 " + maCodice + " 的资源不存在");
                                } else {
                                    basWcDevice.setDevnum(maCodice);
                                    basWcDevice.setDevname(basDevice.getTeamName());

                                    List<Object> BasWcDev = basWcDeviceService.listObjs(new QueryWrapper<BasWcDevice>().eq("wcno", gzzxFnumber).eq("devnum", maCodice));
                                    if (BasWcDev.size() == 0) {
                                        basWcDeviceService.save(basWcDevice);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            log.info("主数据 工作中心信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 设备信息
    @Override
    public String setDevicesInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String devices){
        String rus = errorXML("1", "未解析");
        try
        {
//            devices = head.concat(devices);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(devices);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("DEVICE");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                //基础 设备信息表
                BasDevice basDevice = new BasDevice();

                //设备编号
                String deviceid = element.element("DEVICEID").getTextTrim();
                basDevice.setDeviceid(deviceid);
                //固定资产编号
                String assetid = element.element("ASSETID").getTextTrim();
                basDevice.setAssetid(assetid);
                //设备类别
                String ftype = element.element("FTYPE").getTextTrim();
                basDevice.setFtype(ftype);
                //设备名称
                String fname = element.element("FNAME").getTextTrim();
                basDevice.setFname(fname);
                //设备型号
                String fdevicemodel = element.element("FDEVICEMODEL").getTextTrim();
                basDevice.setFdevicemodel(fdevicemodel);
                //设备规格
                String fdevicespecification = element.element("FDEVICESPECIFICATION").getTextTrim();
                basDevice.setFdevicespecification(fdevicespecification);
                //控制系统
                String fcontrolsystem = element.element("FCONTROLSYSTEM").getTextTrim();
                basDevice.setFcontrolsystem(fcontrolsystem);
                //设备别名
                String fdeviceanothername = element.element("FDEVICEANOTHERNAME").getTextTrim();
                basDevice.setFdeviceanothername(fdeviceanothername);
                //设备所属部门
                String department = element.element("DEPARTMENT").getTextTrim();
                basDevice.setDepartment(department);
                //设备类型
                String fdeviceclass = element.element("FDEVICECLASS").getTextTrim();
                basDevice.setFdeviceclass(fdeviceclass);
                //基本计量单位_名称
                String fbasemeasureunit = element.element("FBASEMEASUREUNIT").getTextTrim();
                basDevice.setFbasemeasureunit(fbasemeasureunit);
                //是否关重机台
                String fisprinciple = element.element("FISPRINCIPLE").getTextTrim();
                basDevice.setFisprinciple(fisprinciple);
                //是否数控
                String fisdistribute = element.element("FISDISTRIBUTE").getTextTrim();
                basDevice.setFisdistribute(fisdistribute);
                //转固日期
                String facceptancedate = element.element("FACCEPTANCEDATE").getTextTrim();
                Date facdate = null;
                if(!facceptancedate.equals("")){
                    facdate = sdf.parse(facceptancedate);
                }else {
                    facdate = null;
                }
                basDevice.setFacceptancedate(facdate);
                //供货商
                String fsupplier = element.element("FSUPPLIER").getTextTrim();
                basDevice.setFsupplier(fsupplier);
                //备注
                String fremarks = element.element("FREMARKS").getTextTrim();
                basDevice.setFremarks(fremarks);
                //数据状态
                String status = element.element("ISSEAL").getTextTrim();
                basDevice.setIsseal(status);

                List<Object> basdev = basDeviceService.listObjs(new QueryWrapper<BasDevice>().eq("deviceid", deviceid));
                if (basdev.size() > 0) {
                    BasDevice getid = basDeviceService.getOne(new QueryWrapper<BasDevice>().eq("deviceid", deviceid));
                    basDevice.setId(getid.getId());
                    basDeviceService.updateById(basDevice);
                } else {
                    //添加设备信息表信息BAS_DEVICE
                    basDeviceService.save(basDevice);
                }
            }
            log.info("传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (Exception e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 班组信息
    @Override
    public String setWorkTeamsInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String workteam){
        String rus = errorXML("1", "未解析");
        try
        {
//            workteam = head.concat(workteam);
            //将给定的String文本解析为XML文档并返回新创建的document
            Document document = DocumentHelper.parseText(workteam);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("CLASSGROUP_ZHB");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                //班组信息表
                Team team = new Team();


                //班组编码
                String fnumber = element.element("FNUMBER").getTextTrim();
                team.setTeamNo(fnumber);
                //班组名称
                String fname = element.element("FNAME").getTextTrim();
                team.setTeamName(fname);
                //所属部门
                String fworkshopid = element.element("FWORKSHOPID").getTextTrim();
                team.setWorkshopId(fworkshopid);
                //数据状态
                String datastatus = element.element("DATASTATUS").getTextTrim();

                //创建时间
                team.setCreateTime(new Date());

                List<Object> basteam = teamService.listObjs(new QueryWrapper<Team>().eq("team_no", fnumber));
                if (basteam.size() > 0) {
                    Team getid = teamService.getOne(new QueryWrapper<Team>().eq("team_no", fnumber));
                    team.setId(getid.getId());
                    teamService.updateById(team);
                } else {
                    //班组信息表信息BAS_TEAM
                    teamService.save(team);
                }

                Team teamno = teamService.getOne(new QueryWrapper<Team>().eq("team_no", fnumber));
                List<TeamStaff> BasteamStaff1 = teamStaffService.list(new QueryWrapper<TeamStaff>().eq("bas_team_id", teamno.getId()));
                if (BasteamStaff1.size()>0){
                    QueryWrapper<TeamStaff> wrapper = new QueryWrapper<>();
                    wrapper.eq("bas_team_id", teamno.getId());
                    teamStaffService.remove(wrapper);
                }

                Element rootElment1 = element.element("LIST");
                if (rootElment1 !=null) {
                    //获取完整信息
                    Iterator it1 = rootElment1.elementIterator("CLASSGROUP_EMPLOYEE");
                    while (it1.hasNext()) {
                        //逐一解析
                        Element element1 = (Element) it1.next();

                        //人员编号(班组）
                        String fygid = element1.element("FYGID").getTextTrim();

                        //班组-人员信息表
                        TeamStaff teamStaff = new TeamStaff();

//                    SysUserDO userDO = iUser.getUserByStaffNo(fygid);
//                    if(userDO==null){
//                        throw new DocumentException("新增班组人员失败，用户信息不存在");
//                    }

                        String PdocId = basMDMService.getDocId(fygid);
                        if (fygid.equals("")) {
                            log.info("新增班组人员失败，人员信息不存在");
//                            throw new DocumentException("新增班组人员失败，人员信息不存在");
                        }else {
                            String pername = basMDMService.getDocName(fygid);

                            Team bz = teamService.getOne(new QueryWrapper<Team>().eq("team_no", fnumber));
                            teamStaff.setBasTeamId(bz.getId());
                            teamStaff.setStaffName(pername);
                            teamStaff.setUserId(PdocId);
                            teamStaff.setHideFlag(0);
                            //班组角色
//                    List<SysRoleDO> roleDO = iSecurity.getRolesByUserId(userDO.getId());
//                    if (roleDO.size()>0){
//                        String role ="";
//                        for (int i=0;i<roleDO.size();i++){
//                            role=role+roleDO.get(i).getName();
//                        }
//                        teamStaff.setRoleName(role);
//                    }

                            TeamStaff BasteamStaff = teamStaffService.getOne(new QueryWrapper<TeamStaff>()
                                    .eq("user_id", PdocId)
                                    .ne("bas_team_id", bz.getId())
                                    .eq("hide_flag", 0));
                            if (BasteamStaff == null) {
                                List<Object> ts = teamStaffService.listObjs(new QueryWrapper<TeamStaff>()
                                        .eq("user_id", PdocId)
                                        .eq("bas_team_id", bz.getId())
                                        .eq("hide_flag", 0));
                                //班组人员信息表信息BAS_TEAM_STAFF
                                if (ts.size() == 0) {
                                    teamStaffService.save(teamStaff);
                                } else {
                                    log.info("班组下的人员已存在");
                                }
                            } else {
                                Team t = teamService.getOne(new QueryWrapper<Team>().eq("id", BasteamStaff.getBasTeamId()));
                                throw new DocumentException("新增班组人员失败，人员 " + pername + " 已在 " + t.getTeamName() + " 存在");
//                        throw new DocumentException("添加失败，人员"+userDO.getRealName()+" 已存在于其他班组");
                            }
                        }
                    }
                }
            }
            log.info("主数据 班组信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 人员信息
    @Override
    public String setPersonsInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String user)
    {
        String rus = errorXML("1", "未解析");
        try
        {
//            user = head.concat(user);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(user);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取项目完整信息
            Iterator it = rootElment.elementIterator("UPDATESTAFF");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                //员工编号
                String userno = element.element("USERNO").getTextTrim();
                //员工名称
                String username = element.element("USERNAME").getTextTrim();
                //员工状态_名称
                String states = element.element("STATES").getTextTrim();
                //主要职位_职位名称——职务
                String mainposion = element.element("MAINPOSION").getTextTrim();
                //所在部门
                String dept = element.element("DEPT").getTextTrim();
                //是否特殊工种_名称
                String isspecial = element.element("ISSPECIAL").getTextTrim();
                //是否关重机台操作者_名称
                String isweigh = element.element("ISWEIGH").getTextTrim();
                //职务_职务名称——岗位
                String duty = element.element("DUTY").getTextTrim();
                //数据状态
                String datastatus = element.element("DATASTATUS").getTextTrim();

                //所属集团主键
                String groupId = "ffae76a27c1d4567881cc54b3a428767";
                //所属组织主键
                String organzationId = "d4e41c5720e34a0e9ba2a7be9a5e1636";
                //拼音
                String pinYin = PinyinUtil.getPinyin(username,"");
                //创建用户id
                String createUser  = "93f472b1eee040aeb88fac4b61a8525d";

                //部门主键
                String deptId = basMDMService.getDeptId(dept);
                if(deptId == null){
                    throw new DocumentException("部门不存在，请重新同步部门信息");
                }
                if (duty.equals("")){
                    duty = mainposion;
                }
                //岗位主键
                String postId = basMDMService.getPostId(duty,deptId);
                if (postId == null){
                    postId = UUID.randomUUID().toString().replace("-","").toLowerCase();
                    String typeid = "564a1597c1a644758e3d64201870d6ee";
                    //添加岗位信息
                    basMDMService.insertPosts(postId,duty,groupId,organzationId,deptId,typeid);
                }
                //职务称谓
                String jobName = mainposion;
                if (mainposion.equals("")){
                    jobName = "未维护";
                }
                //职务主键
                String jobId = basMDMService.getJobId(jobName);
                //职务为空时，新增职务信息
                if(jobId == null){
                    jobId = UUID.randomUUID().toString().replace("-","").toLowerCase();
                    basMDMService.insertZW(jobId,jobName,groupId);
                }

                //BD_PERSON_DOC主键(得到32位的uuid)
                String PdocId = basMDMService.getDocId(userno);
                if (PdocId == null){
                    PdocId = UUID.randomUUID().toString().replace("-","").toLowerCase();
                    //添加人员信息 BD_PERSON_DOC
                    basMDMService.insertPerson(PdocId,groupId,organzationId,username,userno,pinYin,createUser);

                    //BD_PERSON_JOB主键(得到32位的uuid)
                    String PjobId = UUID.randomUUID().toString().replace("-","").toLowerCase();
                    //添加人员职务岗位联系
                    basMDMService.insertJob(PdocId,PjobId,groupId,organzationId,userno,postId,jobId,deptId,jobName,createUser);
                }else {
                    //更新同步人员信息
                    basMDMService.updatePerson(userno);
                    //更新同步职务信息
                    basMDMService.updateJob(PdocId,userno,postId,jobId,deptId,jobName);
                }
            }
            log.info("主数据 人员信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }

        return rus;
    }

    //获取主数据 设备分类信息
    @Override
    public String setDeviceTypes(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String devtypes) {
        String rus = errorXML("1", "未解析");
        try
        {
//            devtypes = head.concat(devtypes);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(devtypes);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("FMACCHINE_TYPE");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                BasDeviceType deviceType = new BasDeviceType();
                //分类编码
                String mtCodice = element.element("MT_CODICE").getTextTrim();
                deviceType.setMtCodice(mtCodice);
                //分类名称
                String mtName = element.element("MT_NAME").getTextTrim();
                deviceType.setMtName(mtName);
                //上级分类编码
                String parentMtCodice = element.element("PARENT_MT_CODICE").getTextTrim();
                deviceType.setParentMtCodice(parentMtCodice);

                //创建时间
                deviceType.setCreateTime(new Date());

                List<Object> devtype = basDeviceTypeService.listObjs(new QueryWrapper<BasDeviceType>().eq("mt_codice", mtCodice));
                if (devtype.size() > 0) {
                    basDeviceTypeService.updateById(deviceType);
                } else {
                    //添加设备分类表信息
                    basDeviceTypeService.save(deviceType);
                }
            }
            log.info("主数据 设备分类信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 工装分类信息
    @Override
    public String setGZToolTypes(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String gztypes) {
        String rus = errorXML("1", "未解析");
        try
        {
//            gztypes = head.concat(gztypes);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(gztypes);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("TOOL_TYPE");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                BasKniftoolsType basKniftoolsType = new BasKniftoolsType();
                //分类编码
                String mtCodice = element.element("MT_CODICE").getTextTrim();
                basKniftoolsType.setMtCodice(mtCodice);
                //分类名称
                String mtName = element.element("MT_NAME").getTextTrim();
                basKniftoolsType.setMtName(mtName);
                //上级分类编码
                String parentMtCodice = element.element("PARENT_MT_CODICE").getTextTrim();
                basKniftoolsType.setParentMtCodice(parentMtCodice);
                //数据状态
                String datastatus = element.element("DATASTATUS").getTextTrim();
                basKniftoolsType.setDatastatus(datastatus);

                //创建时间
                basKniftoolsType.setCreateTime(new Date());

                List<Object> roolstype = basKniftoolsTypeService.listObjs(new QueryWrapper<BasKniftoolsType>().eq("mt_codice", mtCodice));
                if (roolstype.size() > 0) {
                    //同步设备分类表信息
                    basKniftoolsTypeService.updateById(basKniftoolsType);
                } else {
                    //添加设备分类表信息
                    basKniftoolsTypeService.save(basKniftoolsType);
                }
            }
            log.info("主数据 工装分类信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 物料信息
    @Override
    public String setBasMaterialInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String material){
        String rus = errorXML("1", "未解析");
        try
        {
//            material = head.concat(material);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(material);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;
            //获取完整信息
            Iterator it = rootElment.elementIterator("HEAD");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                //旧物资编码
                String number = element.element("NUMBER").getTextTrim();
                //材料牌号
                String materialtrademark = element.element("MATERIALTRADEMARK").getTextTrim();
                //基本计量单位
                String baseunit = element.element("BASEUNIT").getTextTrim();
                //物料所属旧分类编码
                String materialgroup = element.element("MATERIALGROUP").getTextTrim();
                //计划员
                String planner = element.element("PLANNER").getTextTrim();
                //默认仓库
                String defaultwarehouse = element.element("DEFAULTWAREHOUSE").getTextTrim();
                //军民品属性_名称
                String jm = element.element("JM").getTextTrim();
                //图号/采购技术协议编号
                String picturenumber = element.element("PICTURENUMBER").getTextTrim();
                //计划部门
                String planorg = element.element("PLANORG").getTextTrim();
                //是否采购检验
                String purcheck = element.element("PURCHECK").getTextTrim();
                //物料大类
                String materialclass = element.element("MATERIALCLASS").getTextTrim();
                //物料属性
                String materialarr = element.element("MATERIALARR").getTextTrim();
                //物料全称
                String name = element.element("NAME").getTextTrim();
                //物料编码
                String newnumber = element.element("NEWNUMBER").getTextTrim();
                //规格型号全称
                String model = element.element("MODEL").getTextTrim();
                //是否虚拟库_名称
                String isvirtual = element.element("ISVIRTUAL").getTextTrim();
                //是否实物代管_名称
                String isphysicallocation = element.element("ISPHYSICALLOCATION").getTextTrim();
                //供应商
                String supply = element.element("SUPPLY").getTextTrim();
                //采购员
                String purperson = element.element("PURPERSON").getTextTrim();
                //收货欠收比率
                String shqsbl = element.element("SHQSBL").getTextTrim();
                //是否批次管理
                String islot = element.element("ISLOT").getTextTrim();
                //密度
                String md = element.element("MD").getTextTrim();
                //是否条码管理
                String isqrman = element.element("ISQRMAN").getTextTrim();
                //是否码单管理
                String ismdman = element.element("ISMDMAN").getTextTrim();
                //收货超收比率
                String shcsbl = element.element("SHCSBL").getTextTrim();
                //保质期
                String bzq = element.element("BZQ").getTextTrim();
                //是否使用批号管理
                String isphman = element.element("ISPHMAN").getTextTrim();
                //是否不控制数量
                String bkssl = element.element("BKSSL").getTextTrim();
                //是否保质期管理
                String isbzqgl = element.element("ISBZQGL").getTextTrim();
                //单位体积毛重
                String dwmjmz = element.element("DWMJMZ").getTextTrim();
                //提前期
                String fleadtime = element.element("FLEADTIME").getTextTrim();
                //领料限额超允差（%）
                String fissinhightlimit = element.element("FISSINHIGHTLIMIT").getTextTrim();
                //数据状态
                String datastauts = element.element("DATASTAUTS").getTextTrim();

                //物料信息
                BasMaterial basMaterial = basMaterialService.getOne(new QueryWrapper<BasMaterial>().eq("oldnumber", number));
                if (basMaterial==null){
                    basMaterial = new BasMaterial();
                }
                basMaterial.setOldnumber(number);
                basMaterial.setMaterialtrademark(materialtrademark);
                basMaterial.setBaseunit(baseunit);
                basMaterial.setMaterialgroup(materialgroup);
                basMaterial.setPlanner(planner);
                basMaterial.setDefaultwarehouse(defaultwarehouse);
                basMaterial.setJm(jm);
                basMaterial.setPicturenumber(picturenumber);
                basMaterial.setPlanorg(planorg);
                basMaterial.setPurcheck(purcheck);
                basMaterial.setMaterialclass(materialclass);
                basMaterial.setMaterialarr(materialarr);
                basMaterial.setName(name);
                basMaterial.setNewnumber(newnumber);
                basMaterial.setModel(model);
                basMaterial.setIsvirtual(isvirtual);
                basMaterial.setIsphysicallocation(isphysicallocation);
                basMaterial.setSupply(supply);
                basMaterial.setPurperson(purperson);
                basMaterial.setShqsbl(shqsbl);
                basMaterial.setIslot(islot);
                basMaterial.setMd(md);
                basMaterial.setIsqrman(isqrman);
                basMaterial.setIsmdman(ismdman);
                basMaterial.setShcsbl(shcsbl);
                basMaterial.setBzq(bzq);
                basMaterial.setIsphman(isphman);
                basMaterial.setBkssl(bkssl);
                basMaterial.setIsbzqgl(isbzqgl);
                basMaterial.setDwmjmz(dwmjmz);
                basMaterial.setFleadtime(fleadtime);
                basMaterial.setFissinhightlimit(fissinhightlimit);
                basMaterial.setDatastauts(datastauts);
                if (basMaterial.getId()==null){
//                    basMaterial.setId(maCodice);
                    basMaterialService.save(basMaterial);
                }else {
                    basMaterialService.updateById(basMaterial);
                }
            }
            log.info("主数据 物料信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (Exception e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 工装工具信息
    @Override
    public String setGZToolsInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String gztools){
        String rus = errorXML("1", "未解析");
        try
        {
//            gztools = head.concat(gztools);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(gztools);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;
            //获取完整信息
            Iterator it = rootElment.elementIterator("TOOL");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                BasKniftools basKniftools = new BasKniftools();

                //旧物资编码
                String maCodice = element.element("MA_CODICE").getTextTrim();
                basKniftools.setMaterialNumber(maCodice);
                //基本计量单位_名称
                String jldw = element.element("JLDW").getTextTrim();
                basKniftools.setWlToolDw(jldw);
                //图号/采购技术协议编号
                String projectnumber = element.element("PROJECTNUMBER").getTextTrim();
                basKniftools.setWlToolLjth(projectnumber);
                //物料全称
                String maDesmac = element.element("MA_DESMAC").getTextTrim();
                basKniftools.setMaNumber(maDesmac);
                basKniftools.setMaDescription(maDesmac);
                //规格
                String wlToolGg = element.element("WL_TOOL_GG").getTextTrim();
                basKniftools.setWlToolGg(wlToolGg);
                //型号
                String wlToolXh = element.element("WL_TOOL_XH").getTextTrim();
                basKniftools.setWlToolXh(wlToolXh);
                //标准号
                String drawno = element.element("DRAWNO").getTextTrim();
                basKniftools.setDrawno(drawno);
                //品牌_工装工具品牌名称
                String wlToolDept = element.element("WL_TOOL_DEPT").getTextTrim();
                basKniftools.setWlToolDept(wlToolDept);
                //物料分类
                String num4Type = element.element("NUM4_TYPE").getTextTrim();
                basKniftools.setNum4Type(num4Type);
                //主参数1
                String param1 = element.element("PARAM1").getTextTrim();
                basKniftools.setParam1(param1);
                //主参数2
                String param2 = element.element("PARAM2").getTextTrim();
                basKniftools.setParam2(param2);
                //主参数3
                String param3 = element.element("PARAM3").getTextTrim();
                basKniftools.setParam3(param3);
                //数据状态
                String datastatus = element.element("DATASTATUS").getTextTrim();
                basKniftools.setMaStato(datastatus);//工具状态

                List<Object> Kniftools = basKniftoolsService.listObjs(new QueryWrapper<BasKniftools>().eq("material_number", maCodice));
                if (Kniftools.size() > 0) {
                    BasKniftools getid = basKniftoolsService.getOne(new QueryWrapper<BasKniftools>().eq("material_number", maCodice));
                    basKniftools.setId(getid.getId());
                    basKniftoolsService.updateById(basKniftools);
                } else {
                    List<Object> flmc = basKniftoolsTypeService.listObjs(new QueryWrapper<BasKniftoolsType>().eq("mt_codice", num4Type));
                    if (flmc.size()>0){
                        basKniftools.setId(maCodice);
                        //添加工装工具信息表信息
                        basKniftoolsService.save(basKniftools);
                    }else {
                        throw new DocumentException("工装编码为"+maCodice+"的 分类编码 "+num4Type+" 不存在");
                    }
                }
//                //物料条码信息
//                MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("M_NUM", maCodice));
//                if (materialQCode==null){
//                    materialQCode = new MaterialQCode();
//                }
//                materialQCode.setMNo(maCodice);
//                materialQCode.setMNum(maCodice);
//                materialQCode.setMName(maDesmac);
//                materialQCode.setCreateDate(new Date());
//                materialQCode.setArCodice(projectnumber);
//                materialQCode.setCoCodice(projectnumber);
//                materialQCode.setGgxh(wlToolGg);
//                materialQCode.setClph(wlToolDept);
//                materialQCode.setJldw(jldw);
//                if (materialQCode.getId()==null){
//                    materialQCodeService.save(materialQCode);
//                }else {
//                    materialQCodeService.updateById(materialQCode);
//                }
            }
            log.info("主数据 工装工具信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 工序信息
    @Override
    public String setProcessesInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String process) {
        String rus = errorXML("1", "未解析");
        try
        {
//            process = head.concat(process);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(process);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;
            //获取完整信息
            Iterator it = rootElment.elementIterator("OPERAZIONI");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                BasProcess basProcess =new BasProcess();
                //工序编号
                String pronumber = element.element("OP_CODICE").getTextTrim();
                basProcess.setFnumber(pronumber);
                //工序名称
                String proname = element.element("OP_DESOPE").getTextTrim();
                basProcess.setFname(proname);
                //数据状态
                String datastatus1 = element.element("DATASTATUS").getTextTrim();
//                int datastatus = Integer.parseInt(datastatus1);
//                basProcess.setHideflag(datastatus);
                //隐藏标识
                basProcess.setHideflag(0);

                List<Object> Process = basProcessService.listObjs(new QueryWrapper<BasProcess>().eq("fnumber", pronumber));
                if (Process.size() > 0) {
                    BasProcess getid = basProcessService.getOne(new QueryWrapper<BasProcess>().eq("fnumber", pronumber));
                    basProcess.setId(getid.getId());
                    basProcessService.updateById(basProcess);
                } else {
                    //添加工序信息表信息
                    basProcessService.save(basProcess);
                }
            }
            log.info("主数据 工序信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 产成品信息
    @Override
    public String setProducesInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String produces) {
        String rus = errorXML("1", "未解析");
        try
        {
//            produces = head.concat(produces);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(produces);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;
            //获取完整信息
            Iterator it = rootElment.elementIterator("FAMIGLIE");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                BasProduces basProduces = new BasProduces();
                //产品编码
                String pronumber = element.element("PRONUMBER").getTextTrim();
                basProduces.setPronumber(pronumber);
                //产品名称
                String proname = element.element("PRONAME").getTextTrim();
                basProduces.setProname(proname);
                //规格型号
                String ggxh = element.element("GGXH").getTextTrim();
                basProduces.setGgxh(ggxh);
                //产品类别
                String typenumber = element.element("TYPENUMBER").getTextTrim();
                basProduces.setTypenumber(typenumber);
                //产品类别_分类名称
                String typename = element.element("TYPENAME").getTextTrim();
                basProduces.setTypename(typename);
                //数据状态
                String datastatus = element.element("DATASTATUS").getTextTrim();
                basProduces.setDatastatus(datastatus);

                //创建时间
                basProduces.setCreateTime(new Date());

                List<Object> Produces = basProducesService.listObjs(new QueryWrapper<BasProduces>().eq("pronumber", pronumber));
                if (Produces.size() > 0) {
                    basProducesService.updateById(basProduces);
                } else {
                    //添加产成品信息表信息
                    basProducesService.save(basProduces);
                }

            }
            log.info("主数据 产成品信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取主数据 岗位信息
    @Override
    public String setPostsInfo(@WebParam(name = "vals",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String posts) {
        String rus = errorXML("1", "未解析");
        try
        {
//            posts = head.concat(posts);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(posts);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;
            //获取完整信息
            Iterator it = rootElment.elementIterator("POSITION");
            while (it.hasNext()) {
                count++;
                //逐一解析
                Element element = (Element) it.next();

                //岗位编号
                String positioncode = element.element("POSITIONCODE").getTextTrim();
                //岗位名称
                String positionname = element.element("POSITIONNAME").getTextTrim();
                //数据状态
                String datastatus = element.element("DATASTATUS").getTextTrim();

                //所属部门id
                String deptId = "000";
                //所属集团主键
                String groupId = "ffae76a27c1d4567881cc54b3a428767";
                //所属组织主键
                String organzationId = "d4e41c5720e34a0e9ba2a7be9a5e1636";
                //岗位类型
                String typeid = "564a1597c1a644758e3d64201870d6ee";

                System.out.println("positioncode:"+positioncode);
                if (basMDMService.selectPostsbyCode(positioncode) > 0){
                    //同步岗位信息
                    basMDMService.updatePosts(positioncode,positionname,deptId);
                }else {
                    //添加岗位信息
                    basMDMService.insertPosts(positioncode,positionname,groupId,organzationId,deptId,typeid);
                }
            }
            log.info("主数据 岗位信息传输成功"+count+"条数据");
            rus = errorXML("0", "传输成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    public String errorXML(String ERRCODE, String ERRTEXT) {
        return "<LIST><ERRCODE>" + ERRCODE + "</ERRCODE><ERRTEXT>" + ERRTEXT + "</ERRTEXT></LIST>";
    }
}
