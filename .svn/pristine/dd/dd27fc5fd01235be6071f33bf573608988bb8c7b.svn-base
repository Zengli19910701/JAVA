package com.example.demo.webservice.icxf.icxfimpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.basic.entity.*;
import com.example.demo.basic.model.BasDevPeopleModel;
import com.example.demo.basic.service.*;
import com.example.demo.basic.service.impl.BasSingleinfoServiceImpl;
import com.example.demo.production.entity.*;
import com.example.demo.production.mapper.ManuOrderMapper;
import com.example.demo.production.service.*;
import com.example.demo.production.service.impl.PlanOrderServiceImpl;
import com.example.demo.station.entity.WsProCheck;
import com.example.demo.station.service.WsProCheckService;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.entity.pickingList;
import com.example.demo.storage.service.ERPPickingService;
import com.example.demo.storage.service.ERPbackingService;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.MaterialQCodeService;
import com.example.demo.storage.service.impl.MaterialQCodeServiceImpl;
import com.example.demo.technology.entity.BOM;
import com.example.demo.technology.entity.HisOrderChange;
import com.example.demo.technology.entity.LaFafm;
import com.example.demo.technology.service.BOMService;
import com.example.demo.technology.service.HisOrderChangeService;
import com.example.demo.technology.service.LaFafmService;
import com.example.demo.technology.service.TecBomService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.ERPService;
import com.example.demo.webservice.icxf.PDMService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebParam;
import javax.jws.WebService;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.text.SimpleDateFormat;
import java.util.*;

@WebService
@Service
@AutoPublishWS(publishPath = "GetERPBills")
@Slf4j
public class ERPServiceImpl implements ERPService {
    //检验组 基础信息-检验组信息BAS_TESTGROUP
    @Autowired
    private BasTestgroupService basTestgroupService;
    //检验组人员信息 基础信息-检验组人员信息BAS_TESTGROUPER
    @Autowired
    private BasTestgrouperService basTestgrouperService;

    @Autowired
    private ERPPickingService erpPickingService;
    @Autowired
    private ERPbackingService erPbackingService;
    @Autowired
    private ImaterialInService imaterialInService;

    //工号 基础数据-项目信息BD_PROJECT
    @Autowired
    private BasProjectService basProjectService;
    //订单 生产管理-计划订单SC_PLANORDERS
    @Autowired
    private PlanOrderService planOrderService;
    //批次 车间管理-生产批次信息WS_MANUBATCHS
    @Autowired
    private ManuOrderService manuOrderService;
    //工序任务 车间管理-派工任务信息WS_ORDERJOBS
    @Autowired
    private ManuProcessService manuProcessService;
    //MES单件 基础数据-单件信息BAS_SINGLEINFO
    @Autowired
    private BasSingleinfoService basSingleinfoService;
    //ERP条码关系对照表 库房管理-物料条码信息ST_MATERIALQCODE
    @Autowired
    private MaterialQCodeService materialQCodeService;

    @Autowired
    private BOMService bomService;

    @Autowired
    private IAceCode iAceCode;

//    //BOM差异变更表 工艺管理-BOM差异变更单主表TEC_BOMCHANGED
//    @Autowired
//    private ;
//    //BOM差异变更表-详细 工艺管理-BOM差异变更单明细TEC_BOMCHANGEDINFO
//    @Autowired
//    private ;

    //内协申请单 生产管理-内协申请单信息SC_MANUNX
    @Autowired
    private ManuNXService manuNXsvr;
    //内协申请单-详细 生产管理-内协申请单详细信息SC_MANUNXINFOS
    @Autowired
    private ManuNXinfosService manuNXinfosvr;
    //外协申请单 生产管理-外协申请单信息SC_MANUWX
    @Autowired
    private ManuWXService manuWXsvr;
    //外协申请单-详细 生产管理-外协申请单详细信息.SC_MANUWXINFOS
    @Autowired
    private ManuWXInfosService manuWXinfosvr;
    //BOM备料表 TEC_BOM
    @Autowired
    TecBomService tecBomService;

    @Autowired
    PDMServiceImpl pDMServiceImpl;

    @Autowired
    WsProCheckService wsProCheckService;

    @Autowired
    LaFafmService laFafmService;

    @Autowired
    HisOrderChangeService hisOrderChangeService;


    String head = "<?xml version=\"1.0\" encoding=\"utf-8\"?> ";

    //获取ERP 领料审批信息
    @Override
    public String UpdatePickingListStatus(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        String now = imaterialInService.getnow();
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            //获取完整信息
            Iterator it = rootElment.elementIterator("PICKING_LIST");
            while (it.hasNext()) {
                count++;

                //逐一解析
                Element element = (Element) it.next();
                //领料单号
                String pickingNo = element.element("PICKING_NO").getTextTrim();
                if (!(pickingNo.isEmpty() || pickingNo == "")) //防分批
                    pickingNo = pickingNo.substring(0, 15);
                //审核人
                String pickingShr = element.element("PICKING_SHR").getTextTrim();
                //审核时间
                String pickingShtime = element.element("PICKING_SHTIME").getTextTrim();

                //分录信息
                Element itemList = element.element("PICKING_LIST_ITEMS");
                Iterator item = itemList.elementIterator("PICKING_LIST_ITEM");

                while (item.hasNext()) {
                    Element itelem = (Element) item.next();
                    //物料编码
                    String arUdm2 = itelem.element("AR_UDM2").getTextTrim();
                    //审核数量
                    String argeeQty = itelem.element("ARGEE_QTY").getTextTrim();
                    //批号
                    String batchNo = itelem.element("BatchNo").getTextTrim();
                    //MES领料单行ID
                    String mesrowno = itelem.element("mesrowno").getTextTrim();
                    //检验人
                    String jyr = itelem.element("jyr").getTextTrim();
                    //检验时间
                    String jyTime = itelem.element("jyTime").getTextTrim();

                    // Update
                    if (erpPickingService.countr(pickingNo, mesrowno) == 0)
                        throw new Exception(pickingNo + "对应的领料单行号" + mesrowno + "在WMES中不存在");
                    erpPickingService.uppickingresult(argeeQty, now, pickingShr, pickingShtime, jyr, jyTime, pickingNo, mesrowno);
                    erpPickingService.uppickingresult2(pickingNo, mesrowno);
                }
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 退料审批
    @Override
    public String UpdateBackingListStatus(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //单据号
            String backingNo = rootElment.element("BACKING_NO").getTextTrim();
            if (erPbackingService.countr(backingNo) == 0){
                throw new Exception(backingNo + "退料单号在WMES中不存在");
            }
            //状态
            String bStatus = rootElment.element("B_STATUS").getTextTrim();
            if (bStatus.equals("通过")){
                bStatus = "10";
            }else if (bStatus.equals("不通过")){
                bStatus = "15";
            }else if (bStatus.equals("待审核")){
                bStatus = "5";
            }
            erPbackingService.upresult(bStatus, backingNo);
            if (bStatus.equals("10")) {
                erPbackingService.upresult2(backingNo);
                erPbackingService.upresult3(backingNo);
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    private void geneData(){

        List<PlanOrder> listPlanOrder = planOrderService.list(new QueryWrapper<PlanOrder>().eq("PROJECTNAME","舵E565-1"));
        //条码计数器
        int count = 1;
        for(int i = 0;i <= listPlanOrder.size()-1;i++){

            for(int j = 0;j<= (int)listPlanOrder.get(i).getQty()-1;j++){
                //获取单件编号
                BasSingleinfo  basSingleinfo = new BasSingleinfo();
                basSingleinfo.setOlCodice(listPlanOrder.get(i).getScnum()+"_01");
                basSingleinfo.setOrderno(j);
                basSingleinfo.setIsVaild("1");
                basSingleinfo.setSingleNo("TEST" + String.valueOf(count));
                basSingleinfoService.save(basSingleinfo);
                //条码对照表
                MaterialQCode materialQCode = new MaterialQCode();
                materialQCode.setMNo(listPlanOrder.get(i).getArcodice());
                materialQCode.setMNum(listPlanOrder.get(i).getArudm());
                materialQCode.setMName(listPlanOrder.get(i).getArdesart());
                materialQCode.setCoCodice(listPlanOrder.get(i).getProjectno());
                materialQCode.setCoDescom(listPlanOrder.get(i).getProjectname());
                materialQCode.setCreateDate(new Date());
                materialQCode.setErpCode("TEST"+String.valueOf(count));
                materialQCode.setArCodice(listPlanOrder.get(i).getArcodice());
                materialQCode.setPartname(listPlanOrder.get(i).getArdesart());
                materialQCode.setQty("1");
                materialQCode.setOlCodice(listPlanOrder.get(i).getScnum()+"_01");
                materialQCode.setPici(listPlanOrder.get(i).getBatchno());
                materialQCode.setDept(listPlanOrder.get(i).getDeptname());
                materialQCode.setQrcontent("TEST" + String.valueOf(count));
                materialQCode.setQrtype("TEST");
                materialQCode.setQrtime(new Date());
                materialQCodeService.save(materialQCode);
                count++;
            }
        }
    }

    //获取ERP 计划订单投放
    @Override
    public String SetOrderPlan(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        //生成测试数据用
//        geneData();
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
//            上述xml包含订单、工序、备料信息，解析后，插入订单表、批次表、单件表、条码对照表、工序任务表、BOM备料表。
//            上述表存在关联关系，如订单表含工号信息、批次表含订单信息、任务表含批次信息、单件表含批次信息、备料表含工序任务信息。
//            装配任务（特定工作中心）投放至装配管控系统。

            //分录信息
            Element itemList1 = rootElment.element("COS");
            Iterator item1 = itemList1.elementIterator("CO");
            while (item1.hasNext()) {
                //逐一解析
                Element element1 = (Element) item1.next();

                // 工号编码
                String coCodice = element1.element("CO_CODICE").getTextTrim();
                // 工号名称
                String coDescom = element1.element("CO_DESCOM").getTextTrim();
                // 工号交货期
                String coDtconfprv = element1.element("CO_DTCONFPRV").getTextTrim();

                //校验工号基础数据是否存在、是否MES上线工号
                //基础数据-项目信息
                BasProject basProject = basProjectService.getOne(new QueryWrapper<BasProject>().eq("project_no", coCodice));
                if (basProject == null){
//                    throw new Exception("工号基础数据不存在");
                    log.info("工号基础数据不存在");
                    BasProject newbasProject =new BasProject();
                    newbasProject.setProjectNo(coCodice);
                    newbasProject.setProjectName(coDescom);
                    newbasProject.setQwjfq(coDtconfprv);
                    newbasProject.setProjectState("1");
                    newbasProject.setDhkh("gallop");
                    newbasProject.setCreateTime(new Date());
                    basProjectService.save(newbasProject);
                }else{
                    if ((basProject.getIsOnMes() == null? "":basProject.getIsOnMes()).equals("false")){
                        throw new Exception("工号不是MES上线工号");
                    }else {
                        log.info("工号基础数据已存在");
                    }
                }

                //分录信息
                Element itemList2 = element1.element("RCS");
                Iterator item2 = itemList2.elementIterator("RC");
                while (item2.hasNext()) {
                    //逐一解析
                    Element element2 = (Element) item2.next();
                    // 订单号
                    String rcCodice = element2.element("RC_CODICE").getTextTrim();
                    // 节点ID
                    String snodeid = element2.element("SNODEID").getTextTrim();
                    // 二级部套编码
                    String partno2 = element2.element("PARTNO2").getTextTrim();
                    // 技术员
                    String rounter = element2.element("Rounter").getTextTrim();
                    // 零件图号
                    String rcArcodice = element2.element("RC_ARCODICE").getTextTrim();
                    // 零部件编码
                    String arUdm2 = element2.element("AR_UDM2").getTextTrim();
                    // 零部件名称
                    String arDesart = element2.element("AR_DESART").getTextTrim();
                    // 物料属性
                    String ctCodice = element2.element("CT_CODICE").getTextTrim();
                    // BOM路径
                    String bomUrl = element2.element("BOM_URL").getTextTrim();
                    // 成本对象编码
                    String objectCode = element2.element("OBJECT_CODE").getTextTrim();
                    // 订单数量
                    String rcQta = element2.element("RC_QTA").getTextTrim();
                    // 重量（净重）
                    String weights = element2.element("WEIGHTS").getTextTrim();
                    // 计划开始日期
                    String rcDtinprv = element2.element("RC_DTINPRV").getTextTrim();
                    // 计划结束日期
                    String rcDtcons = element2.element("RC_DTCONS").getTextTrim();
                    // 生产批次号
                    String lotno = element2.element("LOTNO").getTextTrim();
                    // 船检钢印标识
                    String boatcheckState = element2.element("BOATCHECK_STATE").getTextTrim();
                    // 主承制部门
                    String deptName = element2.element("DEPT_NAME").getTextTrim();
                    // 装配工艺版本号
                    String cicliCodice = element2.element("CICLI_CODICE").getTextTrim();
                    // 关重属性
                    String weigh = element2.element("WEIGH").getTextTrim();
                    // BOM序号
                    String bomOrder = element2.element("BOM_ORDER").getTextTrim();
                    // 炉批号
                    String batchno = element2.element("BATCHNO").getTextTrim();
                    // 备注
                    String beizhu = element2.element("BEIZHU").getTextTrim();

                    //插入订单表
                    PlanOrder planOrder = planOrderService.getOne(new QueryWrapper<PlanOrder>().eq("projectno", coCodice).eq("scnum",rcCodice));
                    if (planOrder == null){
                        planOrder = new PlanOrder();
                    }
                    planOrder.setProjectno(coCodice);
                    planOrder.setProjectname(coDescom);
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date CoDtconfprv= sdf.parse(coDtconfprv);
                    planOrder.setCodtconfprv(CoDtconfprv);
                    planOrder.setScnum(rcCodice);
                    planOrder.setSnodeid(snodeid);
                    planOrder.setPartnum(partno2);
                    planOrder.setRounter(rounter);
                    planOrder.setArcodice(rcArcodice);
                    planOrder.setArudm(arUdm2);
                    planOrder.setArdesart(arDesart);
                    planOrder.setCtcodice(ctCodice);
                    planOrder.setBomurl(bomUrl);
                    planOrder.setObjectcode(objectCode);
                    planOrder.setQty(Double.parseDouble(rcQta));
                    planOrder.setWeights(Double.parseDouble(weights));
                    SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date scdtinprv = sdf1.parse(rcDtinprv);
                    planOrder.setScdtinprv(scdtinprv);
                    Date scdtcons = sdf1.parse(rcDtcons);
                    planOrder.setScdtcons(scdtcons);
                    planOrder.setLotno(lotno);
                    planOrder.setBoatcheck(boatcheckState);
                    planOrder.setDeptname(deptName);
                    planOrder.setCiclicodice(cicliCodice);
                    planOrder.setArweight(weigh);
                    planOrder.setBomorder(bomOrder);
                    planOrder.setBatchno(batchno);
                    planOrder.setRemarks(beizhu);
                    planOrder.setCreatetime(new Date());
                    planOrder.setStatus("4");
//                    planOrder.sc
                    if (planOrder.getId() == null){
                        planOrderService.save(planOrder);
                    }else {
                        planOrderService.updateById(planOrder);
                    }

                    //批次表
                    //插入批次表时，在订单号后+“_01”，作为初始批次号;
                    //批次表计划开始、计划结束、数量等信息与订单表一致；
                    ManuOrder manuOrder= manuOrderService.getOne(new QueryWrapper<ManuOrder>().eq("ol_codice", rcCodice+"_01"));
                    if (manuOrder == null){
                        manuOrder = new ManuOrder();
                    }
                    manuOrder.setArCodice(rcArcodice);
//                    manuOrder.set(cicliCodice);//装配工艺版本号,版次
                    manuOrder.setOlDtinprv(scdtinprv);
                    manuOrder.setOlDtfiprv(scdtcons);
                    if (rcQta == ""){
                        throw new Exception("生产批次 数量为空");
                    }
                    manuOrder.setOlQta(Integer.parseInt(rcQta));
                    manuOrder.setOlDesodl(rcCodice);
                    manuOrder.setOlStatus("05");
                    manuOrder.setCreateDate(new Date());
                    if (manuOrder.getOlCodice() == null){
                        manuOrder.setOlCodice(rcCodice+"_01");
                        PlanOrder jhdd = planOrderService.getOne(new QueryWrapper<PlanOrder>().eq("projectno", coCodice).eq("scnum",rcCodice));
                        manuOrder.setRcId(jhdd.getId());
                        manuOrderService.save(manuOrder);
                    }else {
                        manuOrderService.updateById(manuOrder);
                    }

                    for (int i=1;i<=Integer.parseInt(rcQta);i++){
                        //新增单件表信息
                        List<BasSingleinfo> listSingle = basSingleinfoService.list(new QueryWrapper<BasSingleinfo>().like("ol_codice", rcCodice)
                                .eq("orderno", i));
                        if(listSingle.size() == 0){
                            //获取单件编号
                            String  singleNo = iAceCode.getNextNum("znzz-szf-a", "singleInfos");
                            BasSingleinfo  basSingleinfo = new BasSingleinfo();
                            basSingleinfo.setOlCodice(rcCodice+"_01");
                            basSingleinfo.setOrderno(i);
                            basSingleinfo.setIsVaild("1");
                            basSingleinfo.setSingleNo("P"+singleNo);
                            basSingleinfoService.save(basSingleinfo);

                            //条码对照表
                            MaterialQCode materialQCode = new MaterialQCode();
                            materialQCode.setMNo(rcArcodice);
                            materialQCode.setMNum(arUdm2);
                            materialQCode.setMName(arDesart);
                            materialQCode.setCoCodice(coCodice);
                            materialQCode.setCoDescom(coDescom);
                            materialQCode.setCreateDate(new Date());
                            materialQCode.setErpCode("P"+singleNo);
                            materialQCode.setArCodice(rcArcodice);
                            materialQCode.setPartname(arDesart);
                            materialQCode.setQty("1");
                            materialQCode.setOlCodice(rcCodice+"_01");
                            materialQCode.setPici(batchno);
                            materialQCode.setDept(deptName);
                            materialQCode.setQrcontent("P"+singleNo);
                            materialQCode.setQrtype("P");
                            materialQCode.setQrtime(new Date());
                            materialQCodeService.save(materialQCode);
                        }
                    }

                    //分录信息
                    Element itemList3 = element2.element("LAS");
                    Iterator item3 = itemList3.elementIterator("LA");
                    while (item3.hasNext()) {
                        //逐一解析
                        Element element3 = (Element) item3.next();
                        // 工序号
                        String laCodseq = element3.element("LA_CODSEQ").getTextTrim();
                        // 工艺路线编码
                        String snodeid3 = element3.element("SNODEID").getTextTrim();
                        // 工序编码
                        String opCodice = element3.element("OP_CODICE").getTextTrim();
                        // 工作中心编码
                        String clCodice = element3.element("CL_CODICE").getTextTrim();
                        // 关键/非关键
                        String cpIsKey = element3.element("CP_IS_KEY").getTextTrim();
                        if (cpIsKey.equals("TRUE") || cpIsKey.equals("True") || cpIsKey.equals("true")) {
                            cpIsKey = "1";
                        } else {
                            cpIsKey = "0";
                        }
                        // 工艺属性  机加/装配/焊接
                        String cpAttribute = element3.element("CP_ATTRIBUTE").getTextTrim();
                        // 定额工时
                        String cpRaTime = element3.element("CP_RA_TIME").getTextTrim();
                        // 委外类型
                        String cpSynergic = element3.element("CP_SYNERGIC").getTextTrim();
                        // 主承制部门
                        String departmentno = element3.element("DEPARTMENTNO").getTextTrim();
                        // 资料编号
                        String datanum = element3.element("DATANUM").getTextTrim();
                        // 数控程序编号
                        String nc = element3.element("NC").getTextTrim();
                        //工序任务表 .eq("LA_CONTENT","工序")
                        ManuProcess manuProcess = manuProcessService.getOne(new QueryWrapper<ManuProcess>()
                                .eq("la_codseq", laCodseq)
                                .eq("ol_codice",rcCodice+"_01"));
                        if (manuProcess == null){
                            manuProcess = new ManuProcess();
                        }
                        manuProcess.setOlCodice(rcCodice+"_01");
                        manuProcess.setLaCodseq(laCodseq);
                        manuProcess.setSnodeid(snodeid3);
                        manuProcess.setOpCodice(opCodice);
                        manuProcess.setClCodice(clCodice);
                        manuProcess.setCpIsKey(cpIsKey);
                        manuProcess.setCpAttribute(cpAttribute);
                        manuProcess.setCpRaTime(Double.parseDouble(cpRaTime));
                        manuProcess.setCpSynergic(cpSynergic);
                        manuProcess.setDepartmentno(departmentno);
                        manuProcess.setDatanum(datanum);
                        manuProcess.setNc(nc);
                        manuProcess.setLaStatus("05");
                        manuProcess.setCpFlag("工序");
                        manuProcess.setLaQntprv(Double.parseDouble(rcQta));
                        manuProcess.setLaChangenote("订单投放");
                        if (manuProcess.getLaId()==null){
                            manuProcessService.save(manuProcess);
                        }else {
                            manuProcessService.updateById(manuProcess);
                        }

                        //解析完毕后，调用PDM接口：获取工序工步数据、工序工具数据、工序检验数据;
                        //根据工序获取工步
//                        pDMServiceImpl.getLacodseq(rcCodice,rcArcodice,laCodseq,snodeid3);
//                        //根据工序获取工具
//                        pDMServiceImpl.getProcessFrockData(rcCodice,rcArcodice,laCodseq,snodeid3);
//                        //根据工序获取检验
//                        pDMServiceImpl.getCheckInfo(rcCodice,rcArcodice,laCodseq,snodeid3);
                    }

                    //分录信息
                    Element itemList4 = element2.element("BOMS");
                    Iterator item4 = itemList4.elementIterator("BOM");
                    while (item4.hasNext()) {
                        //逐一解析
                        Element element4 = (Element) item4.next();
                        // BOM编码
                        String bomCode = element4.element("BOM_CODE").getTextTrim();
                        // 工序号
                        String laCodseq4 = element4.element("LA_CODSEQ").getTextTrim();
                        // 物料名称
                        String arDesart4 = element4.element("AR_DESART").getTextTrim();
                        // 图号
                        String arFiglio = element4.element("AR_FIGLIO").getTextTrim();
                        // 是否检验项 0 非 1 是
                        String ischeck = element4.element("ISCHECK").getTextTrim();
                        // 物料编码
                        String arUdm24 = element4.element("AR_UDM2").getTextTrim();
                        // 规格型号
                        String materialSpec = element4.element("MATERIAL_SPEC").getTextTrim();
                        // 材料牌号
                        String clph = element4.element("CLPH").getTextTrim();
                        // 计量单位
                        String arUdm = element4.element("AR_UDM").getTextTrim();
                        // 通用/非通用 0 非通用件 1 通用件
                        String isGeneral = element4.element("IS_GENERAL").getTextTrim();
                        if (isGeneral == "" || isGeneral == "null") {
                            isGeneral = "0";
                        } else if (isGeneral != "0") {
                            isGeneral = "1";
                        }
                        // 数量
                        String dbQtanec = element4.element("DB_QTANEC").getTextTrim();
                        // 领料仓库
                        String erpWar = element4.element("ERP_WAR").getTextTrim();
                        // 是否虚拟库物料
                        String isVirtual = element4.element("IS_VIRTUAL").getTextTrim();
                        if (isVirtual.equals("FALSE") || isVirtual.equals("False") || isVirtual.equals("false")) {
                            isVirtual = "0";
                        } else if (isVirtual.equals("TRUE") || isVirtual.equals("True") || isVirtual.equals("true")) {
                            isVirtual = "1";
                        }
                        // 下料尺寸
                        String materialSize = element4.element("MATERIAL_SIZE").getTextTrim();
                        // 下料件数
                        String materialQty = element4.element("MATERIAL_QTY").getTextTrim();
                        // 分录备注
                        String entryBeizhu = element4.element("ENTRY_BEIZHU").getTextTrim();
                        // 是否转用 0否1是
                        String isSwitch = element4.element("IS_SWITCH").getTextTrim();
                        // 是否客供件  0否1是
                        String isKgj = element4.element("IS_KGJ").getTextTrim();
                        // 是否外包件  0否1是
                        String isWbj = element4.element("IS_WBJ").getTextTrim();
                        // BOM序号
                        String bomxh = element4.element("BOMXH").getTextTrim();
                        // 领料部门编码
                        String applyDeptment = element4.element("APPLY_DEPTMENT").getTextTrim();
                        //BOM备料表
                        BOM bom = bomService.getOne(new QueryWrapper<BOM>().eq("bomorder", bomxh).eq("arudm",arUdm24));
                        if (bom == null){
                            bom = new BOM();
                        }
                        //根据生产批号、工序号获取任务表ID
                        ManuProcess one = manuProcessService.getOne(new QueryWrapper<ManuProcess>().eq("OL_CODICE", rcCodice+"_01").eq("LA_CODSEQ", laCodseq4));
                        if(one.getLaId().length()>0){
                            bom.setLaid(one.getLaId());
                        }
                        bom.setInventoryid(coCodice);
                        bom.setArfiglio(arFiglio);
                        bom.setParentid(laCodseq4);//工序任务id
                        bom.setDbqtanec(Double.valueOf(dbQtanec));
                        Double js = Double.valueOf(dbQtanec)/Integer.parseInt(rcQta);
                        bom.setDbjnum(js);
                        bom.setErpwar(erpWar);
                        bom.setIsflag("0");
                        bom.setBomcode(bomCode);
                        bom.setArudm(arUdm24);
                        bom.setArdesart(arDesart4);
                        bom.setTecversionid(materialSpec);
                        bom.setClph(clph);
                        bom.setJldw(arUdm);
                        bom.setIsvirtual(isVirtual);
                        bom.setMaterialsize(materialSize);
                        bom.setMaterialqty(materialQty);
                        bom.setIsgeneral(isGeneral);
                        bom.setEntrynote(entryBeizhu);
                        bom.setIswbj(isWbj);
                        bom.setIskgj(isKgj);
                        bom.setBomorder(bomxh);
                        bom.setIsswitch(isSwitch);
                        bom.setIscheck(ischeck);
                        bom.setApplydeptment(applyDeptment);
                        bom.setCreatetime(new Date());
                        if (bom.getId() == null){
                            bomService.save(bom);
                        }else {
                            log.info("bom信息已存在");
                            bomService.updateById(bom);
                        }
                    }
                }
            }
            //标明正在进行订单投放，关系到aps排产导入

            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 计划订单时间变更
    @Override
    public String UpdateOrderTime(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //工号编码
            String coCodice = rootElment.element("co_codice").getTextTrim();
            //工号交货期
            String coDtconfprv = rootElment.element("co_dtconfprv").getTextTrim();

            //分录信息
            Element itemList = rootElment.element("RCS");
            Iterator item = itemList.elementIterator("RC");
            while (item.hasNext()) {
                Element itelem = (Element) item.next();
                //订单号
                String rcCodice = itelem.element("rc_codice").getTextTrim();
                //零件图号
                String rcArcodice = itelem.element("rc_arcodice").getTextTrim();
                //计划开始时间
                String rcDtinprv = itelem.element("rc_dtinprv").getTextTrim();
                //计划结束时间
                String rcDtcons = itelem.element("rc_dtcons").getTextTrim();

                //根据订单号，更新订单的计划开始、计划结束时间
                PlanOrder planOrder = planOrderService.getOne(new QueryWrapper<PlanOrder>().eq("projectno", coCodice).eq("scnum",rcCodice));
                if (planOrder==null){
                    throw new Exception("生产订单号为"+rcCodice+" 的计划订单不存在");
                }
                planOrder.setArcodice(rcArcodice);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date startdate= sdf.parse(rcDtinprv);
                planOrder.setScdtinprv(startdate);
                Date enddate= sdf.parse(rcDtcons);
                planOrder.setScdtcons(enddate);
                planOrderService.updateById(planOrder);
                //批次表时间同步更改
                ManuOrder manuOrder =  manuOrderService.getOne(new QueryWrapper<ManuOrder>().eq("rc_id", rcCodice).eq("ar_codice",rcArcodice));
                if (manuOrder==null){
                    throw new Exception("计划订单号为"+rcCodice+" 的批次信息不存在");
                }
                manuOrder.setOlDtinprv(startdate);
                manuOrder.setOlDtfiprv(enddate);
                manuOrderService.updateById(manuOrder);
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 条码信息
    @Override
    public String BarcodeManagement(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //获取完整信息
            Iterator it = rootElment.elementIterator("ERP_Codes");
            while (it.hasNext()) {
                //逐一解析
                Element element = (Element) it.next();

                //物料编码
                String mNum = element.element("M_Num").getTextTrim();
                //图号
                String mNo = element.element("M_No").getTextTrim();
                //工号编码
                String mName = element.element("M_Name").getTextTrim();
                //ERP条码
                String erpCode = element.element("ERP_Code").getTextTrim();
                //工号编码
                String coCodice1 = element.element("co_codice").getTextTrim();
                //工号名称
                String coDescom = element.element("co_descom").getTextTrim();
                //规格型号
                String ggxh = element.element("GGXH").getTextTrim();
                //材料牌号
                String clph = element.element("CLPH").getTextTrim();
                //计量单位
                String jldw = element.element("JLDW").getTextTrim();
                //生产日期
                String ccrq = element.element("CCRQ").getTextTrim();
                //保质期到期日期
                String bzqdqsj = element.element("BZQDQSJ").getTextTrim();
                // 批次
                String pici = element.element("PiCi").getTextTrim();
                // 备注
                String beizhu = element.element("BEIZHU").getTextTrim();
                //零部件名称
                String partname = element.element("partName").getTextTrim();
                //MES行ID
                String mesrowno = element.element("MESROWNO").getTextTrim();
                //下料尺寸
                String cuttingsize = element.element("cuttingSize").getTextTrim();

//                1、将零件与条码的对照关系存在条码关系对照表；
//                2、重复推送的注意按照条码更新。
                //条码对照表
                MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("erp_code", erpCode));
                if (materialQCode==null){
                    materialQCode=new MaterialQCode();
                }
                materialQCode.setMNum(mNum);
                materialQCode.setMNo(mNo);
                materialQCode.setMName(mName);
                materialQCode.setErpCode(erpCode);
                materialQCode.setCoCodice(coCodice1);
                materialQCode.setCoDescom(coDescom);
                materialQCode.setArCodice(mNo);
//                materialQCode.setPici();
                materialQCode.setGgxh(ggxh);
                materialQCode.setClph(clph);
                materialQCode.setJldw(jldw);
                //生产日期
                //保质期到期日期
                materialQCode.setOlCodice(pici);
                materialQCode.setBeizhu(beizhu);
                materialQCode.setPartname(partname);
                materialQCode.setErroMsg(mesrowno);
                materialQCode.setCuttingsize(cuttingsize);
                materialQCode.setQrtype("1");
                if (materialQCode.getId()==null||materialQCode.getId().equals("")){
                    materialQCode.setCreateDate(new Date());
                    materialQCodeService.save(materialQCode);
                }else {
                    materialQCodeService.updateById(materialQCode);
                }
                //同步单件信息
                BasSingleinfo basSingleinfo = basSingleinfoService.getOne(new QueryWrapper<BasSingleinfo>().eq("ol_codice", pici));
                if (basSingleinfo==null){
                    basSingleinfo=new BasSingleinfo();
                }
                basSingleinfo.setSingleNo(erpCode);
                if (basSingleinfo.getId()!=null&&!materialQCode.getId().equals("")){
                    basSingleinfoService.updateById(basSingleinfo);
                }else {
                    log.info("批次号为"+pici+"的单件不存在");
                }
            }
            rus =errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 物料代用关系  --不需要
    @Override
    public String MESERPMaterSub(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("0", "传输成功");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //工号编码
            String coCodice = rootElment.element("CO_CODICE").getTextTrim();
            //物料编码
            String arCodice = rootElment.element("AR_CODICE").getTextTrim();
            //替代后物料编码
            String replacename = rootElment.element("REPLACENAME").getTextTrim();
            //替代后数量
            String replaceqty = rootElment.element("REPLACEQTY").getTextTrim();
            //替代后物料图号
            String replaceArFiglio = rootElment.element("REPLACE_AR_FIGLIO").getTextTrim();
            //替代后物料名称
            String replaceArDesart = rootElment.element("REPLACE_AR_DESART").getTextTrim();
            //替代后规格型号
            String replaceMaterialSpec = rootElment.element("REPLACE_MATERIAL_SPEC").getTextTrim();
            //替代后计量单位
            String replaceArUdm = rootElment.element("REPLACE_AR_UDM").getTextTrim();
            //替代后材料牌号
            String replaceArClph = rootElment.element("REPLACE_AR_CLPH").getTextTrim();
            //替代后下料尺寸
            String replaceMaterialSize = rootElment.element("REPLACE_MATERIAL_SIZE").getTextTrim();
            //替代后下料件数
            String replaceMaterialQty = rootElment.element("REPLACE_MATERIAL_QTY").getTextTrim();
            //替代后通用/非通用
            String replaceIsGeneral = rootElment.element("REPLACE_IS_GENERAL").getTextTrim();

//            1、根据工号编码、物料编码在备料表找到行ID,将代用记录插入物料代用记录表；
//            2、根据备料表行ID，跟新领料单字段

        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 传递BOM差异变更单
    @Override
    public String SetOrderPlanUpdate(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("0", "传输成功");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            //分录信息  工号
            Element itemList1 = rootElment.element("COS");
            Iterator item1 = itemList1.elementIterator("CO");
            while (item1.hasNext()) {
                //逐一解析
                Element element1 = (Element) item1.next();
                String coCodice = element1.element("co_codice").getTextTrim();// 工号编码
                String coDescom = element1.element("co_descom").getTextTrim();// 工号名称
                String coDtconfprv = element1.element("co_dtconfprv").getTextTrim();// 工号交货期
                //更改类型  ---U表示修改;I表示新增;D表示删除
                String updateType = element1.element("update_type").getTextTrim();
                //分录信息  订单
                Element itemList2 = element1.element("RCS");
                Iterator item2 = itemList2.elementIterator("RC");
                while (item2.hasNext()) {
                    //逐一解析
                    Element element2 = (Element) item2.next();
                    String rcCodice = element2.element("rc_codice").getTextTrim();// 订单号
                    String partno2 = element2.element("partNo2").getTextTrim();// 二级部套编码
                    String rcArcodice = element2.element("rc_arcodice").getTextTrim();// 零件图号
                    String snodeid = element2.element("SNODEID").getTextTrim();// 节点ID
                    String arUdm2 = element2.element("ar_udm2").getTextTrim();// 零部件编码
                    String arDesart = element2.element("ar_desart").getTextTrim();// 零部件名称
                    String bomUrl = element2.element("Bom_url").getTextTrim();// BOM路径
                    String rcQta = element2.element("rc_qta").getTextTrim();// 订单数量
                    String weights = element2.element("WEIGHTS").getTextTrim();// 重量（净重）
                    String rcDtinprv = element2.element("rc_dtinprv").getTextTrim();// 计划开始日期
                    String rcDtcons = element2.element("rc_dtcons").getTextTrim();// 计划结束日期
                    String boatcheckState = element2.element("BoatCheck_State").getTextTrim();// 船检钢印标识
                    String deptName = element2.element("Dept_name").getTextTrim();// 主承制部门
                    String cicliCodice = element2.element("cicli_codice").getTextTrim();// 零件工艺版本号
                    String ctCodice = element2.element("ct_codice").getTextTrim();// 物料属性
                    String weigh = element2.element("Weigh").getTextTrim();// 关重属性
                    String rounter = element2.element("Rounter").getTextTrim();// 技术员
                    String bomOrder = element2.element("Bom_order").getTextTrim();// BOM序号
                    String beizhu = element2.element("BEIZHU").getTextTrim();// 零件备注
                    String rcUpdateType = element2.element("RC_update_type").getTextTrim();// 订单修改类型

                    String prodFlag = "true";//订单变更条件标识
                    String lasFlag = "true";//工序变更条件标识
                    String bomFlag = "true";//备料变更条件标识

                    //获取当前生产计划订单信息
                    PlanOrder planOrder = planOrderService.getOne(new QueryWrapper<PlanOrder>().eq("projectno", coCodice).eq("scnum",rcCodice));
                    if (planOrder == null){
//                        throw new Exception("订单号为"+rcCodice+"的订单不存在");
                        continue;
                    }
                    int oldQty = (int) planOrder.getQty();
                    int newQty = Integer.valueOf(rcQta);
                    PlanOrder newplanOrder = new PlanOrder();
                    newplanOrder.setId(planOrder.getId());
                    newplanOrder.setPartnum(partno2);// 二级部套编码
                    newplanOrder.setArcodice(rcArcodice);// 零件图号
                    newplanOrder.setProjectno(coCodice);// 工号编码
                    newplanOrder.setProjectname(coDescom);// 工号名称
                    newplanOrder.setSnodeid(snodeid);// 节点ID
                    newplanOrder.setArudm(arUdm2);// 零部件编码
                    newplanOrder.setArdesart(arDesart);// 零部件名称
                    newplanOrder.setBomurl(bomUrl);// BOM路径
                    newplanOrder.setQty(Double.parseDouble(rcQta));// 订单数量
                    newplanOrder.setWeights(Double.parseDouble(weights));// 重量（净重）
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date startdate= sdf.parse(rcDtinprv);// 计划开始日期
                    newplanOrder.setScdtinprv(startdate);
                    Date enddate= sdf.parse(rcDtcons);// 计划结束日期
                    newplanOrder.setScdtcons(enddate);
                    newplanOrder.setBoatcheck(boatcheckState);// 船检钢印标识
                    newplanOrder.setDeptname(deptName);// 主承制部门
                    newplanOrder.setCiclicodice(cicliCodice);// 零件工艺版本号
                    newplanOrder.setCtcodice(ctCodice);// 物料属性
                    newplanOrder.setArweight(weigh);// 关重属性
                    newplanOrder.setRounter(rounter);// 技术员
                    newplanOrder.setBomorder(bomOrder);// BOM序号
                    newplanOrder.setRemarks(beizhu);// 零件备注
                    //存取工序、备料信息
                    List<Map<String,Object>> lasList = new ArrayList<Map<String,Object>>();
                    lasList.clear();
                    List<Map<String,Object>> bomList = new ArrayList<Map<String,Object>>();
                    bomList.clear();
                    //获取生产批次并按照分批顺序号进行排序
                    List<ManuOrder> manuOrderList = manuOrderService.list(new QueryWrapper<ManuOrder>().eq("rc_id", planOrder.getId()).orderByDesc("SX"));

                    //获取生产批次信息
                    List<String>  olCodiceList = new ArrayList<>();
                    manuOrderList.forEach(val ->{
                        olCodiceList.add(val.getOlCodice());
                    });
                    //获取订单对应任务信息
                    List<ManuProcess> processList = manuProcessService.list(new QueryWrapper<ManuProcess>().in("ol_codice", olCodiceList));
                    //获取订单对应任务ID
                    List<String>  laidList = new ArrayList<>();
                    processList.forEach(val ->{
                        laidList.add(val.getLaId());
                    });
                    //获取订单已领料数量（所有备料）
                    List<BOM> tecbomList = tecBomService.list(new QueryWrapper<BOM>().ne("PICKUPSTATUS", "1").in("LAID", laidList));
                    if(rcUpdateType.equals("修改") || rcUpdateType.equals("删除") || rcUpdateType.equals("")){

                        //已派工工序数量
                        int scgx = 0;
                        //停工数量
                        int ytg = 0;
                        //工号代用数量
                        int ghdy = 0;
                        //领料数量
                        int llsl = 0;

                        for(int i = 0;i <= manuOrderList.size()-1;i++ ){
                            //获取已派工数量
                            List<Object> scgxList = manuProcessService.listObjs(new QueryWrapper<ManuProcess>()
                                    .eq("ol_codice", manuOrderList.get(i).getOlCodice())
                                    .ge("la_status", 15));
                            scgx += scgxList.size();

                            //获取已停工数量
                            List<Object> ytgList = planOrderService.listObjs(new QueryWrapper<PlanOrder>()
                                    .eq("ID", manuOrderList.get(i).getRcId())
                                    .eq("TGFLAG",1));
                            ytg += ytgList.size();

                            //工号代用
                            List<Object> ghdyList = planOrderService.listObjs(new QueryWrapper<PlanOrder>()
                                    .eq("ID", manuOrderList.get(i).getRcId())
                                    .isNotNull("DYINFO"));
                            ghdy += ghdyList.size();
                        }
                        if(rcUpdateType.equals("修改")){
                            //若订单未派工、未停工、未代用
                            if(scgx + ytg + ghdy != 0 ){
                                prodFlag = "false";
                            }
                            //若订单数量发生变更，判断订单是否领料
                            oldQty = (int) planOrder.getQty();
                            newQty = Integer.valueOf(rcQta);

                        }else if(rcUpdateType.equals("删除")){
                            //订单删除，订单未派工、未领料
                            if(scgx != 0 || tecbomList.size()>0){
                                prodFlag = "false";
                            }
                        }
                    }
                    //分录信息  工序
                    Element itemList3 = element2.element("LAS");
                    Iterator item3 = itemList3.elementIterator("LA");

                    while (item3.hasNext()) {
                        //逐一解析
                        Element element3 = (Element) item3.next();
                        String laCodseq = element3.element("la_codseq").getTextTrim();// 工序号
                        String snodeid3 = element3.element("SNODEID").getTextTrim();// 工艺路线编码
                        String opCodice = element3.element("op_codice").getTextTrim();// 工序编码
                        String clCodice = element3.element("cl_codice").getTextTrim();// 工作中心编码
                        String cpIsKey = element3.element("cp_Is_key").getTextTrim();// 关键/非关键工序
                        String cpAttribute = element3.element("cp_attribute").getTextTrim();// 工艺属性  机加/装配/焊接
                        String cpRaTime = element3.element("cp_ra_time").getTextTrim();// 定额工时
                        String cpSynergic = element3.element("cp_synergic").getTextTrim();// 协作属性
                        String departmentno = element3.element("departmentNo").getTextTrim();// 主承制部门编码
                        String datanum = element3.element("dataNum").getTextTrim(); // 资料编号
                        String nc = element3.element("NC").getTextTrim();// 数控程序编号
                        String lasUpdateType = element3.element("LAS_Update_Type").getTextTrim();// 工艺修改类型

                        ManuProcess lasProcess = new ManuProcess();
                        lasProcess.setLaCodseq(laCodseq);// 工序号
                        lasProcess.setSnodeid(snodeid3);// 工艺路线编码
                        lasProcess.setOpCodice(opCodice);// 工序编码
                        lasProcess.setClCodice(clCodice);// 工作中心编码
                        if (cpIsKey.equals("TRUE") || cpIsKey.equals("True") || cpIsKey.equals("true")) {
                            cpIsKey = "1";
                        } else {
                            cpIsKey = "0";
                        }
                        lasProcess.setCpIsKey(cpIsKey);// 关键/非关键工序
                        lasProcess.setCpAttribute(cpAttribute);// 工艺属性  机加/装配/焊接
                        if(cpRaTime.length()>0){
                            lasProcess.setCpRaTime(Double.parseDouble(cpRaTime));// 定额工时
                        }
                        lasProcess.setCpSynergic(cpSynergic);// 协作属性
                        lasProcess.setDepartmentno(departmentno);// 主承制部门编码
                        lasProcess.setDatanum(datanum);// 资料编号
                        lasProcess.setNc(nc);// 数控程序编号
                        Map<String,Object> lasMapTemp = new HashMap<>();
                        lasMapTemp.put("lasProcess",lasProcess);
                        lasMapTemp.put("lasUpdateType",lasUpdateType);
                        lasList.add(lasMapTemp);
                        //遍历获取工序变更类型，判断工序是否满足变更条件
                        if (lasUpdateType.equals("新增")){
                            //获取当前变更工序号，判断当前及后续工序是否存在已派工数据
                            List<ManuProcess> laAddList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                    .in("OL_CODICE", olCodiceList)
                                    .ge("LA_CODSEQ", laCodseq)
                                    .ge("LA_STATUS", 15));
                            if(laAddList.size()>0){
                                lasFlag = "false";
                            }
                        }else if (lasUpdateType.equals("修改")){
                            //判断是否只有定额工时和工序属性字段发生变更
                            Boolean updateFlag = true;
                            //获取当前任务数据
                            List<ManuProcess> currentProcessList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                    .in("OL_CODICE", olCodiceList)
                                    .eq("LA_CODSEQ", laCodseq));
                            if(currentProcessList.size()>0){
                                if(snodeid3 != currentProcessList.get(0).getSnodeid() ||
                                    opCodice != currentProcessList.get(0).getOpCodice() ||
                                    clCodice != currentProcessList.get(0).getClCodice() ||
                                    cpIsKey != currentProcessList.get(0).getCpIsKey() ||
                                    cpSynergic != currentProcessList.get(0).getCpSynergic() ||
                                    departmentno != currentProcessList.get(0).getDepartmentno() ||
                                    datanum != currentProcessList.get(0).getDatanum() ||
                                        nc != currentProcessList.get(0).getNc()){
                                    updateFlag = false;
                                }
                                //若只有定额工时和工序属性字段发生变更，则只需要判断是否存在任务状态为提交专检之后的任务
                                if(updateFlag){
                                    List<ManuProcess> laUpdateList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                            .in("OL_CODICE", olCodiceList)
                                            .eq("LA_CODSEQ", laCodseq)
                                            .ge("LA_STATUS", 45));
                                    if(laUpdateList.size()>0){
                                        lasFlag = "false";
                                    }
                                }else{
                                    List<ManuProcess> laUpdateList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                            .in("OL_CODICE", olCodiceList)
                                            .eq("LA_CODSEQ", laCodseq)
                                            .ge("LA_STATUS", 25));
                                    if(laUpdateList.size()>0){
                                        lasFlag = "false";
                                    }
                                }
                            }else{
                                lasFlag = "false";
                            }
                        }else if (lasUpdateType.equals("删除")){
                            //判断是否存在已领工任务
                            List<ManuProcess> laUpdateList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                    .in("OL_CODICE", olCodiceList)
                                    .eq("LA_CODSEQ", laCodseq)
                                    .ge("LA_STATUS", 20));
                            if(laUpdateList.size()>0){
                                lasFlag = "false";
                            }
                        }
                    }

                    //分录信息  BOM
                    Element itemList4 = element2.element("BOMS");
                    Iterator item4 = itemList4.elementIterator("BOM");

                    while (item4.hasNext()) {
                        //逐一解析
                        Element element4 = (Element) item4.next();

                        String bomCode = element4.element("Bom_code").getTextTrim();// BOM编码
                        String laCodseq4 = element4.element("la_codseq").getTextTrim();// 工序号
                        String arUdm = element4.element("ar_udm2").getTextTrim();// 物料编码
                        String arFiglio = element4.element("ar_figlio").getTextTrim();// 图号
                        String arDesart4 = element4.element("ar_desart").getTextTrim();// 物料名称
                        String materialSpec = element4.element("Material_Spec").getTextTrim();// 规格序号
                        String jldw = element4.element("ar_udm").getTextTrim();// 计量单位
                        String dbQtanec = element4.element("db_qtanec").getTextTrim();// 数量
                        String erpWar = element4.element("Erp_War").getTextTrim();// 领料仓库
                        String isVirtual = element4.element("Is_virtual").getTextTrim();// 是否虚拟库物料
                        if(arUdm.equals("0301-2400722")){
                            System.out.println(isVirtual);
                        }

                        //是否虚拟库物料
                        if (isVirtual.equals("FALSE") || isVirtual.equals("False") || isVirtual.equals("false")) {
                            isVirtual = "0";
                        } else if (isVirtual.equals("TRUE") || isVirtual.equals("True") || isVirtual.equals("true")) {
                            isVirtual = "1";
                        }
                        String clph = element4.element("CLPH").getTextTrim();// 材料牌号
                        String isGeneral = element4.element("IS_GENERAL").getTextTrim();// 通用/非通用 0 非通用件 1 通用件
                        String materialSize = element4.element("Material_size").getTextTrim();// 下料尺寸
                        String materialQty = element4.element("Material_qty").getTextTrim();// 下料件数
                        String entryBeizhu = element4.element("ENTRY_BEIZHU").getTextTrim();// 备注
                        String isWbj = element4.element("IS_WBJ").getTextTrim();// 是否外包件  0否1是
                        String isKgj = element4.element("IS_KGJ").getTextTrim();// 是否客供件  0否1是
                        String bomxh = element4.element("BOMXH").getTextTrim();// BOM序号
                        String isSwitch = element4.element("IS_SWITCH").getTextTrim();// 是否转用 0否1是
                        String applyDeptment = element4.element("apply_deptment").getTextTrim();// 领料部门编码
                        String ischeck = element4.element("ischeck").getTextTrim();// 是否检验
                        String bomsUpdateType = element4.element("BOMS_Update_type").getTextTrim();// 备料修改类型

                        BOM bomTemp = new BOM();
                        bomTemp.setBomcode(bomCode);// BOM编码
                        bomTemp.setArudm(arUdm);// 物料编码
                        bomTemp.setArfiglio(arFiglio);// 图号
                        bomTemp.setArdesart(arDesart4);// 物料名称
                        bomTemp.setTecversionid(materialSpec);// 规格型号
                        bomTemp.setJldw(jldw);// 计量单位
                        if(dbQtanec.length()>0){
                            bomTemp.setDbqtanec(Double.parseDouble(dbQtanec));// 数量
                        }
                        bomTemp.setErpwar(erpWar);// 领料仓库
                        bomTemp.setIsvirtual(isVirtual);// 是否虚拟库物料
                        bomTemp.setClph(clph);// 材料牌号
                        bomTemp.setIsgeneral(isGeneral);// 通用/非通用 0 非通用件 1 通用件
                        bomTemp.setMaterialsize(materialSize);// 下料尺寸
                        bomTemp.setMaterialqty(materialQty);// 下料件数
                        bomTemp.setEntrynote(entryBeizhu);// 备注
                        bomTemp.setIswbj(isWbj);// 是否外包件  0否1是
                        bomTemp.setIskgj(isKgj);// 是否客供件  0否1是
                        bomTemp.setBomorder(bomxh);// BOM序号
                        bomTemp.setIsswitch(isSwitch);// 是否转用 0否1是
                        bomTemp.setApplydeptment(applyDeptment);// 领料部门编码
                        bomTemp.setIscheck(ischeck);// 是否检验
                        Map<String,Object> bomMapTemp = new HashMap<>();
                        bomMapTemp.put("bomTemp",bomTemp);
                        bomMapTemp.put("bomsUpdateType",bomsUpdateType);
                        bomList.add(bomMapTemp);

                        if (isGeneral == "" || isGeneral == "null") {
                            isGeneral = "0";
                        } else if (isGeneral != "0") {
                            isGeneral = "1";
                        }
                        if (ischeck == "" || ischeck == "null") {
                            ischeck = "0";
                        } else if (ischeck != "0") {
                            ischeck = "1";
                        }

                        BOM bom = bomService.getOne(new QueryWrapper<BOM>().eq("ARUDM", arUdm));
                        if (bom == null){
                            bom = new BOM();
                        }

                        if (bomsUpdateType.equals("新增")){
                            //新增备料暂不影响生产
                        }else if (bomsUpdateType.equals("修改")){
                            //获取已派工数量和领料数
                            List<ManuProcess> bomUpdateList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                    .in("OL_CODICE", olCodiceList)
                                    .ge("LA_STATUS", 25));
                            //获取备料已领料数量
                            List<BOM> bomTempList = tecBomService.list(new QueryWrapper<BOM>()
                                    .ne("PICKUPSTATUS", "1")
                                    .in("LAID", laidList)
                                    .eq("ARUDM",arUdm));
                            //获取订单备料数量
                            double blnum = 0;
                            for(int i = 0;i <= manuOrderList.size()-1;i++){
                                blnum += manuOrderList.get(i).getOlQta();
                            }
                            if((bomUpdateList.size() == 0 && bomTempList.size() == 0) || (bomUpdateList.size() == 0 && bomTempList.size()>0 && blnum < Double.parseDouble(dbQtanec))){

                            }else{
                                bomFlag = "false";
                            }
                        }else if (bomsUpdateType.equals("删除")){
                            //获取已派工数量和领料数
                            List<ManuProcess> bomUpdateList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                    .in("OL_CODICE", olCodiceList)
                                    .ge("LA_STATUS", 25));
                            //获取备料已领料数量
                            List<BOM> bomTempList = tecBomService.list(new QueryWrapper<BOM>()
                                    .ne("PICKUPSTATUS", "1")
                                    .in("LAID", laidList)
                                    .eq("ARUDM",arUdm));
                            if(bomUpdateList.size()>0 || bomTempList.size()>0){
                                bomFlag = "false";
                            }
                        }
                    }

                    //判断变更条件，若满足要求执行变更操作
                    if(prodFlag.equals("true") && lasFlag.equals("true") && bomFlag.equals("true")){
                        //变更订单数据
                        if(rcUpdateType.equals("修改")){
                            //若订单数量未发生变化，则直接更新订单表，批次表
                            if(oldQty == newQty){
                                //更新订单表
                                planOrderService.updateById(newplanOrder);
                                //更新批次表
                                manuOrderList.forEach(manuOrder ->{
                                    List<ManuOrder> manuOrders = manuOrderService.list(new QueryWrapper<ManuOrder>().eq("RC_ID", planOrder.getId()));
                                    manuOrders.forEach(val ->{
                                        ManuOrder manuOrderByid = manuOrderService.getById(val.getOlId());
                                        manuOrderByid.setArCodice(newplanOrder.getArcodice());
                                        manuOrderByid.setOlDtinprv(newplanOrder.getScdtinprv());
                                        manuOrderByid.setOlDtfiprv(newplanOrder.getScdtcons());
                                        manuOrderService.updateById(manuOrderByid);
                                    });
                                });
                            }else{
                                //订单数量变更
                                if(oldQty < newQty){
                                    //订单数量增加
                                    for(int i = 0;i <= (newQty-oldQty)-1;i++){
                                        //获取单件编号
                                        String  singleNo = iAceCode.getNextNum("znzz-szf-a", "singleInfos");
                                        BasSingleinfo  basSingleinfo = new BasSingleinfo();
                                        basSingleinfo.setOlCodice(rcCodice+"_01");
                                        basSingleinfo.setOrderno(oldQty+1+i);
                                        basSingleinfo.setIsVaild("1");
                                        basSingleinfo.setSingleNo("P"+singleNo);
                                        basSingleinfoService.save(basSingleinfo);

                                        //条码对照表
                                        MaterialQCode materialQCode = new MaterialQCode();
                                        materialQCode.setMNo(rcArcodice);
                                        materialQCode.setMNum(arUdm2);
                                        materialQCode.setMName(arDesart);
                                        materialQCode.setCoCodice(coCodice);
                                        materialQCode.setCoDescom(coDescom);
                                        materialQCode.setCreateDate(new Date());
                                        materialQCode.setErpCode("P"+singleNo);
                                        materialQCode.setArCodice(rcArcodice);
                                        materialQCode.setPartname(arDesart);
                                        materialQCode.setQty("1");
                                        materialQCode.setOlCodice(rcCodice+"_01");
                                        //变更未传递炉批号
//                                        materialQCode.setPici(batchno);
                                        materialQCode.setDept(deptName);
                                        materialQCode.setQrcontent("P"+singleNo);
                                        materialQCode.setQrtype("P");
                                        materialQCode.setQrtime(new Date());
                                        materialQCodeService.save(materialQCode);
                                    }

                                }else{
                                    //订单数量减少
                                    int decrease = oldQty - newQty;
                                    for(int i = 0;i <= manuOrderList.size()-1;i++){
                                        if((int)manuOrderList.get(i).getOlQta() > decrease){
                                            //获取当前批次下单件号,按照序号排序
                                            List<BasSingleinfo> listBasSingleinfoTemp = basSingleinfoService.list(new QueryWrapper<BasSingleinfo>().eq("OL_CODICE", manuOrderList.get(i).getOlCodice()).orderByDesc("ORDERNO"));
                                            if(listBasSingleinfoTemp.size()>0){
                                                for(int j = 0;j <= decrease-1;j++){
                                                    basSingleinfoService.removeById(listBasSingleinfoTemp.get(j).getId());
                                                }
                                            }
                                        }else{
                                            //删除批次号下所有单件
                                            List<BasSingleinfo> list = basSingleinfoService.list(new QueryWrapper<BasSingleinfo>().select("ID").eq("OL_CODICE", manuOrderList.get(i).getOlCodice()));
                                            List<String> listIds = new ArrayList<>();
                                            list.forEach(id ->{
                                                listIds.add(id.getId());
                                            });
                                            basSingleinfoService.removeByIds(listIds);
                                            decrease = decrease - (int)manuOrderList.get(i).getOlQta();
                                        }
                                    }
                                }
                            }

                        }else if(rcUpdateType.equals("删除")){

                            //删除工序检验表
                            QueryWrapper<WsProCheck> wrapperWsProCheck = new QueryWrapper<>();
                            wrapperWsProCheck.in("LA_ID", laidList);
                            wsProCheckService.remove(wrapperWsProCheck);
                            //删除工序工装表
                            QueryWrapper<LaFafm> wrapperLaFafm = new QueryWrapper<>();
                            wrapperLaFafm.in("LAID", laidList);
                            laFafmService.remove(wrapperLaFafm);
                            //删除备料表
                            QueryWrapper<BOM> wrapperBom = new QueryWrapper<>();
                            wrapperBom.in("LAID", laidList);
                            tecBomService.remove(wrapperBom);
                            //删除工序任务表
                            manuProcessService.removeByIds(laidList);
                            //删除批次表
                            QueryWrapper<ManuOrder> wrapperManuorder = new QueryWrapper<>();
                            wrapperManuorder.eq("RC_ID", planOrder.getId());
                            manuOrderService.remove(wrapperManuorder);
                            //删除订单表
                            planOrderService.removeById(planOrder.getId());
                        }
                        //变更任务数据
                        //获取变更任务数据中删除工序工序号集合
                        List<String> deleteGxh = new ArrayList<>();
                        lasList.forEach(val ->{
                            if(val.get("lasUpdateType").toString().equals("删除")){
                                ManuProcess deleteLaProcess = (ManuProcess)val.get("lasProcess");
                                deleteGxh.add(deleteLaProcess.getLaCodseq());
                            }
                        });
                        lasList.forEach(val ->{
                            String lasUpdateType = val.get("lasUpdateType").toString();
                            ManuProcess laProcess = (ManuProcess)val.get("lasProcess");
                            if(lasUpdateType.equals("新增")){
                                //遍历订单批次,新增任务信息
                                //根据变化后的批次进行任务新增
                                manuOrderList.forEach(manuOrder ->{
                                    laProcess.setOlCodice(manuOrder.getOlCodice());
                                    laProcess.setLaStatus("05");
                                    laProcess.setCpFlag("工序");
                                    laProcess.setLaQntprv(manuOrder.getOlQta());
                                    laProcess.setLaChangenote("BOM差异变更");
                                    manuProcessService.save(laProcess);
                                });
                            }else if(lasUpdateType.equals("修改")){
                                manuOrderList.forEach(manuOrder ->{
                                    //判断工作中心是否发生变更
                                    //获取订单对应任务信息
                                    List<ManuProcess> proceCurrent = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                            .eq("OL_CODICE", manuOrder.getOlCodice())
                                            .eq("LA_CODSEQ",laProcess.getLaCodseq()));
                                    if(proceCurrent.size()>0){
                                        if(!proceCurrent.get(0).getClCodice().equals(laProcess.getClCodice())){
                                            proceCurrent.get(0).setMaCodice("");
                                            proceCurrent.get(0).setLaStatus("05");
                                        }
                                        proceCurrent.get(0).setLaCodseq(laProcess.getLaCodseq());
                                        proceCurrent.get(0).setSnodeid(laProcess.getSnodeid());
                                        proceCurrent.get(0).setOpCodice(laProcess.getOpCodice());
                                        proceCurrent.get(0).setClCodice(laProcess.getClCodice());
                                        if(laProcess.getCpIsKey().equals("false")){
                                            proceCurrent.get(0).setCpIsKey("0");
                                        }else if(laProcess.getCpIsKey().equals("true")){
                                            proceCurrent.get(0).setCpIsKey("1");
                                        }
                                        proceCurrent.get(0).setCpAttribute(laProcess.getCpAttribute());
                                        if(String.valueOf(laProcess.getCpRaTime()).length()>0){
                                            proceCurrent.get(0).setCpRaTime(laProcess.getCpRaTime());
                                        }
                                        proceCurrent.get(0).setCpSynergic(laProcess.getCpSynergic());
                                        proceCurrent.get(0).setDepartmentno(laProcess.getDepartmentno());
                                        proceCurrent.get(0).setDatanum(laProcess.getDatanum());
                                        proceCurrent.get(0).setNc(laProcess.getNc());
                                        manuProcessService.updateById(proceCurrent.get(0));
                                    }
                                });
                            }else if(lasUpdateType.equals("删除")){
                                manuOrderList.forEach(manuOrder ->{
                                    //根据工序号、批次号获取当前任务
                                    List<ManuProcess> proceCurrent = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                            .eq("OL_CODICE", manuOrder.getOlCodice())
                                            .eq("LA_CODSEQ",laProcess.getLaCodseq()));
                                    if(proceCurrent.size()>0){
                                        //删除工序检验表
                                        QueryWrapper<WsProCheck> wrapperWsProCheck = new QueryWrapper<>();
                                        wrapperWsProCheck.in("LA_ID", laidList);
                                        wsProCheckService.remove(wrapperWsProCheck);
                                        //删除工序工装表
                                        QueryWrapper<LaFafm> wrapperLaFafm = new QueryWrapper<>();
                                        wrapperLaFafm.in("LAID", laidList);
                                        laFafmService.remove(wrapperLaFafm);
                                        //删除工序任务
                                        manuProcessService.removeById(proceCurrent.get(0).getLaId());
                                        //更新备料表,获取当前批次下最小工序号（去除变更删除工序）
                                        List<ManuProcess> currentLaList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                                .eq("OL_CODICE", manuOrder.getOlCodice())
                                                .notIn("LA_CODSEQ",deleteGxh)
                                                .orderByAsc("LA_CODSEQ"));
                                        if(currentLaList.size()>0){
                                            String laId = currentLaList.get(0).getLaId();
                                            List<BOM> bomlist = bomService.list(new QueryWrapper<BOM>().select("ID").in("LAID", laidList));
                                            bomlist.forEach(id ->{
                                                BOM bom = bomService.getById(id.getId());
                                                bom.setLaid(laId);
                                                bom.setParentid(laId);
                                                bomService.updateById(bom);
                                            });
                                        }
                                    }
                                });
                            }
                        });
                        //变更备料数据
                        bomList.forEach(val ->{
                            String bomsUpdateType = val.get("bomsUpdateType").toString();
                            BOM bom = (BOM)val.get("bomTemp");
                            if(bomsUpdateType.equals("新增")){
                                manuOrderList.forEach(manuOrder ->{
                                    //获取当前批次下最小工序号（去除变更删除工序）
                                    List<ManuProcess> currentLaList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                            .eq("OL_CODICE", manuOrder.getOlCodice())
                                            .notIn("LA_CODSEQ",deleteGxh)
                                            .orderByAsc("LA_CODSEQ"));
                                    if(currentLaList.size()>0){
                                        String laId = currentLaList.get(0).getLaId();
                                        bom.setLaid(laId);
                                        bom.setParentid(laId);
                                        if(bom.getArfiglio().length() == 0){
                                            bom.setArfiglio(bom.getArudm());
                                        }
                                        bom.setIsflag("0");
                                        bom.setCreatetime(new Date());
                                        if(bom.getDbqtanec() != null){
                                            if((int)manuOrder.getOlQta() == 0 ){
                                                bom.setDbjnum(bom.getDbqtanec());
                                            }else{
                                                bom.setDbjnum(bom.getDbqtanec()/manuOrder.getOlQta());
                                            }
                                        }
                                        bomService.save(bom);
                                    }
                                });

                            }else if(bomsUpdateType.equals("修改")){
                                //获取备料已领料数量
                                List<BOM> bomTempList = tecBomService.list(new QueryWrapper<BOM>()
                                        .ne("PICKUPSTATUS", "1")
                                        .in("LAID", laidList)
                                        .eq("ARUDM",bom.getArudm()));
                                //获取订单对应任务信息
                                List<ManuProcess> proTest = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                        .in("ol_codice", olCodiceList)
                                        .lt("LA_STATUS","25"));
                                //获取订单对应任务ID
                                List<String>  laidListTemp = new ArrayList<>();
                                proTest.forEach(valTemp ->{
                                    laidListTemp.add(valTemp.getLaId());
                                });
                                //若所有任务状态<“加工开始”，且该物料未生成领料单，直接更新备料表;若已生成领料单，备料数量增加，将新增部分产生新的备料行插入备料表
                                if(bomTempList.size()>0){
                                    //获取订单备料数量
                                    double blnum = 0;
                                    for(int i = 0;i <= manuOrderList.size()-1;i++){
                                        blnum += manuOrderList.get(i).getOlQta();
                                    }
                                    if(blnum < bom.getDbqtanec()){
                                        //获取备料基数
                                        Double jcNum = bom.getDbqtanec()/newplanOrder.getQty();
                                        manuOrderList.forEach(manuOrder ->{
                                            //获取当前批次下最小工序号（去除变更删除工序）
                                            List<ManuProcess> currentLaList = manuProcessService.list(new QueryWrapper<ManuProcess>()
                                                    .eq("OL_CODICE", manuOrder.getOlCodice())
                                                    .notIn("LA_CODSEQ",deleteGxh)
                                                    .orderByAsc("LA_CODSEQ"));
                                            if(currentLaList.size()>0){
                                                String laId = currentLaList.get(0).getLaId();
                                                bom.setLaid(laId);
                                                bom.setParentid(laId);
                                                if(bom.getArfiglio().length() == 0){
                                                    bom.setArfiglio(bom.getArudm());
                                                }
                                                bom.setIsflag("0");
                                                bom.setCreatetime(new Date());
                                                //根据基础数量拆分订单数量
                                                bom.setDbqtanec(jcNum*manuOrder.getOlQta());
                                                bom.setDbjnum(jcNum);
                                                bomService.save(bom);
                                            }
                                        });
                                    }
                                }else{
                                    List<BOM> bomlist = bomService.list(new QueryWrapper<BOM>().select("ID").eq("ARUDM",bom.getArudm())
                                            .in("LAID", laidListTemp));
                                            bomlist.forEach(id ->{
                                                BOM bomUpdate = bomService.getById(id.getId());
                                                bomUpdate.setErpwar(bom.getErpwar());
                                                bomUpdate.setBomcode(bom.getBomcode());
                                                bomUpdate.setArfiglio(bom.getArfiglio());
                                                bomUpdate.setArdesart(bom.getArdesart());
                                                bomUpdate.setTecversionid(bom.getTecversionid());
                                                bomUpdate.setJldw(bom.getJldw());
                                                bomUpdate.setIsvirtual(bom.getIsvirtual());
                                                bomUpdate.setMaterialqty(bom.getMaterialqty());
                                                bomUpdate.setMaterialsize(bom.getMaterialsize());
                                                bomUpdate.setApplydeptment(bom.getApplydeptment());
                                                bomUpdate.setClph(bom.getClph());
                                                bomUpdate.setDbqtanec(bom.getDbqtanec());
                                                bomUpdate.setIsgeneral(bom.getIsgeneral());
                                                bomUpdate.setEntrynote(bom.getEntrynote());
                                                bomUpdate.setIswbj(bom.getIswbj());
                                                bomUpdate.setIskgj(bom.getIskgj());
                                                bomUpdate.setBomorder(bom.getBomorder());
                                                bomUpdate.setIsswitch(bom.getIsswitch());
                                                bomUpdate.setIscheck(bom.getIscheck());
                                                bomUpdate.setArudm(bom.getArudm());
                                                bomService.updateById(bomUpdate);
                                            });
                                }

                            }else if(bomsUpdateType.equals("删除")){
                                //删除备料表
                                //获取订单对应任务信息
                                List<ManuProcess> proTest = manuProcessService.list(new QueryWrapper<ManuProcess>().in("ol_codice", olCodiceList));
                                //获取订单对应任务ID
                                List<String>  laidListTemp = new ArrayList<>();
                                proTest.forEach(valTemp ->{
                                    laidListTemp.add(valTemp.getLaId());
                                });
                                QueryWrapper<BOM> wrapperBom = new QueryWrapper<>();
                                wrapperBom.in("LAID", laidListTemp).eq("ARUDM",bom.getArudm());
                                bomService.remove(wrapperBom);
                            }
                        });

                    }else{
                        //变更失败信息插入变更失败表中
                        //获取变更失败xml
                        String xmlString = element2.asXML();
                        xmlString = "<ROOT>" + xmlString + "</ROOT>";
                        HisOrderChange hisOrderChange = new HisOrderChange();
                        hisOrderChange.setProjectno(coCodice);
                        hisOrderChange.setProjectname(coDescom);
                        hisOrderChange.setScnum(planOrder.getScnum());
                        hisOrderChange.setErrorlevel("订单");
                        hisOrderChange.setXmlcontent(xmlString);
                        hisOrderChange.setErrstatus("0");
                        //新增失败原因
                        hisOrderChangeService.save(hisOrderChange);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 协作申请审批
    @Override
    public String SetXZSQBillAudit(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //协作单号
            String applyNo = rootElment.element("APPLY_NO").getTextTrim();
            //分录ID
            String applyentryId = rootElment.element("APPLYENTRY_ID").getTextTrim();
            //工号编码
            String rcCocodice = rootElment.element("RC_COCODICE").getTextTrim();
            //订单号
            String rcCodice = rootElment.element("RC_CODICE").getTextTrim();
            //零件编码
            String arUdm2 = rootElment.element("AR_UDM2").getTextTrim();
            //工序号
            String laCodseq = rootElment.element("LA_CODSEQ").getTextTrim();
            //审核数量
            String shQty = rootElment.element("SH_QTY").getTextTrim();

            ManuNX manuNX = manuNXsvr.getOne(new QueryWrapper<ManuNX>().eq("nxnum",applyNo));
            ManuNXinfos manuNXinfos = manuNXinfosvr.getOne(new QueryWrapper<ManuNXinfos>().eq("id", applyentryId).eq("nxnum",applyNo));
            if (manuNX==null){
                throw new Exception(applyNo + "协作单号在MES中不存在");
            }else if (manuNXinfos==null){
                throw new Exception(applyNo + "分录ID在MES中不存在");
            }else{
                //根据外协合并单单号更新单据的审批状态、审批人、时间等
                manuNX.setStatus("3");
                manuNX.setAuditdate(new Date());
                manuNXsvr.updateById(manuNX);
                //根据id跟新审批状态，审批数量
                manuNXinfos.setQty(Double.parseDouble(shQty));
                manuNXinfosvr.updateById(manuNXinfos);
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 外协出厂审批(外协出厂数量回传)
    @Override
    public String SetWXOutInfo(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            // 合并单号
            String applyNo = rootElment.element("APPLY_NO").getTextTrim();
            //分录ID
            String applyentryId = rootElment.element("APPLYENTRY_ID").getTextTrim();
            //工号编码
            String rcCocodice = rootElment.element("RC_COCODICE").getTextTrim();
            //订单号
            String rcCodice = rootElment.element("RC_CODICE").getTextTrim();
            //零件编码
            String arUdm2 = rootElment.element("AR_UDM2").getTextTrim();
            //工序号
            String laCodseq = rootElment.element("LA_CODSEQ").getTextTrim();
            // 出厂数量
            String outQty = rootElment.element("OUT_QTY").getTextTrim();
            // 协作厂家
            String outFactory = rootElment.element("OUT_FACTORY").getTextTrim();
            //工作中心
            String outClCodice = rootElment.element("OUT_CL_CODICE").getTextTrim();
            //出厂日期
            String outDate = rootElment.element("OUT_DATE").getTextTrim();
            // 批次号
            String lotno = rootElment.element("LOTNO").getTextTrim();

            ManuWX manuWX = manuWXsvr.getOne(new QueryWrapper<ManuWX>().eq("wxnum", applyNo));
            ManuWXInfos manuWXInfos = manuWXinfosvr.getOne(new QueryWrapper<ManuWXInfos>().eq("id", applyentryId).eq("wxnum",applyNo));
            if(manuWX==null){
                throw new Exception(applyNo + "外协单号在MES中不存在");
            }else if (manuWXInfos==null){
                throw new Exception(applyNo + "分录ID在MES中不存在");
            }else {
                //根据外协合并单单号更新单据的出厂状态、时间等
                manuWX.setStatus("3");
                manuWX.setAuditdate(new Date());
                manuWXsvr.updateById(manuWX);
                //根据id跟新出厂数量、协作厂家、出厂时间
                manuWXInfos.setOutqty(Double.parseDouble(outQty));
                manuWXInfos.setWxer(outFactory);
                manuWXInfos.setWxwc(outClCodice);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date outdate= sdf.parse(outDate);
                manuWXInfos.setOutdate(outdate);
                manuWXinfosvr.updateById(manuWXInfos);
            }

            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 外协回厂交接
    @Override
    public String SetWXInInfo(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //   协作单号
            String applyNo = rootElment.element("APPLY_NO").getTextTrim();
            //分录ID
            String applyentryId = rootElment.element("APPLYENTRY_ID").getTextTrim();
            //工号编码
            String rcCocodice = rootElment.element("RC_COCODICE").getTextTrim();
            //订单号
            String rcCodice = rootElment.element("RC_CODICE").getTextTrim();
            //零件编码
            String arUdm2 = rootElment.element("AR_UDM2").getTextTrim();
            //工序号
            String laCodseq = rootElment.element("LA_CODSEQ").getTextTrim();
            // 回厂数量
            String inQty = rootElment.element("IN_QTY").getTextTrim();
            //回厂时间
            String inDate = rootElment.element("IN_DATE").getTextTrim();
            // 制单人
            String makeMan = rootElment.element("MAKE_MAN").getTextTrim();

            ManuWX manuWX = manuWXsvr.getOne(new QueryWrapper<ManuWX>().eq("wxnum", applyNo));
            ManuWXInfos manuWXInfos = manuWXinfosvr.getOne(new QueryWrapper<ManuWXInfos>().eq("id", applyentryId).eq("wxnum",applyNo));
            if(manuWX==null){
                throw new Exception(applyNo + "外协单号在MES中不存在");
            }else if (manuWXInfos==null){
                throw new Exception(applyNo + "分录ID在MES中不存在");
            }else{
                //根据外协合并单单号更新单据的回厂状态、时间等
                manuWX.setStatus("3");
                manuWX.setAuditdate(new Date());
                manuWXsvr.updateById(manuWX);
                //根据id跟新回厂数量、回厂时间
                manuWXInfos.setInqty(Double.parseDouble(inQty));
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date indate= sdf.parse(inDate);
                manuWXInfos.setIndate(indate);
                manuWXinfosvr.updateById(manuWXInfos);
            }

            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 领料删除
    @Override
    public String UpdatePickingListBack(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //领料单号
            String pickingNo = rootElment.element("picking_No").getTextTrim();

            Iterator item = rootElment.elementIterator("items");
            while (item.hasNext()) {
                Element itelem = (Element) item.next();
                //分录ID
                String plId = itelem.element("pl_id").getTextTrim();
                List<pickingList> pickingList= erpPickingService.list(new QueryWrapper<pickingList>().eq("picking_no", pickingNo).eq("pl_id", plId));
                erpPickingService.remove(new QueryWrapper<pickingList>().eq("picking_no", pickingNo).eq("pl_id", plId));
                erpPickingService.upllscBOM(pickingNo);
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 同步检验组
    @Override
    public String MESERPCheckGroupUpdate(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            Iterator item = rootElment.elementIterator("Check_group");
            while (item.hasNext()) {
                Element itelem = (Element) item.next();

                BasTestgrouper basTestgrouper = new BasTestgrouper();
                //检验组人员编号
                String checkManId = itelem.element("Check_man_ID").getTextTrim();
                basTestgrouper.setUsernum(checkManId);
                //检验组编码
                String checkGroupId = itelem.element("Check_group_ID").getTextTrim();
                BasTestgroup basTestgroup = basTestgroupService.getOne(new QueryWrapper<BasTestgroup>().eq("testgroupno", checkGroupId));
                if (basTestgroup==null){
                    throw new Exception("检验组编码不存在");
                }
                basTestgrouper.setTgid(basTestgroup.getId());
                //检验组名称
                String checkGroupName = itelem.element("Check_group_name").getTextTrim();
//                basTestgroup.setTestgroupname(checkGroupName);
                //变化状态（I:新增，D:删除）
                String checkType = itelem.element("Check_type").getTextTrim();

                if (checkType.equals("I")){
                    List<Object> Testgrouper = basTestgrouperService.listObjs(new QueryWrapper<BasTestgrouper>().eq("tgid", basTestgrouper.getTgid()).eq("usernum",checkManId));
                    if (Testgrouper.size() > 0) {
                        String logs = "检验组:" + basTestgrouper.getTgid() + ",人员:"+checkManId+"  已存在,不可重复添加";
                        log.info(logs);
                    } else {
                        //添加检验组人员信息
                        basTestgrouperService.save(basTestgrouper);
                    }
                }else if (checkType.equals("D")){
                    //删除检验组人员信息
                    basTestgrouperService.remove(new QueryWrapper<BasTestgrouper>().eq("tgid", basTestgrouper.getTgid()).eq("usernum",checkManId));
                }
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 工号暂停、复工
    @Override
    public String UpdateCommesseStatus(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            Iterator item = rootElment.elementIterator("COMMESSE");
            while (item.hasNext()) {
                Element itelem = (Element) item.next();

                //工号编码
                String rcCocodice = itelem.element("RC_COCODICE").getTextTrim();
                //工号状态 0：停工    1：复工
                String rcStatus = itelem.element("RC_STATUS").getTextTrim();


                //基础数据-项目信息
                BasProject basProject = basProjectService.getOne(new QueryWrapper<BasProject>().eq("project_no", rcCocodice));
                if (basProject==null){
                    throw new Exception(rcCocodice + "工号在MES中不存在");
                }
                //生产管理-计划订单信息
                PlanOrder planOrder = planOrderService.getOne(new QueryWrapper<PlanOrder>().eq("projectno", rcCocodice));
                if (planOrder==null){
                    throw new Exception(rcCocodice + "工号在计划订单中不存在");
                }
                //批次
                ManuOrder manuOrder = manuOrderService.getOne(new QueryWrapper<ManuOrder>().eq("rc_id", rcCocodice));
                if (manuOrder==null){
                    throw new Exception(rcCocodice + "工号在批次中不存在");
                }
                //生产管理-生产工序信息
                ManuProcess manuProcess = manuProcessService.getOne(new QueryWrapper<ManuProcess>().eq("ol_codice", rcCocodice));
                if (manuProcess==null){
                    throw new Exception(rcCocodice + "工号在生产工序中不存在");
                }

                if (rcStatus.equals("0")){
//                    basProject.setDatastatus(1);
                    basProject.setDatastatus(0);
                    planOrder.setTgflag("1");
                    manuOrder.setLockoutFlag(1);
                    manuProcess.setLockoutFlag(1);
                }else if (rcStatus.equals("1")){
//                    basProject.setDatastatus(0);
                    basProject.setDatastatus(1);
                    planOrder.setTgflag("0");
                    manuOrder.setLockoutFlag(0);
                    manuProcess.setLockoutFlag(0);
                }else {
                    throw new Exception(rcStatus + "工号状态错误");
                }
            }
            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 工时例外调整  --不需要
    @Override
    public String ExTimeUpdate(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("0", "传输成功");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //变更单号
            String changeNo = rootElment.element("CHANGE_NO").getTextTrim();
            //单据编号(ERP)
            String erpId = rootElment.element("ERP_ID").getTextTrim();
            //ERP回传工时调整结果  1：通过   0：不通过
            String bStatus = rootElment.element("E_STATUS").getTextTrim();

            //工时例外表(根据changeNo获取定额单件工时和工序id，同步erpId，修改时间，申请状态 = 5)

            //生产管理-生产工序信息
            ManuProcess manuProcess = manuProcessService.getOne(new QueryWrapper<ManuProcess>().eq("ol_codice", changeNo));
            if (manuProcess==null){
                manuProcess=new ManuProcess();
            }
//            manuProcess.setDesinglehour(rcStatus);

//            if (bStatus == "1")
//            {
//                //如果是装配工序的则要将同意结果传输到智能装配
//                String xml = returnExTimeXml(changeNo);
//                if (xml != "")
//                {
//                    MES_ZP_Webservice.DataSwap ss = new MES_ZP_Webservice.DataSwap();
//                    String returnStr = ss.UpdateQuotoTIME(xml);
//
//                    log.info("智能装配_工时例外调整", xml, returnStr); //DEVICEINFO
//                    XmlDataDocument docZP = new XmlDataDocument();
//                    docZP.LoadXml(returnStr);
//                    String errCode = null;
//                    if (docZP.GetElementsByTagName("ERRCODE")[0] != null)
//                    {
//                        errCode = docZP.GetElementsByTagName("ERRCODE")[0].InnerText.Trim();
//                    }
//                    String errText = null;
//                    if (docZP.GetElementsByTagName("ERRTEXT")[0] != null)
//                    {
//                        errText = docZP.GetElementsByTagName("ERRTEXT")[0].InnerText.Trim();
//                    }
//
//                    if (errCode == "0")
//                    {
//                    }
//                    else if (errText != "")
//                    {
//                        log.info("智能装配_工时例外调整", xml, errText);
//                    }
//                }
//                //如果是焊接工序的则要将同意结果传输到焊接系统
//                String xml2 = returnHJExTimeXml(Change_no);
//                if (xml2 != "")
//                {
//                    MES_HJ_Webservice.DataSwap ss2 = new MES_HJ_Webservice.DataSwap();
//                    string returnStr2 = ss2.UpdateQuotoTIME(xml2);
//
//                    Log("焊接系统_工时例外调整", xml2, returnStr2); //DEVICEINFO
//                    XmlDataDocument docHJ = new XmlDataDocument();
//                    docHJ.LoadXml(returnStr2);
//                    string errCode = string.Empty;
//                    if (docHJ.GetElementsByTagName("ERRCODE")[0] != null)
//                    {
//                        errCode = docHJ.GetElementsByTagName("ERRCODE")[0].InnerText.Trim();
//                    }
//                    string errText = string.Empty;
//                    if (docHJ.GetElementsByTagName("ERRTEXT")[0] != null)
//                    {
//                        errText = docHJ.GetElementsByTagName("ERRTEXT")[0].InnerText.Trim();
//                    }
//
//                    if (errCode == "0")
//                    {
//                    }
//                    else if (errText != "")
//                    {
//                        Log("焊接系统_工时例外调整", xml, errText);
//                    }
//                }
//
//            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 同步采购检验信息  --不需要
    @Override
    public String SetCheckList(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("0", "传输成功");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //
            String checkNo = rootElment.element("CHECK_NO").getTextTrim();
            //
            String createDate = rootElment.element("CREATE_DATE").getTextTrim();
            //
            String supplyname = rootElment.element("SUPPLYNAME").getTextTrim();
            //
            String checkMan = rootElment.element("CHECK_MAN").getTextTrim();
            //
            String checkDate = rootElment.element("CHECK_DATE").getTextTrim();
            //
            String checkDept = rootElment.element("CHECK_DEPT").getTextTrim();
            //
            String rcCocodice = rootElment.element("RC_COCODICE").getTextTrim();
            //
            String arUdm2 = rootElment.element("AR_UDM2").getTextTrim();
            //
            String arDesart = rootElment.element("AR_DESART").getTextTrim();
            //
            String checktype = rootElment.element("CHECKTYPE").getTextTrim();
            //
            String batchno = rootElment.element("BATCHNO").getTextTrim();
            //
            String materialSpec = rootElment.element("MATERIAL_SPEC").getTextTrim();
            //
            String materialNum = rootElment.element("MATERIAL_NUM").getTextTrim();
            //
            String unit = rootElment.element("UNIT").getTextTrim();
            //
            String csGoodqty = rootElment.element("CS_GOODQTY").getTextTrim();
            //
            String csBadqty = rootElment.element("CS_BADQTY").getTextTrim();
            //
            String cGoodqty = rootElment.element("C_GOODQTY").getTextTrim();
            //
            String cBadqty = rootElment.element("C_BADQTY").getTextTrim();
            //
            String isagree = rootElment.element("ISAGREE").getTextTrim();
            //
            String deptName = rootElment.element("DEPT_NAME").getTextTrim();


        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP ERP获取MES生产订单进度信息
    @Override
    public String SelectProcess(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //工号编码
            String rcCocodice = rootElment.element("RC_COCODICE").getTextTrim();
            //BOM序号
            String bomOrder = rootElment.element("BOM_ORDER").getTextTrim();
            //零件编码
            String rcArcodice = rootElment.element("RC_ARCODICE").getTextTrim();
            //工序号
            String laCodseq = rootElment.element("LA_CODSEQ").getTextTrim();

            List<Object> getgh = planOrderService.listObjs(new QueryWrapper<PlanOrder>().eq("projectno", rcCocodice));
            List<Object> getth = planOrderService.listObjs(new QueryWrapper<PlanOrder>().eq("projectno", rcCocodice).eq("arcodice",rcArcodice));

            if (getgh.size()==0){
                throw new Exception(rcCocodice+"工号在MES中不存在");
            }else if (getth.size()==0){
                throw new Exception(rcCocodice + "工号对应的" + rcArcodice + "图号在MES中不存在");
            }

            //生产管理-生产工序信息
            List<ManuProcess> ps = manuProcessService.list(new QueryWrapper<ManuProcess>()
                    .eq("ol_codice", rcCocodice)
                    .eq("la_codseq", laCodseq)
            );

            rus = "<ROOT><ERRCODE>0</ERRCODE><ERRTEXT>传输成功</ERRTEXT>";
            rus=rus+"<WORKORDERS>";
            if (ps.size()>0){
                for (int i=0;i<ps.size();i++){
                    //汇报工时
                    String fbTime = String.valueOf(ps.get(i).getCpRaTime());
                    //订单数量
                    String planqty = String.valueOf(ps.get(i).getLaQntprv());

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    //计划开工日期
                    String olDtinprv = sdf.format(ps.get(i).getLaDtinprv());
                    //计划完工日期
                    String olDtfiprv = sdf.format(ps.get(i).getLaDtfiprv());
                    //实际开工日期
                    String factStart = sdf.format(ps.get(i).getFactStart());
                    //实际完工日期
                    String factEnd = sdf.format(ps.get(i).getFactEnd());
                    rus=rus+"<WORKORDER><FB_TIME>"+fbTime+"</FB_TIME><PLANQTY>"+planqty+"</PLANQTY><OL_DTINPRV>"+olDtinprv+"</OL_DTINPRV><OL_DTFIPRV>"+olDtfiprv+"</OL_DTFIPRV><FACT_START>"+factStart+"</FACT_START><FACT_END>"+factEnd+"</FACT_END></WORKORDER>";
                }

            }else {
                throw new Exception("未查询到相应数据");
            }
            rus=rus+"</WORKORDERS></ROOT>";

        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //获取ERP 外协删除
    @Override
    public String UpdateWxListBack(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = errorXML("1", "未解析");
        try {
//            vals = head.concat(vals);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(vals);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();

            //合并单号
            String number = rootElment.element("NUMBER").getTextTrim();

            ManuWXInfos manuWXInfos = manuWXinfosvr.getOne(new QueryWrapper<ManuWXInfos>().eq("wxnum", number));
            if (manuWXInfos==null){
                throw new Exception(number + "外协单号在MES中不存在");
            }else {
                manuWXsvr.remove(new QueryWrapper<ManuWX>().eq("wxnum", number));
                manuWXinfosvr.remove(new QueryWrapper<ManuWXInfos>().eq("wxnum", number));
            }

            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    //管理参数 ERRCODE以数字为准，0--代表成功；1--代表失败；
    public String errorXML(String ERRCODE, String ERRTEXT) {
        return "<LIST><ERRCODE>" + ERRCODE + "</ERRCODE><ERRTEXT>" + ERRTEXT + "</ERRTEXT></LIST>";
    }

}
