package com.example.demo.interFaces;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.dataAnalysis.model.ZDModel;
import com.example.demo.dataAnalysis.service.ZDModelService;
import com.example.demo.superTools.DateExChanges;
import com.example.demo.superTools.HttpRequests;
import com.example.demo.superTools.MD5;
import com.example.demo.superTools.MqttService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.io.UnsupportedEncodingException;
import java.util.*;

public class ZDHttpToMQTT {

    @Autowired
    private ZDModelService zdModelService;

    @Resource
    private MqttService mqttService;

     public R setStart() {
        //终端号
        String terminalID="20221124";
        //密码
        String key="zdiAi&461$";
        //请求日期
        Date d = DateExChanges.nowDate();
        String strFormat="yyyyMMddHHmmss";
        String reqDateTime = DateExChanges.dateToStr(d,strFormat);

        //船舶ID
        String [] shipArray = {"1523551189783867393","1480716172607418370","1564176163535908866"};

        for(int i =0;i<shipArray.length;i++)
        {
            String shipId =shipArray[i];
            List<ZDModel> zdModelList = zdModelService.getModelByshipID(shipArray[i]);
            if(zdModelList!=null&&zdModelList.size()>0)
            {
                List<String> pList=new ArrayList<>();
                Map<String,String> modelMap = new HashMap<>();
                for(int j = 0;j<zdModelList.size();j++)
                {
                    pList.add(zdModelList.get(j).getPoint());
                    modelMap.put(zdModelList.get(j).getPoint(),zdModelList.get(j).getCloudp()==null?"0":zdModelList.get(j).getCloudp());
                }
                String p_str = "[\""+String.join(",", pList)+"\"]";
                p_str = p_str.replace(",","\",\"");
                p_str = p_str.replace(" ","");

                String req_str="{\"shipId\":\""+shipArray[i]+"\",\"points\":"+p_str+"}";

                //加密
                Base64.Encoder encoder = Base64.getEncoder();
                String bs64_str = null;
                try {
                    bs64_str = encoder.encodeToString(req_str.getBytes("UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
                //bs64_str = URLEncoder.encode(bs64_str, "UTF-8");

                String md5 ="terminalID="+terminalID+"&reqDateTime="+reqDateTime+"&requestMsg="+bs64_str+"&key="+key;
                //MD5加密
                String sign_1 = MD5.md52(md5);
                //附加参数
                String para1="terminalID="+terminalID+"&reqDateTime="+reqDateTime+"&sign="+sign_1+"&requestMsg="+bs64_str;
                //请求地址
                String url_1 = "https://databack.ship.zdiai.com/shipState/pse?"+para1;
                //发起请求
                String res_1 =  HttpRequests.req(url_1,"GET");

                JSONObject jsonObject = JSONObject.parseObject(res_1);
                String sta = jsonObject.getString("status");
                if(sta.equalsIgnoreCase("0000")&&jsonObject.getJSONObject("data")!=null)
                {//成功获取到值，进行解析
                    DataAnalysis(shipId,jsonObject.getJSONObject("data"),modelMap);
                }
                else
                {
                    return R.error(jsonObject.getString("msg"));
                }
            }
            else
            {
                return R.error("未配置该船的点位信息："+shipArray[i]);
            }
        }
        return R.ok().put("instance", "OK");
    }

    /**
     * 数据解析及转发
     * @param  dataObj 获取到的数据包
     * @param modelMap 监测点Id和设备属性对照
     */
    private void DataAnalysis(String shipId, @NotNull JSONObject dataObj, Map<String,String> modelMap)
    {
        //根云接收消息主题
        String topic="v4/p/post/thing/live/json/1.1";
        //转发到云端的点位信息
        String properties="";
        //获取时间
        Long timestap = dataObj.getLong("timestamp");
        //读取获取的记录
        JSONArray recArray = dataObj.getJSONArray("records");
        //解析记录
        for(int j=0;j<recArray.size();j++)
        {
            //解析单条记录
            JSONObject object = JSONArray.parseObject(recArray.get(j).toString());
            String id = object.getString("id");
            String value = object.getString("value");
            //根据对照表，将震兑检测点位Id转换成根云设备属性
            if(modelMap.containsKey(id))
            {
                String pname = modelMap.get(id);
                properties +="\""+pname+"\":"+value+",";
            }
        }
        properties = properties.substring(0,properties.length()-1);
        properties ="{"+properties+"}";
        //Item
        String item="\"items\":[{\"qBad\":{},\"ts\":"+timestap+",\"properties\":"+properties+"}]";

        String devId="";
        if(shipId.equalsIgnoreCase("1480716172607418370"))
        {
            devId = "6600DWTCTLP002";
        }
        else if(shipId.equalsIgnoreCase("1523551189783867393"))
        {
            devId = "6600DWTCTLP001";
        }
        else {
            devId="";
        }

        String thing="\"things\": [{\"id\":\""+devId+"\",\"thingType\":\"Device\","+item+"}]";

        String body ="\"body\": {"+thing+"}";

        String payload="{\"header\":{},"+body+"}";

        //信息Json格式化
        String msg = JSON.toJSONString(payload);
        //MQTT发布
        mqttService.Pub(topic,payload);
    }
}
