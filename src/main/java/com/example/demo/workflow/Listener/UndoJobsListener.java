package com.example.demo.workflow.Listener;

import com.csicit.ace.bpm.delegate.args.FlowCreatedEventArgs;
import com.csicit.ace.bpm.pojo.domain.WfdVFlowDO;
import com.csicit.ace.common.config.SpringContextUtils;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import org.dom4j.DocumentException;

import java.text.SimpleDateFormat;
import java.util.*;

public class UndoJobsListener implements com.csicit.ace.bpm.delegate.FlowCreatedListener{
    @Override
    public void notify(FlowCreatedEventArgs flowCreatedEventArgs) {
        SysUserDO user = flowCreatedEventArgs.getStarter();//发起者信息
        WfdVFlowDO flow = flowCreatedEventArgs.getWfdVFlow();//流程信息

        getiInterface(user,flow);
    }

    //拼接字符串
    public String getStr(SysUserDO user,WfdVFlowDO flow) {
//        BpmAdapter bpmAdapter = SpringContextUtils.getBean(BpmAdapter.class);
//        NodeInfo node=bpmAdapter.getNodeInfo(flowCode,formId);

        String returnValue = "";
        //新增待办信息
        List<Map<String, Object>> info= new ArrayList<Map<String, Object>>();
        Map<String, Object> nodeMap = new HashMap<>();
        nodeMap.put("APPTASKID", flow.getId());//待办唯一ID
//        nodeMap.put("APPID", node.getWfiFlow().getAppId());//系统标识，如WMES
        nodeMap.put("APPID", "MOM");
        nodeMap.put("TASKNAME", flow.getName());//待办名称
        nodeMap.put("TASKTYPEID", flow.getCode());//待办类型
        nodeMap.put("APPSENDUID", user.getRealName());//发送者姓名
//        nodeMap.put("APPRECEIVEUID", node.getFlow().());//接收者工号
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String now = sdf1.format(new Date());
        nodeMap.put("SENDTIME", now);//发送时间，2022-10-17 17:13:40
        nodeMap.put("ENDTIME", "");
        nodeMap.put("URL", flow.getFormDataTable());//待办处理地址
        nodeMap.put("TASKDESC", flow.getName());//待办描述
        nodeMap.put("PRIORITYID", "2");//优先级
        info.add(nodeMap);

        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<TASKS>";
        for (Map<String, Object> map : info) {
            xmlstr += "<TASK>";
            Object apptaskid = map.get("APPTASKID");
            Object appid = map.get("APPID");
            Object taskname = map.get("TASKNAME");
            Object tasktypeid = map.get("TASKTYPEID");
            Object appsenduid = map.get("APPSENDUID");
            Object appreceiveuid = map.get("APPRECEIVEUID");
            Object sendtime = map.get("SENDTIME");
            Object endtime = map.get("ENDTIME");
            Object url = map.get("URL");
            Object taskdesc = map.get("TASKDESC");
            Object priorityid = map.get("PRIORITYID");
            xmlstr += "<APPTASKID>" + apptaskid + "</APPTASKID>";
            xmlstr += "<APPID>" + appid + "</APPID>";
            xmlstr += "<TASKNAME>" + taskname + "</TASKNAME>";
            xmlstr += "<TASKTYPEID>" + tasktypeid + "</TASKTYPEID>";
            xmlstr += "<APPSENDUID>" + appsenduid + "</APPSENDUID>";
            xmlstr += "<APPRECEIVEUID>" + appreceiveuid + "</APPRECEIVEUID>";
            xmlstr += "<SENDTIME>" + sendtime + "</SENDTIME>";
            xmlstr += "<ENDTIME>" + endtime + "</ENDTIME>";
            xmlstr += "<URL>" + url + "</URL>";
            xmlstr += "<TASKDESC>" + taskdesc + "</TASKDESC>";
            xmlstr += "<PRIORITYID>" + priorityid + "</PRIORITYID>";
            xmlstr += "</TASK>";
        }
        xmlstr += "</TASKS>";
        returnValue = xmlstr;
        return returnValue;
    }

    //调用门户接口
    public void getiInterface(SysUserDO user,WfdVFlowDO flow) {
        getInterfaceService getInterfaceService = SpringContextUtils.getBean(getInterfaceService.class);

        String str = getStr(user,flow);
        String xml = WSSoapClient.SoapClientParam("http://192.168.7.19:8084/UnionTask/services/TaskMgrControl",
                "addTaskNew",
                "http://com/meritit/portal/uniontask/webservice",
                "xml",
                str);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("新增待办信息接口调用", str, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("新增待办信息接口调用", str, "失败");
            } else {
                getInterfaceService.insMesLogs("新增待办信息接口调用", "调用门户接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }


}
