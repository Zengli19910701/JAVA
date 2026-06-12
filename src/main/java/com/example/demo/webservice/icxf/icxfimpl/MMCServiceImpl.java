package com.example.demo.webservice.icxf.icxfimpl;

import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.station.service.IOperatorProblemService;
import com.example.demo.technology.service.ProcessService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.MMCService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@WebService
@Service
@AutoPublishWS(publishPath = "GetMMCInfos")
@Slf4j
public class MMCServiceImpl implements MMCService {


    @Autowired
    private com.example.demo.aiControl.service.getInterfaceService getInterfaceService;

    @Autowired
    IOperatorProblemService iOperatorProblemService;

    @Autowired
    ProcessService processService;

    String head = "<?xml version=\"1.0\" encoding=\"utf-8\"?> ";
    //获取MMC 设备日历
    @Override
    public String EquiCalendarView(@WebParam(name = "dept",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String val)
    {
        String rus = "0";

        return rus;

    }

    //工具方法
    private String getString(Map<String,Object> obj,String key){
        return obj.get(key) != null? obj.get(key).toString():"";
    }

    //发送异常停机/关闭信息接口
    public void sendEquiAbnorStop(String stopType, String id) {
        //设备任务状态信息
        List<Map<String, Object>> equiAbnorData = processService.getEquiAbnorData(id);
        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<LIST>";
        for (Map<String, Object> map : equiAbnorData) {

            xmlstr += "<EquiAbnorStop>";
            String maCodice = getString(map,"maCodice");
            String fname = getString(map,"fname");
            String aType = getString(map,"aType");
            String createTime = getString(map,"createTime");
            String closeTime = getString(map,"closeTime");
            String createUser = getString(map,"createUser");
            String aNote = getString(map,"aNote");
            Object checkBef_startDate = map.get("checkBef_startDate");
            xmlstr += "<Machine_ID>" + maCodice + "</Machine_ID>";
            xmlstr += "<Equi_Name>" + fname + "</Equi_Name>";
            xmlstr += "<Abnormal_Type>" + aType + "</Abnormal_Type>";
            xmlstr += "<stop_type>" + stopType + "</stop_type>";
            xmlstr += "<Create_time>" + createTime + "</Create_time>";
            xmlstr += "<Close_time>" + closeTime + "</Close_time>";
            xmlstr += "<Stop_Cause>" + " " + "</Stop_Cause>";
            xmlstr += "<Worker_Number>" + createUser + "</Worker_Number>";
            xmlstr += "<A_Note>" + aNote + "</A_Note>";
            xmlstr += "</EquiAbnorStop>";
        }
        xmlstr += "</LIST>";
        String xml = WSSoapClient.SoapClientParam("http://192.168.81.106:8080/mmc/soa/ws/EquiMissionService",
                "EquiAbnorStop",
                "http://127.0.0.1:8080/webapp",
                "xml",
                xmlstr);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("发送异常停机/关闭信息接口调用", xmlstr, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("发送异常停机/关闭信息接口调用", xmlstr, "失败");
            } else {
                getInterfaceService.insMesLogs("发送异常停机/关闭信息接口调用", "调用MMC接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }

    //调用-设备任务状态信息
    public void sendEquiMission(String laStatus, String laId) {
        //设备任务状态信息
        List<Map<String, Object>> equiMissionData = processService.getEquiMissionData(laId);
        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<LIST>";
        for (Map<String, Object> map : equiMissionData) {
            xmlstr += "<EquiMission>";
            String scnum = getString(map,"scnum");
            String laCodseq = getString(map,"laCodseq");
            String stateTime = getString(map,"stateTime");
            String receiveMan = getString(map,"receiveMan");
            String olCodice = getString(map,"olCodice");
            String maCodice = getString(map,"maCodice");
            String checkbefStartdate = getString(map,"checkbefStartdate");
            String checkzjJyyStartdate = getString(map,"checkzjJyyStartdate");
            String goodQty = getString(map,"goodQty");
            String checkMan = getString(map,"checkMan");
            xmlstr += "<Rc_Codice>" + scnum + "</Rc_Codice>";
            xmlstr += "<La_Codseq>" + laCodseq + "</La_Codseq>";
            xmlstr += "<Mission_State>" + laStatus + "</Mission_State>";
            xmlstr += "<State_Time>" + stateTime + "</State_Time>";
            xmlstr += "<Get_Number>" + receiveMan + "</Get_Number>";
            xmlstr += "<La_id>" + laId + "</La_id>";
            xmlstr += "<Ol_codice>" + olCodice + "</Ol_codice>";
            xmlstr += "<Ma_codice>" + maCodice + "</Ma_codice>";
            xmlstr += "<CHECKBEF_STARTDATE>" + checkbefStartdate + "</CHECKBEF_STARTDATE>";
            xmlstr += "<CHECKZJ_JYY_STARTDATE>" + checkzjJyyStartdate + "</CHECKZJ_JYY_STARTDATE>";
            xmlstr += "<GOOD_QTY>" + goodQty + "</GOOD_QTY>";
            xmlstr += "<CHECK_MAN>" + checkMan + "</CHECK_MAN>";
            xmlstr += "</EquiMission>";
        }
        xmlstr += "</LIST>";
        String xml = WSSoapClient.SoapClientParam("http://192.168.81.106:8080/mmc/soa/ws/EquiMissionService",
                "EquiMission",
                "http://127.0.0.1:8080/webapp",
                "xml",
                xmlstr);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("发送设备任务领取状态信息接口调用", xmlstr, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("发送设备任务领取状态信息接口调用", xmlstr, "失败");
            } else {
                getInterfaceService.insMesLogs("发送设备任务领取状态信息接口调用", "调用MMC接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }

}
