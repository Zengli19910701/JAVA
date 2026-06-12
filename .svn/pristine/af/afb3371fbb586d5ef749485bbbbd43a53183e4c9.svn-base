package com.example.demo.workflow.Listener;

import com.csicit.ace.bpm.BpmAdapter;
import com.csicit.ace.bpm.delegate.args.FlowEndEventArgs;
import com.csicit.ace.bpm.delegate.args.TaskCompletedEventArgs;
import com.csicit.ace.common.config.SpringContextUtils;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import org.dom4j.DocumentException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class DonelJobsListener  implements com.csicit.ace.bpm.delegate.FlowEndedListener{
    @Override
    public void notify(FlowEndEventArgs flowEndEventArgs) {
        String[] ids = new String[3];
        ids[0]=flowEndEventArgs.getFlowInstanceId();//待办唯一ID
        getiInterface(ids);
    }

    //拼接字符串
    public String getStr(String[] ids) {
        String returnValue = "";
        //完成待办信息
        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<TASKS>";
//        for (String info: ids) {
            xmlstr += "<TASK>";
            Object apptaskid = ids[0];//待办唯一ID
            Object appid = "MOM";//系统标识
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String now = sdf.format(new Date());
            Object handletime = now;//待办处理时间
            xmlstr += "<APPTASKID>" + apptaskid + "</APPTASKID>";
            xmlstr += "<APPID>" + appid + "</APPID>";
            xmlstr += "<HANDLETIME>" + handletime + "</HANDLETIME>";
            xmlstr += "</TASK>";
//        }
        xmlstr += "</TASKS>";
        returnValue = xmlstr;
        return returnValue;
    }

    //调用门户接口
    public void getiInterface(String[] ids) {
        getInterfaceService getInterfaceService = SpringContextUtils.getBean(getInterfaceService.class);

        String str = getStr(ids);
        String xml = WSSoapClient.SoapClientParam("http://192.168.7.19:8084/UnionTask/services/TaskMgrControl",
                "completeTaskNew",
                "http://com/meritit/portal/uniontask/webservice",
                "xml",
                str);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("完成待办信息接口调用", str, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("完成待办信息接口调用", str, "失败");
            } else {
                getInterfaceService.insMesLogs("完成待办信息接口调用", "调用门户接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }
}
