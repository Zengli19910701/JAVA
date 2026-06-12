package com.example.demo.webservice.icxf.icxfimpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.demo.basic.entity.BasProcess;
import com.example.demo.basic.service.BasProcessService;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.entity.ProcessTools;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.production.service.ProcessToolsService;
import com.example.demo.station.entity.WsProCheck;
import com.example.demo.station.service.WsProCheckService;
import com.example.demo.technology.entity.LaPartinfoImage;
import com.example.demo.technology.service.LaPartinfoImageService;
import com.example.demo.technology.service.ProcessService;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.PDMService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.*;

@WebService
@Service
@AutoPublishWS(publishPath = "GetPDMInfos")
@Slf4j
public class PDMServiceImpl implements PDMService {
    String head = "<?xml version=\"1.0\" encoding=\"utf-8\"?> ";

    @Autowired
    ProcessService processService;

    @Autowired
    BasProcessService basProcessService;

    @Autowired
    WsProCheckService wsProCheckService;

    @Autowired
    LaPartinfoImageService laPartinfoImageService;

    @Autowired
    ManuProcessService manuProcessService;

    @Autowired
    ProcessToolsService processToolsService;

    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;

    //获取PDM 在制品信息
    @Override
    public String SelectProcess(String rcCocodice,String rcArcodice) {

        String message = "";
        String xml = "";
        if(rcCocodice.length() >0 && rcArcodice.length() >0){
            xml = returnPDMTaskXml(rcCocodice, rcArcodice);
        }else{
            if(rcCocodice.length() == 0){
                message = "工号不能为空!";
            }
            if(rcArcodice.length() == 0){
                message = "图号不能为空!";
            }
            xml = "<errCode>1</errCode><errText>" + message + "</errText>";
        }
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?><LIST>" + xml + "</LIST>";
    }

    private String returnPDMTaskXml(String rcCocodice, String rcArcodice){

        String str = "";
        Map<String,String> param = new HashMap<>();
        param.put("rcCocodice",rcCocodice);
        List<Map<String, String>> ghNum = processService.getManuOrderNum(param);
        if(ghNum.size() == 0){
            return str = "<errCode>1</errCode><errText>" + rcCocodice + "工号在MES中不存在</errText>";
        }
        param.put("rcArcodice",rcArcodice);
        List<Map<String, String>> ghthNum = processService.getManuOrderNum(param);
        if(ghthNum.size() == 0){
            return str = "<errCode>1</errCode><errText>" + rcCocodice +"工号对应的" + rcArcodice + "图号在MES中不存在" + "</errText>";
        }
        //获取检验数据,拼接xml
        List<Map<String, String>> manuOrderData = processService.getManuOrderData(param);
        str = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        str += "<LIST>";
        str += "<errCode>0</errCode>";
        str += "<errText>传输成功</errText>";
        str += "<WORKORDERS>";
        for(int i = 0;i <= manuOrderData.size()-1;i++){
            str += "<WORKORDER>";
            str += "<RC_COCODICE>" + manuOrderData.get(0).get("projectno") + "</RC_COCODICE>";//工号编码
            str += "<AR_CODICE>" + manuOrderData.get(0).get("arCodice") + "</AR_CODICE>";//图号
            str += "<DEPT_NAME>" + manuOrderData.get(0).get("DeptName") + "</DEPT_NAME>";//零件主制部门
            str += "<DISTAPCHER>" + manuOrderData.get(0).get("paigongren") + "</DISTAPCHER>";//计调员
            str += "<RC_CODICE>" + manuOrderData.get(0).get("scnum") + "</RC_CODICE>";//订单号
            str += "<OL_CODICE>" + manuOrderData.get(0).get("olCodice") + "</OL_CODICE>";//批次号
            str += "<OL_DTINPRV>" + manuOrderData.get(0).get("olDtinprv") + "</OL_DTINPRV>";//批次计划开始
            str += "<OL_DTFIPRV>" + manuOrderData.get(0).get("olDtfiprv") + "</OL_DTFIPRV>";//批次计划开始
            str += "<FACT_START>" + manuOrderData.get(0).get("factStart") + "</FACT_START>";//实际开始时间
            str += "<CURRENT_OP>" + manuOrderData.get(0).get("currentOp") + "</CURRENT_OP>";//当前工序
            str += "<LA_CODSEQ>" + manuOrderData.get(0).get("laCodseq") + "</LA_CODSEQ>";//工序号
            str += "<MACHINENAME>" + manuOrderData.get(0).get("fname") + "</MACHINENAME>";//设备
            str += "<PLANQTY>" + manuOrderData.get(0).get("planQty") + "</PLANQTY>";//数量
            str += "<OL_STATUS>" + manuOrderData.get(0).get("laStatus") + "</OL_STATUS>";//批次状态
            str += "</WORKORDER>";
        }
        str += "</WORKORDERS>";
        str += "</LIST>";
        return str;
    }



    //获取PDM 工艺变更（卡片、记录表）
    @Override
    public String SetRountUpdate(String val) {

        return null;

    }

    //获取PDM 工步检验工装信息确认
    @Override
    public String RemindMESJY(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String val) {

        String result = "";
        try {
            val = head.concat(val);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(val);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            String coCodice = rootElment.element("co_codice").getTextTrim();//工号编码
            String rcArcodice = rootElment.element("rc_arcodice").getTextTrim();//图号
            String snodeiDs = rootElment.element("SNODEIDs").getTextTrim();// 节点id
            String jyFlag = rootElment.element("JYFlag").getTextTrim();//0:普通工艺/1:检验工艺
            Iterator item = rootElment.elementIterator("la_codseqs");
            if(coCodice.length()>0 && rcArcodice.length()>0 && snodeiDs.length()>0){
                int count = 0;
                while (item.hasNext()) {
                    Element itelem = (Element) item.next();
                    String laCodseq = itelem.element("la_codseq").getTextTrim();//工序号
                    if(laCodseq.length()>0){
                        count ++;
                        //普通工艺
                        if (jyFlag.equals("0")){
                            //根据工序获取工步
                            getLacodseq(coCodice, rcArcodice, laCodseq, snodeiDs);
                            //根据工序获取工具
                            getProcessFrockData(coCodice, rcArcodice, laCodseq, snodeiDs);
                        }else if (jyFlag.equals("1")){
                            //根据工序获取检验
                            getCheckInfo(coCodice, rcArcodice, laCodseq, snodeiDs);
                        }
                    }
                }
                if(count > 0){
                    result = "<errCode>0</errCode><errText>解析成功</errText>";
                }else{
                    result = "<errCode>1</errCode><errText>" + "" + "</errText>";
                }
            }else{
                result = "<errCode>1</errCode><errText>" + "" + "</errText>";
            }
            return  result;

        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            result = "1";
        }
        return result;
    }

    //获取PDM工步数据
    public String getLacodseq(String rcCocodice, String arCodice, String laCodseq, String SNODEID) {

        String str = "";
        str = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        str += "<LIST>";
        str += "<INPUTPARAMS>";
        str += "<SYMBOLID>" + arCodice + "</SYMBOLID>";//图号
        str += "<SNODEID>" + SNODEID + "</SNODEID>";//节点ID
        str += "<SPROCESSID>" + laCodseq + "</SPROCESSID>";//工序号
        str += "<SJOBNUMBER>" + rcCocodice + "</SJOBNUMBER>";//工号编码
        str += "</INPUTPARAMS>";
        str += "</LIST>";
        String string_xml = WSSoapClient.SoapClientParam("http://192.168.7.15:7800/SLYWebService.asmx?wsdl",
                "GetProcessData",
                "http://www.kmsoft.com.cn/",
                "xml",
                str);
        if(string_xml != ""){
            try {
                //将给定的String文本解析为XML文档并返回新创建的document
                org.dom4j.Document document = DocumentHelper.parseText(string_xml);
                //获取根节点，即<ROOT></ROOT>间的值
                Element rootElment = document.getRootElement();
                Element itemList = rootElment.element("OUTPUTPARAMS");
                String errCode = rootElment.element("errCode").getTextTrim();
                String errText = rootElment.element("errText").getTextTrim();
                if ("0".equals(errCode)) {
                    //获取数据成功,解析工步数据，存档
                    Iterator item = itemList.elementIterator("SPROCESSDATA");
                    while (item.hasNext()) {
                        //逐一解析
                        Element element = (Element) item.next();
                        Element itemList1 = element.element("SSTEPDATAS");
                        Iterator item1 = itemList1.elementIterator("SSTEPDATA");
                        while (item1.hasNext()) {
                            Element element1 = (Element) item1.next();
                            String laSep = element1.element("CSTEPID").getTextTrim();//工步号
                            String opCodicex = element1.element("CSTEPNAME").getTextTrim();// 工步名称x
                            String cpAttribute = element1.element("FTYPE").getTextTrim();// 工序工步属性
                            String clCodice = element1.element("FGZZXBM").getTextTrim();// 工作中心编码
                            String cpIsKey = element1.element("CISKEYPROC").getTextTrim();// 关键/非关键
                            String opCodice = element1.element("CSTEPNAME").getTextTrim();// 工步名称
                            //根据工步名称判断工序表中是否存在数据
                            List<BasProcess> basProcessList = basProcessService.list(new QueryWrapper<BasProcess>().eq("fname", opCodice));
                            if(basProcessList.size()>0){
                                opCodicex = basProcessList.get(0).getFnumber();
                            }else{
                                //新增工序表记录
                                BasProcess basProcess = new BasProcess();
                                basProcess.setFname(opCodice);
                                basProcess.setFnumber(opCodice);
                                basProcessService.save(basProcess);
                            }
                            //新增任务表工步信息
                            Map<String,String> param = new HashMap<>();
                            param.put("rcCocodice",rcCocodice);//工号
                            param.put("arCodice",arCodice);//零件号
                            param.put("laCodseq",laCodseq);//工序号
                            param.put("SNODEID",SNODEID);//节点ID
                            param.put("laSep",laSep);//工步号
                            param.put("opCodicex",opCodicex);//工步名称x
                            param.put("cpAttribute",cpAttribute);//工序/工步属性
                            param.put("clCodice",clCodice);//工作中心编码
                            param.put("cpIsKey",cpIsKey);//关键/非关键
                            param.put("opCodice",opCodice);//工步名称
                            processService.insertLavori(param);
                        }

                    }
                } else if ("1".equals(errText)) {
                    //获取数据失败，失败信息存档
                    System.out.println("获取");
                } else {

                }
            } catch (DocumentException e) {
                e.printStackTrace();
            }
        }else{

        }
        return "<LIST><ERRCODE>" + 111 + "</ERRCODE><ERRTEXT>" + 111 + "</ERRTEXT></LIST>";
    }

    //获取检验数据
    public String getCheckInfo(String rcCocodice, String arCodice, String laCodseq, String SNODEID) {

        String str = "";
        str = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        str += "<LIST>";
        str += "<INPUTPARAMS>";
        str += "<SYMBOLID>" + arCodice + "</SYMBOLID>";//图号
        str += "<SNODEID>" + SNODEID + "</SNODEID>";//节点ID
        str += "<SPROCESSID>" + laCodseq + "</SPROCESSID>";//工序号
        str += "<SJOBNUMBER>" + rcCocodice + "</SJOBNUMBER>";//工号编码
        str += "</INPUTPARAMS>";
        str += "</LIST>";
        String string_xml = WSSoapClient.SoapClientParam("http://192.168.7.15:7800/SLYWebService.asmx?wsdl",
                "GetInspectionData",
                "http://www.kmsoft.com.cn/",
                "xml",
                str);
        if(string_xml != ""){
            try {
                //将给定的String文本解析为XML文档并返回新创建的document
                org.dom4j.Document document = DocumentHelper.parseText(string_xml);
                //获取根节点，即<ROOT></ROOT>间的值
                Element rootElment = document.getRootElement();
                Element outputparams = rootElment.element("OUTPUTPARAMS");
                String errCode = rootElment.element("errCode").getTextTrim();
                String errText = rootElment.element("errText").getTextTrim();
                if ("0".equals(errCode)) {
                    //获取数据成功,解析检验数据存档
                    Element itemList = outputparams.element("SINSPECTIONDATAS");
                    Element fzlbh = outputparams.element("FZLBH");
                    String FZLBH = fzlbh.getTextTrim();
                    Iterator item = itemList.elementIterator("SINSPECTIONDATA");
                    //获取检验信息
                    while (item.hasNext()) {
                        Element element = (Element) item.next();
                        String CSTEPID = element.element("CSTEPID").getTextTrim();//工步号
                        String CSTEPNAME = element.element("CSTEPNAME").getTextTrim();// 工步名称
                        String FINDEX = element.element("FINDEX").getTextTrim();//序号（工序级的检验排序）
                        String FJYYQ = element.element("FJYYQ").getTextTrim();//检验要求
                        String FZDZ = element.element("FZDZ").getTextTrim();//最大值
                        String FZXZ = element.element("FZXZ").getTextTrim();//最小值
                        String FJYLX = element.element("FJYLX").getTextTrim();//检验类型
                        String FFILES = element.element("FFILES").getTextTrim();//文件（图片）信息

                        //检验信息入库
                        Map<String,String> param = new HashMap<>();
                        param.put("rcCocodice",rcCocodice);//工号
                        param.put("arCodice",arCodice);//零件号
                        param.put("laCodseq",laCodseq);//工序号
                        param.put("SNODEID",SNODEID);//节点ID
                        if(CSTEPID.length()>0){
                            param.put("cpFlag","工步");//工序属性
                        }else{
                            param.put("cpFlag","工序");
                        }
                        List<Map<String, String>> laid = processService.getLaid(param);
                        String laId = "";
                        if(laid.size()>0){
                            laId = laid.get(0).get("laId");
                        }
                        WsProCheck wsProCheck = new WsProCheck();
                        wsProCheck.setLaId(laId);
                        wsProCheck.setTy(Integer.parseInt(FJYLX));//检验类型
                        wsProCheck.setSeq(Integer.parseInt(FINDEX));//检验顺序
                        wsProCheck.setRequires(FJYYQ);//检验要求
                        wsProCheck.setMaxval(Double.parseDouble(FZDZ));//最大值
                        wsProCheck.setMinval(Double.parseDouble(FZXZ));//最小值
                        wsProCheckService.save(wsProCheck);
                        //获取图片信息
                        Element element1 = element.element("FFILES");
                        Iterator ffile = element1.elementIterator("FFILE");
                        Map<String,String> paramImage = new HashMap<>();
                        paramImage.put("rcCocodice",rcCocodice);//工号
                        paramImage.put("arCodice",arCodice);//零件号
                        paramImage.put("laCodseq",laCodseq);//工序号
                        paramImage.put("SNODEID",SNODEID);//节点ID
                        paramImage.put("cpFlag","工序");
                        List<Map<String, String>> laidImage = processService.getLaid(paramImage);
                        while (ffile.hasNext()) {
                            Element element2 = (Element) ffile.next();
                            String FNAME = element2.element("FNAME").getTextTrim();//文件名
                            //Base64转String编码
                            String FBASE64CONTENT = element2.element("FBASE64CONTENT").getTextTrim();// 文件二进制编码
//                            BASE64Encoder encoder = new BASE64Encoder();
                            byte[] decode = Base64.getDecoder().decode(FBASE64CONTENT);
                            //检验图片信息入库
                            laidImage.forEach(val ->{
                                //根据任务ID和图片名称查询图片信息表中数量
                                //根据工步名称判断工序表中是否存在数据
                                List<LaPartinfoImage> imgsList = laPartinfoImageService.list(new QueryWrapper<LaPartinfoImage>()
                                        .eq("laid", val.get("laId"))
                                        .eq("imgname", FNAME));
                                if(imgsList.size()>0){
                                    //存在重名的图片进行覆盖
                                    UpdateWrapper<LaPartinfoImage> wrapper = new UpdateWrapper<>();
                                    LaPartinfoImage laPartinfoImage = new LaPartinfoImage();
                                    laPartinfoImage.setLaid(val.get("laId"));
                                    laPartinfoImage.setImgname(FNAME);
                                    laPartinfoImage.setImgcode(decode);
                                    wrapper.eq("laid",val.get("laId")).eq("imgname",FNAME);
                                    laPartinfoImageService.update(laPartinfoImage, wrapper);
                                }else {
                                    //新增图片信息
                                    LaPartinfoImage laPartinfoImage = new LaPartinfoImage();
                                    laPartinfoImage.setLaid(val.get("laId"));
                                    laPartinfoImage.setImgname(FNAME);
                                    laPartinfoImage.setImgcode(decode);
                                    laPartinfoImageService.save(laPartinfoImage);
                                }
                                //更新任务信息
                                ManuProcess manuProcess = manuProcessService.getById(val.get("laId"));
                                manuProcess.setDatanum(FZLBH);
                                manuProcessService.updateById(manuProcess);
                            });

                        }

                    }
                } else if ("1".equals(errText)) {
                    //获取数据失败，失败信息存档
                    getInterfaceService.insMesLogs("获取PDM检验数据失败", str, "失败");
                } else {

                }
            } catch (DocumentException e) {
                e.printStackTrace();
            }
        }else{

        }
        return "<LIST><ERRCODE>" + 111 + "</ERRCODE><ERRTEXT>" + 111 + "</ERRTEXT></LIST>";
    }

    //获取PDM工具工装信息
    public String getProcessFrockData(String rcCocodice, String arCodice, String laCodseq, String SNODEID) {

        String str = "";
        str = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        str += "<LIST>";
        str += "<INPUTPARAMS>";
        str += "<SYMBOLID>" + arCodice + "</SYMBOLID>";//图号
        str += "<SNODEID>" + SNODEID + "</SNODEID>";//节点ID
        str += "<SPROCESSID>" + laCodseq + "</SPROCESSID>";//工序号
        str += "<SJOBNUMBER>" + rcCocodice + "</SJOBNUMBER>";//工号编码
        str += "</INPUTPARAMS>";
        str += "</LIST>";
        String string_xml = WSSoapClient.SoapClientParam("http://192.168.7.15:7800/SLYWebService.asmx?wsdl",
                "GetProcessFrockData",
                "http://www.kmsoft.com.cn/",
                "xml",
                str);
        if(string_xml != ""){
            try {
                //将给定的String文本解析为XML文档并返回新创建的document
                org.dom4j.Document document = DocumentHelper.parseText(string_xml);
                //获取根节点，即<ROOT></ROOT>间的值
                Element rootElment = document.getRootElement();
                Element outputparams = rootElment.element("OUTPUTPARAMS");
                String errCode = rootElment.element("errCode").getTextTrim();
                String errText = rootElment.element("errText").getTextTrim();
                if ("0".equals(errCode)) {
                    //获取数据成功,解析工装数据存档
                    Element sprocfrockdatas = outputparams.element("SPROCFROCKDATAS");
                    Element sprocfrockdata = sprocfrockdatas.element("SPROCFROCKDATA");
                    Iterator item = sprocfrockdata.elementIterator("SFROCKDATA");
                    //获取工装信息
                    Map<String,String> param = new HashMap<>();
                    param.put("rcCocodice",rcCocodice);//工号
                    param.put("arCodice",arCodice);//零件号
                    param.put("laCodseq",laCodseq);//工序号
                    param.put("SNODEID",SNODEID);//节点ID
                    param.put("cpFlag","工序");
                    List<Map<String, String>> laidProcessTools = processService.getLaid(param);

                    while (item.hasNext()) {
                        Element element = (Element) item.next();
                        String CID = element.element("CID").getTextTrim();//ID
                        String FGZMC = element.element("FGZMC").getTextTrim();//工装名称
                        String FGZTH = element.element("FGZTH").getTextTrim();//工装图号
                        String FGZBM = element.element("FGZBM").getTextTrim();//工装编码
                        String FGZSL = element.element("FGZSL").getTextTrim();//数量
                        ProcessTools processTools = null;
                        for(int i = 0;i <= laidProcessTools.size()-1;i++){
                            processTools = new ProcessTools();
                            processTools.setQty(Integer.parseInt(FGZSL));//数量
                            processTools.setSmid(laidProcessTools.get(i).get("laId"));//工序ID
                            processTools.setToolid(FGZBM);//工具ID
                            processTools.setStatus("0");
                            processTools.setType("0");
                            processTools.setCreater("71191");
                            processTools.setCreatetime(new Date());
                            processToolsService.save(processTools);
                        }
                    }
                } else if ("1".equals(errText)) {
                    //获取数据失败，失败信息存档
                    getInterfaceService.insMesLogs("获取PDM工具工装信息", str, "失败");

                } else {

                }
            } catch (DocumentException e) {
                e.printStackTrace();
            }
        }else{

        }
        return "<LIST><ERRCODE>" + 111 + "</ERRCODE><ERRTEXT>" + 111 + "</ERRTEXT></LIST>";
    }

}
