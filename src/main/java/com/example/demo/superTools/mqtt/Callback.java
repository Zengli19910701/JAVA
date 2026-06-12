package com.example.demo.superTools.mqtt;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.BC7500.entity.*;
import com.example.demo.BC7500.service.*;
import com.example.demo.LPG3300.entity.*;
import com.example.demo.LPG3300.service.*;
import com.example.demo.cargoDataAnalysis.entity.*;
import com.example.demo.cargoDataAnalysis.service.*;
import com.example.demo.machineDataAnalysis.entity.DeviHistoryStatus;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 发布消息的回调类
 *
 * 必须实现MqttCallback的接口并实现对应的相关接口方法CallBack 类将实现 MqttCallBack。
 * 每个客户机标识都需要一个回调实例。在此示例中，构造函数传递客户机标识以另存为实例数据。
 * 在回调中，将它用来标识已经启动了该回调的哪个实例。
 * 必须在回调类中实现三个方法：
 *
 *  public void messageArrived(MqttTopic topic, MqttMessage message)接收已经预订的发布。
 *
 *  public void connectionLost(Throwable cause)在断开连接时调用。
 *
 *  public void deliveryComplete(MqttDeliveryToken token))
 *  接收到已经发布的 QoS 1 或 QoS 2 消息的传递令牌时调用。
 *  由 MqttClient.connect 激活此回调。
 *
 */
@Slf4j
public class Callback implements MqttCallback {
    //缓存消息数据  宁化
    public static String msg = "";
    public static String imgA = "";
    public static String imgB = "";
    public static String imgC = "";
    public static String imgD = "";
    public static String imgE = "";
    public static String imgF = "";
    public static String imgCargoA = "";
    public static String imgCargoB = "";
    public static String imgCargoC = "";
    public static String imgCargoD = "";
    public static String imgCargoE = "";
    public static String imgCargoF = "";

    public static RdNH418 rdNH418=new RdNH418();
    public static RdNH419 rdNH419=new RdNH419();
    public static RdNH420 rdNH420=new RdNH420();
    public static RdNH421 rdNH421=new RdNH421();
    public static RdNH422 rdNH422=new RdNH422();
    public static RdNH423 rdNH423=new RdNH423();
    public static RdNH424 rdNH424=new RdNH424();
    public static RdNH431 rdNH431=new RdNH431();
    public static RdNH432 rdNH432=new RdNH432();

    public static RdNH426FM rdNH426FM=new RdNH426FM();
    public static RdNH426LLJ rdNH426LLJ=new RdNH426LLJ();
    public static RdNH426SJB rdNH426SJB=new RdNH426SJB();
    public static RdNH426XH rdNH426XH=new RdNH426XH();
    public static RdNH426YWA rdNH426YWA=new RdNH426YWA();
    public static RdNH426YWB rdNH426YWB=new RdNH426YWB();
    public static RdNH426ZJ rdNH426ZJ=new RdNH426ZJ();
    public static Alarm426 alarm426=new Alarm426();
    public static RDNH426APPEAL rdnh426APPEAL = new RDNH426APPEAL();

    //3300m3LPG船---------------------------------------------------------------------------------------
    public static Lpg3300djzt01 lpg3300DJZT01=new Lpg3300djzt01();
    public static Lpg3300djzt02 lpg3300DJZT02=new Lpg3300djzt02();
    public static Lpg3300cjdr01 lpg3300CJDR=new Lpg3300cjdr01();
    public static Lpg3300devAlarmInfo lpg3300devAlarmInfo=new Lpg3300devAlarmInfo();
    public static Lpg3300devOpsPlan lpg3300devOpsPlan = new Lpg3300devOpsPlan();
    public static Lpg3300ReqFaultDiagnosis lpg3300ReqFaultDiagnosis = new Lpg3300ReqFaultDiagnosis();
    private int count=0; //用于保存数据的间隔计数器

    //BC7500船------------------------------------------------------------------------------------------
    public static Bc7500DevAlarmInfo bc7500DevAlarmInfo=new Bc7500DevAlarmInfo();
    public static Bc7500DevOpsPlan bc7500DevOpsPlan=new Bc7500DevOpsPlan();
    public static Bc7500ReqFaultDiagnosis bc7500ReqFaultDiagnosis=new Bc7500ReqFaultDiagnosis();
    public static Bc7500Zydjp11 bc7500Zydjp11=new Bc7500Zydjp11();
    public static Bc7500Zydjp12 bc7500Zydjp12 =new Bc7500Zydjp12();
    public static Bc7500Zydjp21 bc7500Zydjp21 =new Bc7500Zydjp21();
    public static Bc7500Zydjp22 bc7500Zydjp22 =new Bc7500Zydjp22();

    //缓存设备实时参数数据
    public static Map<String, DeviHistoryStatus> deviceIndexMap = new HashMap<String, DeviHistoryStatus>();
    final private static List<String> MODES_RUN = Arrays.asList("AUTO", "MDI", "JOG");

    @Override
    public void connectionLost(Throwable cause) {
        // 连接丢失后，一般在这里面进行重连
        System.out.println("连接断开，可以做重连");
    }

    @Override
    public void deliveryComplete(IMqttDeliveryToken token) {
        System.out.println("deliveryComplete---------" + token.isComplete());
    }

    @Override
    public void messageArrived(String topic, MqttMessage message) throws Exception {
        // subscribe后得到的消息会执行到这里面
        //System.out.println("接收消息主题 : " + topic);
        //System.out.println("接收消息Qos : " + message.getQos());
        //System.out.println("接收消息内容 : " + new String(message.getPayload()));

        //宁化
        if(topic.equalsIgnoreCase("wmmp/device/rtdata"))
        {
            msg = new String(message.getPayload());
        }
        else if(topic.equalsIgnoreCase("wmmp/NH418/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"418");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH419/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"419");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH420/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"420");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH421/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"421");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH422/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"422");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH423/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"423");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH424/rtdata")) //"wmmp/NH424/rtdata"
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"424");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH431/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"431");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH432/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAnalysis(pd,"432");
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/rtdata")) //"wmmp/NH426/rtdata"
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                Msg426Analysis(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/alarmdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAlarm426Analysis(pd);
                //log.info(pd);
            }
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/appeal"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAlarm426Appeal(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/video/A"))// "wmmp/NH426/video/A"
        {
            imgCargoA = new String(message.getPayload());
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/video/B"))
        {
            imgCargoB = new String(message.getPayload());
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/video/C"))
        {
            imgCargoC = new String(message.getPayload());
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/video/D"))
        {
            imgCargoD = new String(message.getPayload());
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/video/E"))
        {
            imgCargoE = new String(message.getPayload());
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.equalsIgnoreCase("wmmp/NH426/video/F"))
        {
            imgCargoF = new String(message.getPayload());
            //System.out.println(alarmmsgCargoSms);
        }
        else if(topic.contains("wmmp/video/A"))
        {
            imgA = new String(message.getPayload());
        }
        else if(topic.contains("wmmp/video/B"))
        {
            imgB = new String(message.getPayload());
        }
        else if(topic.contains("wmmp/video/C"))
        {
            imgC = new String(message.getPayload());
        }
        else if(topic.contains("wmmp/video/D"))
        {
            imgD = new String(message.getPayload());
        }
        else if(topic.contains("wmmp/video/E"))
        {
            imgE = new String(message.getPayload());
        }
        else if(topic.contains("wmmp/video/F"))
        {
            imgF = new String(message.getPayload());
        }

        //LPG3300-----------------------------------------------------------------------------
        else if(topic.equalsIgnoreCase("wmmp/LPG/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgLPG3300Analysis(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/LPG/alarmdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAlarmLPG3300Analysis(pd);
                //log.info(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/LPG/SingleAlarm"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAlarmLPG3300Analysis(pd);
                //log.info(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/LPG/MultiAlarm"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAlarmLPG3300Analysis(pd);
                //log.info(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/LPG/Diagnosis"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgDiagnosisLPG3300Analysis(pd);
                //log.info(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/LPG/DevopsPlan"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgDevopsPlanLPG3300Analysis(pd);
                //log.info(pd);
            }
        }

        //BC7500------------------------------------------------------------------------------
        else if(topic.equalsIgnoreCase("wmmp/BC/rtdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgBC7500Analysis(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/BC/alarmdata"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgAlarmBC7500Analysis(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/BC/Diagnosis"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgDiagnosisBC7500Analysis(pd);
            }
        }
        else if(topic.equalsIgnoreCase("wmmp/BC/DevopsPlan"))
        {
            String pd = new String(message.getPayload());
            //保存到数据库
            if(pd!=null&&!pd.isEmpty())
            {
                MsgDevopsPlanBC7500Analysis(pd);
            }
        }

        //System.out.println(topic + message);

        //Author：XD Date:2023/3/13
        //获取新强联MQTT数据存入缓存
        /*
        String actSpeed = "";//主轴实际转速
        String actFeedrate = "";//实际进给速度
        String deviceMode = "";//设备操作模式
        String runStatus = "";//程序运行状态
        String cmdSpeed = "";//主轴设定转速
        String cycleTime = "";//程序运行时间
        String progName = "";//当前程序名称
        String driverLoad = "";//主轴负载
        String alarmNumber = "";//当前报警号
        String aaCur = "";//主轴电流
        String actSpeed2= "";//通道2主轴实际转速
        String actFeedrate2= "";//通道2实际进给速度
        String deviceMode2= "";//通道2设备操作模式
        String runStatus2 = "";//通道2程序运行状态
        String cycleTime2= "";//通道2程序运行时间
        String progName2= "";//通道2当前程序名称
        String mStatus = "";//设备状态
        String commStatus= "";//设备是否离线


        if (topic.equalsIgnoreCase("v4/p/post/thing/live/json/1.1")) {
            JSONObject jsonObject = (JSONObject) JSONObject.toJSON(JSON.parse(new String(message.getPayload())));
            JSONObject body = (JSONObject) JSONObject.toJSON(jsonObject.get("body"));
            Object things = body.get("things");
            JSONArray objects = JSONArray.parseArray(things.toString());

            for (int i = 0; i <= objects.size() - 1; i++) {
                Object o = objects.get(i);
                JSONObject data = (JSONObject) JSONObject.toJSON(o);
                String id = data.get("id").toString();

                DeviHistoryStatus deviceIndexModel = new DeviHistoryStatus();
                DeviceStatusModel deviceStatusModel = new DeviceStatusModel();
                Object items1 = data.get("items");
                JSONArray items = JSONArray.parseArray(items1.toString());
                if (items.size() > 0) {
                    Object o1 = items.get(0);
                    JSONObject machineData = (JSONObject) JSONObject.toJSON(o1);
                    JSONObject properties = (JSONObject) JSONObject.toJSON(machineData.get("properties"));
                    String eventTime = machineData.get("ts").toString();
                    //设备状态为离线则参数显示为空
                    commStatus = getValue(properties, "__commstatus__");
                    if(commStatus.equalsIgnoreCase("0")){
                        actSpeed = "";
                        actFeedrate = "";
                        runStatus = "";
                        cmdSpeed = "";
                        cycleTime = "";
                        progName = "";
                        driverLoad = "";
                        alarmNumber = "";
                        aaCur = "";
                        actSpeed2 = "";
                        actFeedrate2 = "";
                        deviceMode2 = "";
                        runStatus2 = "";
                        cycleTime2 = "";
                        progName2 = "";
                        mStatus = "0";
                        deviceMode = "";
                    }else{
                        actSpeed = getValue(properties, "ACT_SPEED");
                        actFeedrate = getValue(properties, "ACT_FEEDRATE");
                        deviceMode = getValue(properties, "DEVICE_MODE");
                        runStatus = getValue(properties, "RUN_STATUS");
                        cmdSpeed = getValue(properties, "CMD_SPEED");
                        cycleTime = getValue(properties, "CYCLE_TIME");
                        progName = getValue(properties, "PROG_NAME");
                        driverLoad = getValue(properties, "DRIVER_LOAD");
                        alarmNumber = getValue(properties, "ALARM_NUMBER");
                        aaCur = getValue(properties, "AA_CUR");
                        actSpeed2 = getValue(properties, "ACT_SPEED2");
                        actFeedrate2 = getValue(properties, "ACT_FEEDRATE2");
                        deviceMode2 = getValue(properties, "DEVICE_MODE2");
                        runStatus2 = getValue(properties, "RUN_STATUS2");
                        cycleTime2 = getValue(properties, "CYCLE_TIME2");
                        progName2 = getValue(properties, "PROG_NAME2");
                        Double speedMain = StringUtils.isNotBlank(actSpeed) ? Double.valueOf(actSpeed) : 0d;
                        Double speedGive = StringUtils.isNotBlank(actFeedrate) ? Double.valueOf(actFeedrate) : 0d;
                        Double speedMain2 = StringUtils.isNotBlank(actSpeed2) ? Double.valueOf(actSpeed2) : 0d;
                        Double speedGive2 = StringUtils.isNotBlank(actFeedrate2) ? Double.valueOf(actFeedrate2) : 0d;
                        if(id.equals("LiChe10M_1") || id.equals("LiChe10M_2")){
                            if(runStatus.equals("2")){
                                mStatus = "1";
                            }else{
                                mStatus = "2";
                            }
                        }else{
                            if(runStatus.equals("2") || ((Math.abs(speedMain) > 1 && speedGive > 0.03 && MODES_RUN.contains(deviceMode.toUpperCase())) || (Math.abs(speedMain2) > 1 && speedGive2 > 0.03 && MODES_RUN.contains(deviceMode.toUpperCase())))){
                                mStatus = "1";
                            }else{
                                mStatus = "2";
                            }
                        }
                    }
                    deviceIndexModel.setEquiId(id);
                    deviceIndexModel.setActSpeed(actSpeed);
                    deviceIndexModel.setActFeedrate(actFeedrate);
                    deviceIndexModel.setDeviceMode(deviceMode);
                    deviceIndexModel.setRunStatus(runStatus);
                    deviceIndexModel.setCmdSpeed(cmdSpeed);
                    deviceIndexModel.setCycleTime(cycleTime);
                    deviceIndexModel.setProgName(progName);
                    deviceIndexModel.setDriverLoad(driverLoad);
                    deviceIndexModel.setAlarmNumber(alarmNumber);
                    deviceIndexModel.setAaCur(aaCur);
                    deviceIndexModel.setActSpeed2(actSpeed2);
                    deviceIndexModel.setActFeedrate2(actFeedrate2);
                    deviceIndexModel.setDeviceMode2(deviceMode2);
                    deviceIndexModel.setRunStatus2(runStatus2);
                    deviceIndexModel.setCycleTime2(cycleTime2);
                    deviceIndexModel.setProgName2(progName2);
                    deviceIndexModel.setCommStatus(commStatus);
                    deviceIndexModel.setMStatus(mStatus);
                    deviceIndexModel.setEventTime(timeStamp2Date(eventTime));
                    //实时参数数据入缓存
                    deviceIndexMap.put(id,deviceIndexModel);
                    //设备状态存储,数据处理暂未使用
                    deviceStatusModel.setId(id);
                    deviceStatusModel.setMStatus(mStatus);



                }
            }
        }
        */
    }

    //宁化------------------------------------------------------------------------------------------------
    //消息解析
    private void MsgAnalysis(String newMeg,String dev)
    {
        //根据JSON格式逐层解析
        JSONObject jsonObject = JSONObject.parseObject(newMeg);
        JSONObject body =jsonObject.getJSONObject("body");
        JSONArray objects = body.getJSONArray("things");
        for (int i = 0; i < objects.size() ; i++) {
            JSONObject data = objects.getJSONObject(i);
            JSONArray items = data.getJSONArray("items");
           // String id = data.get("id").toString();
            //设备对象判定
            if (dev.contains("418")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        ts = ts.substring(0,10).concat("000");
                        rdNH418 = JSONObject.toJavaObject(pro, RdNH418.class);
                        rdNH418.setTs(ts);
                        SaveDate.saveDate.sv418(rdNH418);
                    }
                }
            }
            else if (dev.contains("419")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH419 = JSONObject.toJavaObject(pro, RdNH419.class);
                        rdNH419.setTs(ts);
                        SaveDate.saveDate.sv419(rdNH419);
                    }
                }
            }
            else if (dev.contains("420")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH420 = JSONObject.toJavaObject(pro, RdNH420.class);
                        rdNH420.setTs(ts);
                        SaveDate.saveDate.sv420(rdNH420);
                    }
                }
            }
            else if (dev.contains("421")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH421 = JSONObject.toJavaObject(pro, RdNH421.class);
                        rdNH421.setTs(ts);
                        SaveDate.saveDate.sv421(rdNH421);
                    }
                }
            }
            else if (dev.contains("422")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH422 = JSONObject.toJavaObject(pro, RdNH422.class);
                        rdNH422.setTs(ts);
                        SaveDate.saveDate.sv422(rdNH422);
                    }
                }
            }
            else if (dev.contains("423")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH423 = JSONObject.toJavaObject(pro, RdNH423.class);
                        rdNH423.setTs(ts);
                        SaveDate.saveDate.sv423(rdNH423);
                    }
                }
            }
            else if (dev.contains("424")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH424 = JSONObject.toJavaObject(pro, RdNH424.class);
                        rdNH424.setTs(ts);
                        SaveDate.saveDate.sv424(rdNH424);
                    }
                }
            }
            else if (dev.contains("431")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH431 = JSONObject.toJavaObject(pro, RdNH431.class);
                        rdNH431.setTs(ts);
                        SaveDate.saveDate.sv431(rdNH431);
                    }
                }
            }
            else if (dev.contains("432")) {
                if (items.size() > 0) {
                    for (int j = 0; j < items.size(); j++) {
                        JSONObject item = items.getJSONObject(j);
                        JSONObject pro = item.getJSONObject("properties");
                        String ts = item.getString("ts");
                        rdNH432 = JSONObject.toJavaObject(pro, RdNH432.class);
                        rdNH432.setTs(ts);
                        SaveDate.saveDate.sv432(rdNH432);
                    }
                }
            }
        }
    }

    //426消息解析
    private void Msg426Analysis(String newMeg)
    {
        JSONArray devArray = JSONArray.parseArray(newMeg);
        if(devArray.size()>0&&devArray!=null)
        {
            for(int i=0;i<devArray.size();i++)
            {
                JSONObject dev = devArray.getJSONObject(i);
                String devId = dev.getString("id");
                boolean onLine = dev.getBoolean("dev_online");
                String ts = dev.getString("ts");
                JSONArray dataArray =dev.getJSONArray("dev_data");
                if(onLine&&dataArray!=null&&dataArray.size()>0)
                {
                    //解析主机监控数据包
                    if(devId.equalsIgnoreCase("NH426ZJJK001"))
                    {
                        DataAnalysisZJ(dataArray,ts);
                    }
                    else if(devId.equalsIgnoreCase("NH426FMYK001"))
                    {//解析阀门遥控数据包
                        DataAnalysisFM(dataArray,ts);
                    }
                    else if(devId.equalsIgnoreCase("NH426LLJ001"))
                    {//解析流量计数据包
                        DataAnalysisLLJ(dataArray,ts);
                    }
                    else if(devId.equalsIgnoreCase("NH426SJB001"))
                    {//解析深井泵/货油泵数据包
                        DataAnalysisSJB(dataArray,ts);
                    }
                    else if(devId.equalsIgnoreCase("NH426XHCJ001"))
                    {//解析信号采集箱数据包
                        DataAnalysisXH(dataArray,ts);
                    }
                    else if(devId.equalsIgnoreCase("NH426YWYC001"))
                    {//解析液位遥测系统数据包
                        DataAnalysisYW(dataArray,ts);
                    }
                }
            }
        }
    }

    //426报警消息解析
    private void MsgAlarm426Analysis(String newMeg)
    {
        JSONArray alarmArray = JSONArray.parseArray(newMeg);
        if(alarmArray.size()>0&&alarmArray!=null)
        {
            for(int i=0;i<alarmArray.size();i++)
            {
                JSONObject alarmInfo = alarmArray.getJSONObject(i);
                alarm426 = JSONObject.toJavaObject(alarmInfo, Alarm426.class);
                SaveDate.saveDate.svAlarm426(alarm426);
            }
        }
    }

    //报警申诉
    private void MsgAlarm426Appeal(String newMeg)
    {
        rdnh426APPEAL = new RDNH426APPEAL();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            rdnh426APPEAL.setAlarmid((String) jsonMap.get("alarm_id"));
            rdnh426APPEAL.setAlarminfo((String) jsonMap.get("alarminfo"));
            rdnh426APPEAL.setAlarmtype((String) jsonMap.get("alarmtype"));
            rdnh426APPEAL.setAlarmzrr((String) jsonMap.get("alarmzrr"));
            rdnh426APPEAL.setAlarmlev((String) jsonMap.get("alarmlev"));
            rdnh426APPEAL.setStartedts((Long) jsonMap.get("started_ts"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.sv426Appeal(rdnh426APPEAL);
    }

    //解析主机监控
    private void DataAnalysisZJ(JSONArray dataArray,String ts)
    {
        rdNH426ZJ=new RdNH426ZJ();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            if(tagnum.equalsIgnoreCase("1"))
            {
                rdNH426ZJ.setMainspeed(Double.parseDouble(data.getString("value")));
            }
        }
        //设置时间戳，保存
        rdNH426ZJ.setTs(ts);
        SaveDate.saveDate.sv426ZJ(rdNH426ZJ);
    }

    //解析阀门遥控
    private void DataAnalysisFM(JSONArray dataArray,String ts)
    {
        rdNH426FM = new RdNH426FM();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum){
                case "13":rdNH426FM.setCot1phalarm(data.getIntValue("value"));break;
                case "14":rdNH426FM.setCot1phhalarm(data.getIntValue("value"));break;
                case "15":rdNH426FM.setCot2phalarm(data.getIntValue("value"));break;
                case "16":rdNH426FM.setCot2phhalarm(data.getIntValue("value"));break;

                case "17":rdNH426FM.setCot3phalarm(data.getIntValue("value"));break;
                case "18":rdNH426FM.setCot3phhalarm(data.getIntValue("value"));break;
                case "19":rdNH426FM.setCot4phalarm(data.getIntValue("value"));break;
                case "20":rdNH426FM.setCot4phhalarm(data.getIntValue("value"));break;

                case "21":rdNH426FM.setCot5phalarm(data.getIntValue("value"));break;
                case "22":rdNH426FM.setCot5phhalarm(data.getIntValue("value"));break;
                case "23":rdNH426FM.setSlopphalarm(data.getIntValue("value"));break;
                case "24":rdNH426FM.setSlopphhalarm(data.getIntValue("value"));break;

                case "25":rdNH426FM.setCot1shalarm(data.getIntValue("value"));break;
                case "26":rdNH426FM.setCot1shhalarm(data.getIntValue("value"));break;
                case "27":rdNH426FM.setCot2shalarm(data.getIntValue("value"));break;
                case "28":rdNH426FM.setCot2shhalarm(data.getIntValue("value"));break;

                case "29":rdNH426FM.setCot3shalarm(data.getIntValue("value"));break;
                case "30":rdNH426FM.setCot3shhalarm(data.getIntValue("value"));break;
                case "31":rdNH426FM.setCot4shalarm(data.getIntValue("value"));break;
                case "32":rdNH426FM.setCot4shhalarm(data.getIntValue("value"));break;

                case "33":rdNH426FM.setCot5shalarm(data.getIntValue("value"));break;
                case "34":rdNH426FM.setCot5shhalarm(data.getIntValue("value"));break;
                case "35":rdNH426FM.setSlopshalarm(data.getIntValue("value"));break;
                case "36":rdNH426FM.setSlopshhalarm(data.getIntValue("value"));break;
            }
        }
        //设置时间戳，保存
        rdNH426FM.setTs(ts);
        SaveDate.saveDate.sv426FM(rdNH426FM);
    }

    //解析流量计
    private void DataAnalysisLLJ(JSONArray dataArray,String ts)
    {
        rdNH426LLJ=new RdNH426LLJ();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");

            switch (tagnum) {
                case "1":rdNH426LLJ.setVflowauengout(data.getDoubleValue("value"));break;
                case "2":rdNH426LLJ.setVflowauengin(data.getDoubleValue("value"));break;
                case "3":rdNH426LLJ.setMaflowmengout(data.getDoubleValue("value"));break;
                case "4":rdNH426LLJ.setMaflowhfoin(data.getDoubleValue("value"));break;

                case "5":rdNH426LLJ.setMaflowmgoin(data.getDoubleValue("value"));break;
                case "6":rdNH426LLJ.setMaflowcomboiler(data.getDoubleValue("value"));break;
                case "7":rdNH426LLJ.setMaflowfuelboiler(data.getDoubleValue("value"));break;
                case "8":rdNH426LLJ.setDenmengout(data.getDoubleValue("value"));break;

                case "9":rdNH426LLJ.setDenhfoin(data.getDoubleValue("value"));break;
                case "10":rdNH426LLJ.setDenmgoin(data.getDoubleValue("value"));break;
                case "11":rdNH426LLJ.setDencomboiler(data.getDoubleValue("value"));break;
                case "12":rdNH426LLJ.setDenfuelboiler(data.getDoubleValue("value"));break;

                case "13":rdNH426LLJ.setTmpmengout(data.getDoubleValue("value"));break;
                case "14":rdNH426LLJ.setTmphfoin(data.getDoubleValue("value"));break;
                case "15":rdNH426LLJ.setTmpmgoin(data.getDoubleValue("value"));break;
                case "16":rdNH426LLJ.setTmpcomboiler(data.getDoubleValue("value"));break;

                case "17":rdNH426LLJ.setTmpfuelboiler(data.getDoubleValue("value"));break;
                case "18":rdNH426LLJ.setVflowmengout(data.getDoubleValue("value"));break;
                case "19":rdNH426LLJ.setVflowhfoin(data.getDoubleValue("value"));break;
                case "20":rdNH426LLJ.setVflowmgoin(data.getDoubleValue("value"));break;

                case "21":rdNH426LLJ.setVflowcomboiler(data.getDoubleValue("value"));break;
                case "22":rdNH426LLJ.setVflowfuelboiler(data.getDoubleValue("value"));break;
                case "23":rdNH426LLJ.setTomaflowmengout(data.getDoubleValue("value"));break;
                case "24":rdNH426LLJ.setTomaflowhfoin(data.getDoubleValue("value"));break;

                case "25":rdNH426LLJ.setTomaflowmgoin(data.getDoubleValue("value"));break;
                case "26":rdNH426LLJ.setTomaflowcomboiler(data.getDoubleValue("value"));break;
                case "27":rdNH426LLJ.setTomaflowfuelboiler(data.getDoubleValue("value"));break;
                case "28":rdNH426LLJ.setTomaflowauengout(data.getDoubleValue("value"));break;

                case "29":rdNH426LLJ.setTomaflowauengin(data.getDoubleValue("value"));break;
                case "30":rdNH426LLJ.setTovflowmengout(data.getDoubleValue("value"));break;
                case "31":rdNH426LLJ.setTovflowhfoin(data.getDoubleValue("value"));break;
                case "32":rdNH426LLJ.setTovflowmgoin(data.getDoubleValue("value"));break;

                case "33":rdNH426LLJ.setTovflowcomboiler(data.getDoubleValue("value"));break;
                case "34":rdNH426LLJ.setTovflowfuelboiler(data.getDoubleValue("value"));break;
                case "35":rdNH426LLJ.setHfostorage(data.getDoubleValue("value"));break;
                case "36":rdNH426LLJ.setMgostorage(data.getDoubleValue("value"));break;

                case "37":rdNH426LLJ.setHfoin(data.getDoubleValue("value"));break;
                case "38":rdNH426LLJ.setMgoin(data.getDoubleValue("value"));break;
                case "39":rdNH426LLJ.setAuengout(data.getDoubleValue("value"));break;
                case "40":rdNH426LLJ.setHfomengout(data.getDoubleValue("value"));break;

                case "41":rdNH426LLJ.setMgomengout(data.getDoubleValue("value"));break;
                case "42":rdNH426LLJ.setHfocomboiler(data.getDoubleValue("value"));break;
                case "43":rdNH426LLJ.setMgocomboiler(data.getDoubleValue("value"));break;
                case "44":rdNH426LLJ.setHfofuelboiler(data.getDoubleValue("value"));break;

                case "45":rdNH426LLJ.setMgofuelboiler(data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        rdNH426LLJ.setTs(ts);
        SaveDate.saveDate.sv426LLJ(rdNH426LLJ);
    }

    //解析深井泵/货油泵
    private void DataAnalysisSJB(JSONArray dataArray,String ts)
    {
        rdNH426SJB=new RdNH426SJB();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum) {
                case "97":rdNH426SJB.setP1pumpspeed(data.getDoubleValue("value"));break;
                case "98":rdNH426SJB.setP1pumpcurrent(data.getDoubleValue("value"));break;
                case "99":rdNH426SJB.setP1pumppower(data.getDoubleValue("value"));break;
                case "100":rdNH426SJB.setP2pumpspeed(data.getDoubleValue("value"));break;

                case "101":rdNH426SJB.setP2pumpcurrent(data.getDoubleValue("value"));break;
                case "102":rdNH426SJB.setP2pumppower(data.getDoubleValue("value"));break;
                case "103":rdNH426SJB.setP3pumpspeed(data.getDoubleValue("value"));break;
                case "104":rdNH426SJB.setP3pumpcurrent(data.getDoubleValue("value"));break;

                case "105":rdNH426SJB.setP3pumppower(data.getDoubleValue("value"));break;
                case "106":rdNH426SJB.setP4pumpspeed(data.getDoubleValue("value"));break;
                case "107":rdNH426SJB.setP4pumpcurrent(data.getDoubleValue("value"));break;
                case "108":rdNH426SJB.setP4pumppower(data.getDoubleValue("value"));break;

                case "109":rdNH426SJB.setP5pumpspeed(data.getDoubleValue("value"));break;
                case "110":rdNH426SJB.setP5pumpcurrent(data.getDoubleValue("value"));break;
                case "111":rdNH426SJB.setP5pumppower(data.getDoubleValue("value"));break;
                case "112":rdNH426SJB.setP6pumpspeed(data.getDoubleValue("value"));break;

                case "113":rdNH426SJB.setP6pumpcurrent(data.getDoubleValue("value"));break;
                case "114":rdNH426SJB.setP6pumppower(data.getDoubleValue("value"));break;
                case "115":rdNH426SJB.setS1pumpspeed(data.getDoubleValue("value"));break;
                case "116":rdNH426SJB.setS1pumpcurrent(data.getDoubleValue("value"));break;

                case "117":rdNH426SJB.setS1pumppower(data.getDoubleValue("value"));break;
                case "118":rdNH426SJB.setS2pumpspeed(data.getDoubleValue("value"));break;
                case "119":rdNH426SJB.setS2pumpcurrent(data.getDoubleValue("value"));break;
                case "120":rdNH426SJB.setS2pumppower(data.getDoubleValue("value"));break;

                case "121":rdNH426SJB.setS3pumpspeed(data.getDoubleValue("value"));break;
                case "122":rdNH426SJB.setS3pumpcurrent(data.getDoubleValue("value"));break;
                case "123":rdNH426SJB.setS3pumppower(data.getDoubleValue("value"));break;
                case "124":rdNH426SJB.setS4pumpspeed(data.getDoubleValue("value"));break;

                case "125":rdNH426SJB.setS4pumpcurrent(data.getDoubleValue("value"));break;
                case "126":rdNH426SJB.setS4pumppower(data.getDoubleValue("value"));break;
                case "127":rdNH426SJB.setS5pumpspeed(data.getDoubleValue("value"));break;
                case "128":rdNH426SJB.setS5pumpcurrent(data.getDoubleValue("value"));break;

                case "129":rdNH426SJB.setS5pumppower(data.getDoubleValue("value"));break;
                case "130":rdNH426SJB.setS6pumpspeed(data.getDoubleValue("value"));break;
                case "131":rdNH426SJB.setS6pumpcurrent(data.getDoubleValue("value"));break;
                case "132":rdNH426SJB.setS6pumppower(data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        rdNH426SJB.setTs(ts);
        SaveDate.saveDate.sv426SJB(rdNH426SJB);
    }

    //解析信号采集箱
    private void DataAnalysisXH(JSONArray dataArray,String ts)
    {
        rdNH426XH=new RdNH426XH();
        for(int i=0;i<dataArray.size();i++) {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum) {
                case "24":rdNH426XH.setPumproomtopcg(data.getDoubleValue("value"));break;
                case "25":rdNH426XH.setPumproommidcg(data.getDoubleValue("value"));break;
                case "26":rdNH426XH.setPumproombotcg(data.getDoubleValue("value"));break;
                case "27":rdNH426XH.setPumproomtoph2s(data.getDoubleValue("value"));break;

                case "28":rdNH426XH.setPumproommidh2s(data.getDoubleValue("value"));break;
                case "29":rdNH426XH.setPumproomboth2s(data.getDoubleValue("value"));break;
                case "41":rdNH426XH.setCqsbw1pcg(data.getDoubleValue("value"));break;
                case "42":rdNH426XH.setCqsbw1scg(data.getDoubleValue("value"));break;

                case "43":rdNH426XH.setCqsbw2pcg(data.getDoubleValue("value"));break;
                case "44":rdNH426XH.setCqsbw2scg(data.getDoubleValue("value"));break;
                case "45":rdNH426XH.setCqsbw3pcg(data.getDoubleValue("value"));break;
                case "46":rdNH426XH.setCqsbw3scg(data.getDoubleValue("value"));break;

                case "47":rdNH426XH.setCqsbw4pcg(data.getDoubleValue("value"));break;
                case "48":rdNH426XH.setCqsbw4scg(data.getDoubleValue("value"));break;
                case "49":rdNH426XH.setCqsbw5pcg(data.getDoubleValue("value"));break;
                case "50":rdNH426XH.setCqsbw5scg(data.getDoubleValue("value"));break;

                case "52":rdNH426XH.setCqsdeckmfoldscg(data.getDoubleValue("value"));break;
                case "53":rdNH426XH.setCqsairconcg(data.getDoubleValue("value"));break;
                case "54":rdNH426XH.setCqsuppdeckinpcg(data.getDoubleValue("value"));break;
                case "55":rdNH426XH.setCqsuppdeckinscg(data.getDoubleValue("value"));break;

                case "56":rdNH426XH.setCqsdeckmfoldpcg(data.getDoubleValue("value"));break;
                case "57":rdNH426XH.setCqsbw1ph2s(data.getDoubleValue("value"));break;
                case "58":rdNH426XH.setCqsbw1sh2s(data.getDoubleValue("value"));break;
                case "59":rdNH426XH.setCqsbw2ph2s(data.getDoubleValue("value"));break;

                case "60":rdNH426XH.setCqsbw2sh2s(data.getDoubleValue("value"));break;
                case "61":rdNH426XH.setCqsbw3ph2s(data.getDoubleValue("value"));break;
                case "62":rdNH426XH.setCqsbw3sh2s(data.getDoubleValue("value"));break;
                case "63":rdNH426XH.setCqsbw4ph2s(data.getDoubleValue("value"));break;

                case "64":rdNH426XH.setCqsbw4sh2s(data.getDoubleValue("value"));break;
                case "65":rdNH426XH.setCqsbw5ph2s(data.getDoubleValue("value"));break;
                case "66":rdNH426XH.setCqsbw5sh2s(data.getDoubleValue("value"));break;
                case "68":rdNH426XH.setCqsdeckmfoldsh2s(data.getDoubleValue("value"));break;

                case "69":rdNH426XH.setCqsairconh2s(data.getDoubleValue("value"));break;
                case "70":rdNH426XH.setCqsuppdeckinph2s(data.getDoubleValue("value"));break;
                case "71":rdNH426XH.setCqsuppdeckinsh2s(data.getDoubleValue("value"));break;
                case "72":rdNH426XH.setCqsdeckmfoldph2s(data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        rdNH426XH.setTs(ts);
        SaveDate.saveDate.sv426XH(rdNH426XH);
    }

    //解析液位遥测系统
    private void DataAnalysisYW(JSONArray dataArray,String ts)
    {
        rdNH426YWA=new RdNH426YWA();
        rdNH426YWB=new RdNH426YWB();
        for(int i=0;i<dataArray.size();i++) {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum) {
                case "2":rdNH426YWA.setCot1pinnage(data.getDoubleValue("value"));break;
                case "3":rdNH426YWA.setCot1ppressure(data.getDoubleValue("value"));break;
                case "8":rdNH426YWA.setCot1paveragetemp(data.getDoubleValue("value"));break;
                case "12":rdNH426YWA.setCot1sinnage(data.getDoubleValue("value"));break;

                case "13":rdNH426YWA.setCot1spressure(data.getDoubleValue("value"));break;
                case "18":rdNH426YWA.setCot1saveragetemp(data.getDoubleValue("value"));break;
                case "22":rdNH426YWA.setCot2pinnage(data.getDoubleValue("value"));break;
                case "23":rdNH426YWA.setCot2ppressure(data.getDoubleValue("value"));break;

                case "28":rdNH426YWA.setCot2paveragetemp(data.getDoubleValue("value"));break;
                case "32":rdNH426YWA.setCot2sinnage(data.getDoubleValue("value"));break;
                case "33":rdNH426YWA.setCot2spressure(data.getDoubleValue("value"));break;
                case "38":rdNH426YWA.setCot2saveragetemp(data.getDoubleValue("value"));break;

                case "42":rdNH426YWA.setCot3pinnage(data.getDoubleValue("value"));break;
                case "43":rdNH426YWA.setCot3ppressure(data.getDoubleValue("value"));break;
                case "48":rdNH426YWA.setCot3paveragetemp(data.getDoubleValue("value"));break;
                case "52":rdNH426YWA.setCot3sinnage(data.getDoubleValue("value"));break;

                case "53":rdNH426YWA.setCot3spressure(data.getDoubleValue("value"));break;
                case "58":rdNH426YWA.setCot3saveragetemp(data.getDoubleValue("value"));break;
                case "62":rdNH426YWA.setCot4pinnage(data.getDoubleValue("value"));break;
                case "63":rdNH426YWA.setCot4ppressure(data.getDoubleValue("value"));break;

                case "68":rdNH426YWA.setCot4paveragetemp(data.getDoubleValue("value"));break;
                case "72":rdNH426YWA.setCot4sinnage(data.getDoubleValue("value"));break;
                case "73":rdNH426YWA.setCot4spressure(data.getDoubleValue("value"));break;
                case "78":rdNH426YWA.setCot4saveragetemp(data.getDoubleValue("value"));break;

                case "82":rdNH426YWA.setCot5pinnage(data.getDoubleValue("value"));break;
                case "83":rdNH426YWA.setCot5ppressure(data.getDoubleValue("value"));break;
                case "88":rdNH426YWA.setCot5paveragetemp(data.getDoubleValue("value"));break;
                case "92":rdNH426YWA.setCot5sinnage(data.getDoubleValue("value"));break;

                case "93":rdNH426YWA.setCot5spressure(data.getDoubleValue("value"));break;
                case "98":rdNH426YWA.setCot5saveragetemp(data.getDoubleValue("value"));break;
                case "102":rdNH426YWA.setSloppinnage(data.getDoubleValue("value"));break;
                case "103":rdNH426YWA.setSlopppressure(data.getDoubleValue("value"));break;

                case "108":rdNH426YWA.setSloppaveragetemp(data.getDoubleValue("value"));break;
                case "112":rdNH426YWA.setSlopsinnage(data.getDoubleValue("value"));break;
                case "113":rdNH426YWA.setSlopspressure(data.getDoubleValue("value"));break;
                case "118":rdNH426YWA.setSlopsaveragetemp(data.getDoubleValue("value"));break;

                case "121":rdNH426YWA.setNo1yzbinp(data.getDoubleValue("value"));break;
                case "123":rdNH426YWA.setNo1yzboutp(data.getDoubleValue("value"));break;
                case "125":rdNH426YWA.setNo2yzbinp(data.getDoubleValue("value"));break;
                case "127":rdNH426YWA.setNo2yzboutp(data.getDoubleValue("value"));break;

                case "129":rdNH426YWA.setNo1xcbinp(data.getDoubleValue("value"));break;
                case "131":rdNH426YWA.setNo1xcboutp(data.getDoubleValue("value"));break;
                case "133":rdNH426YWA.setNo2xcbinp(data.getDoubleValue("value"));break;
                case "135":rdNH426YWA.setNo2xcboutp(data.getDoubleValue("value"));break;

                case "184":rdNH426YWA.setNo1wbtplevel(data.getDoubleValue("value"));break;
                case "188":rdNH426YWA.setNo2wbtplevel(data.getDoubleValue("value"));break;
                case "192":rdNH426YWA.setNo3wbtplevel(data.getDoubleValue("value"));break;
                case "196":rdNH426YWA.setNo4wbtplevel(data.getDoubleValue("value"));break;

                case "200":rdNH426YWA.setNo5wbtplevel(data.getDoubleValue("value"));break;
                case "204":rdNH426YWA.setNo1wbtslevel(data.getDoubleValue("value"));break;
                case "208":rdNH426YWA.setNo2wbtslevel(data.getDoubleValue("value"));break;
                case "212":rdNH426YWA.setNo3wbtslevel(data.getDoubleValue("value"));break;

                case "216":rdNH426YWA.setNo4wbtslevel(data.getDoubleValue("value"));break;
                case "220":rdNH426YWA.setNo5wbtslevel(data.getDoubleValue("value"));break;

                case "141":rdNH426YWB.setP1boutp(data.getDoubleValue("value"));break;
                case "143":rdNH426YWB.setS1boutp(data.getDoubleValue("value"));break;
                case "145":rdNH426YWB.setP2boutp(data.getDoubleValue("value"));break;
                case "147":rdNH426YWB.setS2boutp(data.getDoubleValue("value"));break;

                case "149":rdNH426YWB.setP3boutp(data.getDoubleValue("value"));break;
                case "151":rdNH426YWB.setS3boutp(data.getDoubleValue("value"));break;
                case "153":rdNH426YWB.setP4boutp(data.getDoubleValue("value"));break;
                case "155":rdNH426YWB.setS4boutp(data.getDoubleValue("value"));break;

                case "157":rdNH426YWB.setP5boutp(data.getDoubleValue("value"));break;
                case "159":rdNH426YWB.setS5boutp(data.getDoubleValue("value"));break;
                case "161":rdNH426YWB.setSloppboutp(data.getDoubleValue("value"));break;
                case "163":rdNH426YWB.setSlopsboutp(data.getDoubleValue("value"));break;

                case "237":rdNH426YWB.setNo1prycr(data.getDoubleValue("value"));break;
                case "241":rdNH426YWB.setNo1srycr(data.getDoubleValue("value"));break;
                case "245":rdNH426YWB.setNo2prycr(data.getDoubleValue("value"));break;
                case "249":rdNH426YWB.setNo2srycr(data.getDoubleValue("value"));break;

                case "253":rdNH426YWB.setT1qycr(data.getDoubleValue("value"));break;
                case "257":rdNH426YWB.setT2qycr(data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        rdNH426YWA.setTs(ts);
        SaveDate.saveDate.sv426YWA(rdNH426YWA);

        //设置时间戳，保存
        rdNH426YWB.setTs(ts);
        SaveDate.saveDate.sv426YWB(rdNH426YWB);
    }

    //LPG3300------------------------------------------------------------------------------------------------
    private void MsgLPG3300Analysis(String newMeg){
        if(count<30){//每隔30个数存一次
            count++;
        }else {count=0;}
        int temp=count;
        JSONArray devArray = JSONArray.parseArray(newMeg);
        if(devArray.size()>0 && devArray!=null)
        {
            for(int i=0;i<devArray.size();i++)
            {
                JSONObject dev = devArray.getJSONObject(i);
                String devId = dev.getString("id");
                boolean onLine = dev.getBoolean("dev_online");
                String ts = dev.getString("ts");
                JSONArray dataArray =dev.getJSONArray("dev_data");
                if(onLine && dataArray!=null && dataArray.size()>0)
                {
                    //舵机状态01
                    if(devId.equalsIgnoreCase("3300m3LPGDJZT01"))
                    {
                        DataAnalysisDJZT01(dataArray,ts,temp);
                    }
                    else if(devId.equalsIgnoreCase("3300m3LPGDJZT02"))
                    {//舵机状态02
                        DataAnalysisDJZT02(dataArray,ts,temp);
                    }
                    else if(devId.equalsIgnoreCase("3300m3LPGCJDR01"))
                    {//超级电容实时数据
                        DataAnalysisCJDR01(dataArray,ts,temp);
                    }
                }
            }
        }
    }
    private void DataAnalysisDJZT01(JSONArray dataArray,String ts,int temp)
    {
        lpg3300DJZT01=new Lpg3300djzt01();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum){
                case "3":lpg3300DJZT01.setZdjzt003(data.getDoubleValue("value"));break;
                case "4":lpg3300DJZT01.setZdjzt004(data.getDoubleValue("value"));break;
                case "6":lpg3300DJZT01.setZdjzt006(data.getDoubleValue("value"));break;
                case "17":lpg3300DJZT01.setZdjzt017(data.getDoubleValue("value"));break;
                case "9":lpg3300DJZT01.setZdjzt009(data.getDoubleValue("value"));break;
                case "20":lpg3300DJZT01.setZdjzt020(data.getDoubleValue("value"));break;
                case "10":lpg3300DJZT01.setZdjzt010(data.getDoubleValue("value"));break;
                case "21":lpg3300DJZT01.setZdjzt021(data.getDoubleValue("value"));break;
                case "48":lpg3300DJZT01.setZdjzt048(data.getDoubleValue("value"));break;
                case "60":lpg3300DJZT01.setZdjzt060(data.getDoubleValue("value"));break;
                case "47":lpg3300DJZT01.setZdjzt047(data.getDoubleValue("value"));break;
                case "59":lpg3300DJZT01.setZdjzt059(data.getDoubleValue("value"));break;
                case "70":lpg3300DJZT01.setZdjzt070(data.getDoubleValue("value"));break;
                case "27":lpg3300DJZT01.setZdjzt027(data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        lpg3300DJZT01.setTs(ts);
        if(temp==30){
            SaveDate.saveDate.svlpg3300DJZT01(lpg3300DJZT01);
        }
    }
    private void DataAnalysisDJZT02(JSONArray dataArray,String ts,int temp)
    {
        lpg3300DJZT02=new Lpg3300djzt02();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum){
                case "3":lpg3300DJZT02.setYdjzt003(data.getDoubleValue("value"));break;
                case "6":lpg3300DJZT02.setYdjzt006(data.getDoubleValue("value"));break;
                case "9":lpg3300DJZT02.setYdjzt009(data.getDoubleValue("value"));break;
                case "10":lpg3300DJZT02.setYdjzt010(data.getDoubleValue("value"));break;
                case "44":lpg3300DJZT02.setYdjzt044(data.getDoubleValue("value"));break;
                case "45":lpg3300DJZT02.setYdjzt045(data.getDoubleValue("value"));break;
                case "4":lpg3300DJZT02.setYdjzt004(data.getDoubleValue("value"));break;
                case "67":lpg3300DJZT02.setYdjzt067(data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        lpg3300DJZT02.setTs(ts);
        if(temp==30){
            SaveDate.saveDate.svlpg3300DJZT02(lpg3300DJZT02);
        }
    }
    private void DataAnalysisCJDR01(JSONArray dataArray,String ts,int temp)
    {
        lpg3300CJDR=new Lpg3300cjdr01();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum){
                case "1":lpg3300CJDR.setCjdr001("N".equals(data.get("value")) ? 0.0 : data.getDoubleValue("value"));break;
                case "2":lpg3300CJDR.setCjdr002("N".equals(data.get("value")) ? 0.0 : data.getDoubleValue("value"));break;
                case "3":lpg3300CJDR.setCjdr003("N".equals(data.get("value")) ? 0.0 : data.getDoubleValue("value"));break;
                case "4":lpg3300CJDR.setCjdr004("N".equals(data.get("value")) ? 0.0 : data.getDoubleValue("value"));break;
                case "6":lpg3300CJDR.setCjdr006("N".equals(data.get("value")) ? 0.0 : data.getDoubleValue("value"));break;
                case "5":lpg3300CJDR.setCjdr005("N".equals(data.get("value")) ? 0.0 : data.getDoubleValue("value"));break;
            }
        }
        //设置时间戳，保存
        lpg3300CJDR.setTs(ts);
        if(temp==30){
            SaveDate.saveDate.svlpg3300CJDR01(lpg3300CJDR);
        }
    }
    private void MsgAlarmLPG3300Analysis(String newMeg)
    {
        lpg3300devAlarmInfo = new Lpg3300devAlarmInfo();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            lpg3300devAlarmInfo.setDevId((String) jsonMap.get("dev_id"));
            lpg3300devAlarmInfo.setDevModelId((String) jsonMap.get("dev_model_id"));
            lpg3300devAlarmInfo.setAlarming((String) jsonMap.get("alarming"));
            lpg3300devAlarmInfo.setStartedTs((Long) jsonMap.get("started_ts"));
            lpg3300devAlarmInfo.setEndedTs((Long) jsonMap.get("started_ts"));//！！！由于船端发过来的全为0.故设置为和started_ts一样，避免错误
            lpg3300devAlarmInfo.setAlarmCa((String) jsonMap.get("alarm_ca"));
            lpg3300devAlarmInfo.setState((String) jsonMap.get("state"));
            lpg3300devAlarmInfo.setOccurred(((Integer) jsonMap.get("occurred")).longValue());//收到的数据为0，需要转换
            lpg3300devAlarmInfo.setCustomInterval(((Integer) jsonMap.get("custom_interval")).longValue());//收到的数据为0，需要转换
            lpg3300devAlarmInfo.setAlarmModelId((String) jsonMap.get("alarm_model_id"));
            lpg3300devAlarmInfo.setAlarmId((String) jsonMap.get("alarm_id"));
            Map<String, Object> dev_data = (Map<String, Object>) jsonMap.get("dev_data");
            lpg3300devAlarmInfo.setDevData(dev_data.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.svAlarmInfo(lpg3300devAlarmInfo);
    }
    private void MsgDiagnosisLPG3300Analysis(String newMeg)
    {
        lpg3300ReqFaultDiagnosis = new Lpg3300ReqFaultDiagnosis();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            lpg3300ReqFaultDiagnosis.setRequestId((String) jsonMap.get("request_id"));
            lpg3300ReqFaultDiagnosis.setRequestType((String) jsonMap.get("request_type"));
            lpg3300ReqFaultDiagnosis.setTs((Long) jsonMap.get("ts"));
            lpg3300ReqFaultDiagnosis.setTimeout(((Integer) jsonMap.get("timeout")).longValue());
            lpg3300ReqFaultDiagnosis.setDescription((String) jsonMap.get("desc"));
            Map<String, Object> request_data = (Map<String, Object>) jsonMap.get("request_data");
            lpg3300ReqFaultDiagnosis.setDevId((String) request_data.get("dev_id"));
            lpg3300ReqFaultDiagnosis.setDevModelId((String) request_data.get("dev_model_id"));
            lpg3300ReqFaultDiagnosis.setDevType((String) request_data.get("dev_type"));
            lpg3300ReqFaultDiagnosis.setProductModel((String) request_data.get("product_model"));
            lpg3300ReqFaultDiagnosis.setDevData(request_data.get("dev_data").toString());
            String events = request_data.get("events").toString();
            lpg3300ReqFaultDiagnosis.setEvents(events.substring(1, events.length() - 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.svReqFaultDiagnosis(lpg3300ReqFaultDiagnosis);
    }
    private void MsgDevopsPlanLPG3300Analysis(String newMeg)
    {
       lpg3300devOpsPlan = new Lpg3300devOpsPlan();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            // 将 JSON 字符串转换为 Java 对象，使用指定的字符编码GBK
            //Map<String, Object> jsonMap = objectMapper.readValue(new String(newMeg.getBytes(StandardCharsets.ISO_8859_1), "GBK"), new TypeReference<HashMap<String, Object>>() {});
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            lpg3300devOpsPlan.setPlanId((String) jsonMap.get("plan_id"));
            lpg3300devOpsPlan.setRepairId((String) jsonMap.get("repair_id"));
            lpg3300devOpsPlan.setDevId((String) jsonMap.get("dev_id"));
            lpg3300devOpsPlan.setState((String) jsonMap.get("state"));
            lpg3300devOpsPlan.setPlanType((String) jsonMap.get("plan_type"));

            lpg3300devOpsPlan.setPlanCa((String) jsonMap.get("plan_ca"));
            lpg3300devOpsPlan.setFaultMode((String) jsonMap.get("fault_mode"));
            String job_contents = jsonMap.get("job_contents").toString();
            lpg3300devOpsPlan.setJobContents(job_contents.substring(1, job_contents.length() - 1));
            lpg3300devOpsPlan.setEhandbookId((String) jsonMap.get("ehandbook_id"));
            lpg3300devOpsPlan.setTs((Long) jsonMap.get("ts"));

            lpg3300devOpsPlan.setStartingTs((Long) jsonMap.get("starting_ts"));
            lpg3300devOpsPlan.setEndingTs((Long) jsonMap.get("ending_ts"));
            lpg3300devOpsPlan.setInitiator((String) jsonMap.get("initiator"));
            lpg3300devOpsPlan.setPersonInCharge((String) jsonMap.get("person_in_charge"));
            lpg3300devOpsPlan.setAuditor((String) jsonMap.get("auditor"));

            lpg3300devOpsPlan.setAuthorizer((String) jsonMap.get("authorizer"));
            lpg3300devOpsPlan.setTaskType((String) jsonMap.get("task_type"));
            lpg3300devOpsPlan.setReminded((String) jsonMap.get("reminded"));
            lpg3300devOpsPlan.setDescription((String) jsonMap.get("desc"));
            lpg3300devOpsPlan.setInterval(((Integer) jsonMap.get("interval")).longValue());

        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.svdevOpsPlan(lpg3300devOpsPlan);
    }

    //BC7500------------------------------------------------------------------------------------------------
    private void MsgBC7500Analysis(String newMeg){
        if(count<30){//每隔30个数存一次
            count++;
        }else {count=0;}
        int temp=count;

        JSONArray devArray = JSONArray.parseArray(newMeg);
        if(devArray.size()>0 && devArray!=null)
        {
            for(int i=0;i<devArray.size();i++)
            {
                JSONObject dev = devArray.getJSONObject(i);
                String devId = dev.getString("id");
                boolean onLine = dev.getBoolean("dev_online");
                String ts = dev.getString("ts");
                JSONArray dataArray =dev.getJSONArray("dev_data");
                if(onLine && dataArray!=null && dataArray.size()>0)
                {
                    if(devId.equalsIgnoreCase("NH7500ZYDJ001"))
                    {//P1
                        DataAnalysisZYDJ01(dataArray,ts,temp);
                    }
                    else if(devId.equalsIgnoreCase("NH7500ZYDJ002"))
                    {//P2
                        DataAnalysisZYDJ02(dataArray,ts,temp);
                    }
                }
            }
        }
    }
    private void DataAnalysisZYDJ01(JSONArray dataArray,String ts,int temp)
    {
        bc7500Zydjp11=new Bc7500Zydjp11();
        bc7500Zydjp12=new Bc7500Zydjp12();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum){
                case "27":bc7500Zydjp11.setZydj027(data.getIntValue("value"));break;
                case "68":bc7500Zydjp11.setZydj068(data.getDoubleValue("value"));break;
                case "66":bc7500Zydjp11.setZydj066(data.getDoubleValue("value"));break;
                case "67":bc7500Zydjp11.setZydj067(data.getDoubleValue("value"));break;
                case "5":bc7500Zydjp11.setZydj005(data.getIntValue("value"));break;
                case "6":bc7500Zydjp11.setZydj006(data.getIntValue("value"));break;
                case "10":bc7500Zydjp11.setZydj010(data.getIntValue("value"));break;
                case "9":bc7500Zydjp11.setZydj009(data.getIntValue("value"));break;
                case "11":bc7500Zydjp11.setZydj011(data.getIntValue("value"));break;
                case "8":bc7500Zydjp11.setZydj008(data.getIntValue("value"));break;
                case "7":bc7500Zydjp11.setZydj007(data.getIntValue("value"));break;
                case "15":bc7500Zydjp11.setZydj015(data.getIntValue("value"));break;
                case "47":bc7500Zydjp11.setZydj047(data.getDoubleValue("value"));break;
                case "48":bc7500Zydjp11.setZydj048(data.getDoubleValue("value"));break;
                case "39":bc7500Zydjp11.setZydj039(data.getDoubleValue("value"));break;
                case "43":bc7500Zydjp11.setZydj043(data.getDoubleValue("value"));break;
                case "40":bc7500Zydjp11.setZydj040(data.getDoubleValue("value"));break;
                case "41":bc7500Zydjp11.setZydj041(data.getDoubleValue("value"));break;
                case "42":bc7500Zydjp11.setZydj042(data.getDoubleValue("value"));break;

                case "16":bc7500Zydjp12.setZydj016(data.getIntValue("value"));break;
                case "17":bc7500Zydjp12.setZydj017(data.getIntValue("value"));break;
                case "21":bc7500Zydjp12.setZydj021(data.getIntValue("value"));break;
                case "20":bc7500Zydjp12.setZydj020(data.getIntValue("value"));break;
                case "22":bc7500Zydjp12.setZydj022(data.getIntValue("value"));break;
                case "19":bc7500Zydjp12.setZydj019(data.getIntValue("value"));break;
                case "18":bc7500Zydjp12.setZydj018(data.getIntValue("value"));break;
                case "26":bc7500Zydjp12.setZydj026(data.getIntValue("value"));break;
                case "59":bc7500Zydjp12.setZydj059(data.getDoubleValue("value"));break;
                case "60":bc7500Zydjp12.setZydj060(data.getDoubleValue("value"));break;
                case "51":bc7500Zydjp12.setZydj051(data.getDoubleValue("value"));break;
                case "55":bc7500Zydjp12.setZydj055(data.getDoubleValue("value"));break;
                case "52":bc7500Zydjp12.setZydj052(data.getDoubleValue("value"));break;
                case "53":bc7500Zydjp12.setZydj053(data.getDoubleValue("value"));break;
                case "54":bc7500Zydjp12.setZydj054(data.getDoubleValue("value"));break;

            }
        }
        //设置时间戳，保存
        bc7500Zydjp11.setTs(ts);
        bc7500Zydjp12.setTs(ts);
        if(temp==30){
            SaveDate.saveDate.svBc7500p11(bc7500Zydjp11);
            SaveDate.saveDate.svBc7500p12(bc7500Zydjp12);
        }
    }
    private void DataAnalysisZYDJ02(JSONArray dataArray,String ts,int temp)
    {
        bc7500Zydjp21=new Bc7500Zydjp21();
        bc7500Zydjp22=new Bc7500Zydjp22();
        for(int i=0;i<dataArray.size();i++)
        {
            JSONObject data = dataArray.getJSONObject(i);
            String tagnum = data.getString("tagnum");
            switch (tagnum){
                case "27":bc7500Zydjp21.setZydj027(data.getIntValue("value"));break;
                case "68":bc7500Zydjp21.setZydj068(data.getDoubleValue("value"));break;
                case "66":bc7500Zydjp21.setZydj066(data.getDoubleValue("value"));break;
                case "67":bc7500Zydjp21.setZydj067(data.getDoubleValue("value"));break;
                case "5":bc7500Zydjp21.setZydj005(data.getIntValue("value"));break;
                case "6":bc7500Zydjp21.setZydj006(data.getIntValue("value"));break;
                case "10":bc7500Zydjp21.setZydj010(data.getIntValue("value"));break;
                case "9":bc7500Zydjp21.setZydj009(data.getIntValue("value"));break;
                case "11":bc7500Zydjp21.setZydj011(data.getIntValue("value"));break;
                case "8":bc7500Zydjp21.setZydj008(data.getIntValue("value"));break;
                case "7":bc7500Zydjp21.setZydj007(data.getIntValue("value"));break;
                case "15":bc7500Zydjp21.setZydj015(data.getIntValue("value"));break;
                case "47":bc7500Zydjp21.setZydj047(data.getDoubleValue("value"));break;
                case "48":bc7500Zydjp21.setZydj048(data.getDoubleValue("value"));break;
                case "39":bc7500Zydjp21.setZydj039(data.getDoubleValue("value"));break;
                case "43":bc7500Zydjp21.setZydj043(data.getDoubleValue("value"));break;
                case "40":bc7500Zydjp21.setZydj040(data.getDoubleValue("value"));break;
                case "41":bc7500Zydjp21.setZydj041(data.getDoubleValue("value"));break;
                case "42":bc7500Zydjp21.setZydj042(data.getDoubleValue("value"));break;

                case "16":bc7500Zydjp22.setZydj016(data.getIntValue("value"));break;
                case "17":bc7500Zydjp22.setZydj017(data.getIntValue("value"));break;
                case "21":bc7500Zydjp22.setZydj021(data.getIntValue("value"));break;
                case "20":bc7500Zydjp22.setZydj020(data.getIntValue("value"));break;
                case "22":bc7500Zydjp22.setZydj022(data.getIntValue("value"));break;
                case "19":bc7500Zydjp22.setZydj019(data.getIntValue("value"));break;
                case "18":bc7500Zydjp22.setZydj018(data.getIntValue("value"));break;
                case "26":bc7500Zydjp22.setZydj026(data.getIntValue("value"));break;
                case "59":bc7500Zydjp22.setZydj059(data.getDoubleValue("value"));break;
                case "60":bc7500Zydjp22.setZydj060(data.getDoubleValue("value"));break;
                case "51":bc7500Zydjp22.setZydj051(data.getDoubleValue("value"));break;
                case "55":bc7500Zydjp22.setZydj055(data.getDoubleValue("value"));break;
                case "52":bc7500Zydjp22.setZydj052(data.getDoubleValue("value"));break;
                case "53":bc7500Zydjp22.setZydj053(data.getDoubleValue("value"));break;
                case "54":bc7500Zydjp22.setZydj054(data.getDoubleValue("value"));break;

            }
        }
        //设置时间戳，保存
        bc7500Zydjp21.setTs(ts);
        bc7500Zydjp22.setTs(ts);
        if(temp==30){
            SaveDate.saveDate.svBc7500p21(bc7500Zydjp21);
            SaveDate.saveDate.svBc7500p22(bc7500Zydjp22);
        }
    }
    private void MsgAlarmBC7500Analysis(String newMeg)
    {
        bc7500DevAlarmInfo = new Bc7500DevAlarmInfo();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            bc7500DevAlarmInfo.setDevId((String) jsonMap.get("dev_id"));
            bc7500DevAlarmInfo.setDevModelId((String) jsonMap.get("dev_model_id"));
            bc7500DevAlarmInfo.setAlarming((String) jsonMap.get("alarming"));
            bc7500DevAlarmInfo.setStartedTs((Long) jsonMap.get("started_ts"));
            bc7500DevAlarmInfo.setEndedTs((Long) jsonMap.get("started_ts"));//！！！由于船端发过来的全为0.故设置为和started_ts一样，避免错误
            bc7500DevAlarmInfo.setAlarmCa((String) jsonMap.get("alarm_ca"));
            bc7500DevAlarmInfo.setState((String) jsonMap.get("state"));
            bc7500DevAlarmInfo.setOccurred(((Integer) jsonMap.get("occurred")).longValue());//收到的数据为0，需要转换
            bc7500DevAlarmInfo.setCustomInterval(((Integer) jsonMap.get("custom_interval")).longValue());//收到的数据为0，需要转换
            bc7500DevAlarmInfo.setAlarmModelId((String) jsonMap.get("alarm_model_id"));
            bc7500DevAlarmInfo.setAlarmId((String) jsonMap.get("alarm_id"));
            Map<String, Object> dev_data = (Map<String, Object>) jsonMap.get("dev_data");
            bc7500DevAlarmInfo.setDevData(dev_data.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.svBcAlarmInfo(bc7500DevAlarmInfo);
    }
    private void MsgDiagnosisBC7500Analysis(String newMeg)
    {
        bc7500ReqFaultDiagnosis = new Bc7500ReqFaultDiagnosis();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            bc7500ReqFaultDiagnosis.setRequestId((String) jsonMap.get("request_id"));
            bc7500ReqFaultDiagnosis.setRequestType((String) jsonMap.get("request_type"));
            bc7500ReqFaultDiagnosis.setTs((Long) jsonMap.get("ts"));
            bc7500ReqFaultDiagnosis.setTimeout(((Integer) jsonMap.get("timeout")).longValue());
            bc7500ReqFaultDiagnosis.setDescription((String) jsonMap.get("desc"));
            Map<String, Object> request_data = (Map<String, Object>) jsonMap.get("request_data");
            bc7500ReqFaultDiagnosis.setDevId((String) request_data.get("dev_id"));
            bc7500ReqFaultDiagnosis.setDevModelId((String) request_data.get("dev_model_id"));
            bc7500ReqFaultDiagnosis.setDevType((String) request_data.get("dev_type"));
            bc7500ReqFaultDiagnosis.setProductModel((String) request_data.get("product_model"));
            bc7500ReqFaultDiagnosis.setDevData(request_data.get("dev_data").toString());
            String events = request_data.get("events").toString();
            bc7500ReqFaultDiagnosis.setEvents(events.substring(1, events.length() - 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.svBcReqFaultDiagnosis(bc7500ReqFaultDiagnosis);
    }
    private void MsgDevopsPlanBC7500Analysis(String newMeg)
    {
        bc7500DevOpsPlan = new Bc7500DevOpsPlan();
        try {
            // 创建 ObjectMapper 对象
            ObjectMapper objectMapper = new ObjectMapper();
            // 将 JSON 字符串转换为 Java 对象，使用指定的字符编码GBK
            //Map<String, Object> jsonMap = objectMapper.readValue(new String(newMeg.getBytes(StandardCharsets.ISO_8859_1), "GBK"), new TypeReference<HashMap<String, Object>>() {});
            Map<String, Object> jsonMap = objectMapper.readValue(newMeg, new TypeReference<HashMap<String, Object>>() {});
            // 访问 JSON 对象的属性
            bc7500DevOpsPlan.setPlanId((String) jsonMap.get("plan_id"));
            bc7500DevOpsPlan.setRepairId((String) jsonMap.get("repair_id"));
            bc7500DevOpsPlan.setDevId((String) jsonMap.get("dev_id"));
            bc7500DevOpsPlan.setState((String) jsonMap.get("state"));
            bc7500DevOpsPlan.setPlanType((String) jsonMap.get("plan_type"));

            bc7500DevOpsPlan.setPlanCa((String) jsonMap.get("plan_ca"));
            bc7500DevOpsPlan.setFaultMode((String) jsonMap.get("fault_mode"));
            String job_contents = jsonMap.get("job_contents").toString();
            bc7500DevOpsPlan.setJobContents(job_contents.substring(1, job_contents.length() - 1));
            bc7500DevOpsPlan.setEhandbookId((String) jsonMap.get("ehandbook_id"));
            bc7500DevOpsPlan.setTs((Long) jsonMap.get("ts"));

            bc7500DevOpsPlan.setStartingTs((Long) jsonMap.get("starting_ts"));
            bc7500DevOpsPlan.setEndingTs((Long) jsonMap.get("ending_ts"));
            bc7500DevOpsPlan.setInitiator((String) jsonMap.get("initiator"));
            bc7500DevOpsPlan.setPersonInCharge((String) jsonMap.get("person_in_charge"));
            bc7500DevOpsPlan.setAuditor((String) jsonMap.get("auditor"));

            bc7500DevOpsPlan.setAuthorizer((String) jsonMap.get("authorizer"));
            bc7500DevOpsPlan.setTaskType((String) jsonMap.get("task_type"));
            bc7500DevOpsPlan.setReminded((String) jsonMap.get("reminded"));
            bc7500DevOpsPlan.setDescription((String) jsonMap.get("desc"));
            bc7500DevOpsPlan.setInterval(((Integer) jsonMap.get("interval")).longValue());

        } catch (Exception e) {
            e.printStackTrace();
        }
        SaveDate.saveDate.svBcDevOpsPlan(bc7500DevOpsPlan);
    }

    @Component
    //保存数据集成组件
    public static class SaveDate
    {
        @Resource
        private RdNH418Service rd418Svr;

        @Resource
        private RdNH419Service rd419Svr;

        @Resource
        private RdNH420Service rd420Svr;

        @Resource
        private RdNH421Service rd421Svr;

        @Resource
        private RdNH422Service rd422Svr;

        @Resource
        private RdNH423Service rd423Svr;

        @Resource
        private RdNH424Service rd424Svr;

        @Resource
        private RdNH431Service rd431Svr;

        @Resource
        private RdNH432Service rd432Svr;

        @Resource
        private RdNH426FMService rd426FMSvr;

        @Resource
        private RdNH426LLJService rd426LLJSvr;

        @Resource
        private RdNH426SJBService rd426SJBSvr;

        @Resource
        private RdNH426XHService rd426XHSvr;

        @Resource
        private RdNH426YWAService rd426YWASvr;

        @Resource
        private RdNH426YWBService rd426YWBSvr;

        @Resource
        private RdNH426ZJService rd426ZJSvr;

        @Resource
        private Alarm426Service alarm426Svr;

        @Resource
        private RDNH426APPEALService rdnh426APPEALSvr;

        //LPG3300--------------------------------------------------------------------------------
        @Resource
        private Lpg3300djzt01Service lpg3300DJZT01Svr;
        @Resource
        private Lpg3300djzt02Service lpg3300DJZT02Svr;
        @Resource
        private Lpg3300cjdr01Service lpg3300CJDR01Svr;
        @Resource
        private Lpg3300devAlarmInfoService lpg3300devAlarmInfoSvr;
        @Resource
        private Lpg3300devOpsPlanService lpg3300devOpsPlanSvr;
        @Resource
        private Lpg3300ReqFaultDiagnosisService lpg3300ReqFaultDiagnosisSvr;

        //BC7500--------------------------------------------------------------------------------
        @Resource
        private Bc7500Zydjp11Service bc7500Zydjp11Service;
        @Resource
        private Bc7500Zydjp12Service bc7500Zydjp12Service;
        @Resource
        private Bc7500Zydjp21Service bc7500Zydjp21Service;
        @Resource
        private Bc7500Zydjp22Service bc7500Zydjp22Service;
        @Resource
        private Bc7500DevAlarmInfoService bc7500DevAlarmInfoService;
        @Resource
        private Bc7500DevOpsPlanService bc7500DevOpsPlanService;
        @Resource
        private Bc7500ReqFaultDiagnosisService bc7500ReqFaultDiagnosisService;


        public  static SaveDate saveDate;
        @PostConstruct //通过@PostConstruct实现初始化bean之前进行的操作
        public void init() {
            System.out.println("初始化");
            saveDate = this;
            saveDate.rd418Svr=this.rd418Svr;
            saveDate.rd419Svr=this.rd419Svr;
            saveDate.rd420Svr=this.rd420Svr;
            saveDate.rd421Svr=this.rd421Svr;
            saveDate.rd422Svr = this.rd422Svr;
            saveDate.rd423Svr = this.rd423Svr;
            saveDate.rd424Svr = this.rd424Svr;
            saveDate.rd431Svr = this.rd431Svr;
            saveDate.rd432Svr = this.rd432Svr;

            saveDate.rd426FMSvr = this.rd426FMSvr;
            saveDate.rd426LLJSvr = this.rd426LLJSvr;
            saveDate.rd426SJBSvr = this.rd426SJBSvr;
            saveDate.rd426XHSvr = this.rd426XHSvr;
            saveDate.rd426YWASvr = this.rd426YWASvr;
            saveDate.rd426YWBSvr = this.rd426YWBSvr;
            saveDate.rd426ZJSvr = this.rd426ZJSvr;

            saveDate.alarm426Svr=this.alarm426Svr;
            saveDate.rdnh426APPEALSvr=this.rdnh426APPEALSvr;

            //LPG3300-----------------------------------------------------------------
            saveDate.lpg3300DJZT01Svr=this.lpg3300DJZT01Svr;
            saveDate.lpg3300DJZT02Svr=this.lpg3300DJZT02Svr;
            saveDate.lpg3300CJDR01Svr=this.lpg3300CJDR01Svr;
            saveDate.lpg3300devAlarmInfoSvr=this.lpg3300devAlarmInfoSvr;
            saveDate.lpg3300devOpsPlanSvr=this.lpg3300devOpsPlanSvr;
            saveDate.lpg3300ReqFaultDiagnosisSvr=this.lpg3300ReqFaultDiagnosisSvr;
            //BC7500--------------------------------------------------------------------------------
            saveDate.bc7500Zydjp11Service=this.bc7500Zydjp11Service;
            saveDate.bc7500Zydjp12Service=this.bc7500Zydjp12Service;
            saveDate.bc7500Zydjp21Service=this.bc7500Zydjp21Service;
            saveDate.bc7500Zydjp22Service=this.bc7500Zydjp22Service;
            saveDate.bc7500DevAlarmInfoService=this.bc7500DevAlarmInfoService;
            saveDate.bc7500DevOpsPlanService=this.bc7500DevOpsPlanService;
            saveDate.bc7500ReqFaultDiagnosisService=this.bc7500ReqFaultDiagnosisService;
        }

        public void sv418(RdNH418 rd)
        {
            rd418Svr.save(rd);
        }

        public void sv419(RdNH419 rd)
        {
            rd419Svr.save(rd);
        }

        public void sv420(RdNH420 rd)
        {
            rd420Svr.save(rd);
        }

        public void sv421(RdNH421 rd)
        {
            rd421Svr.save(rd);
        }

        public void sv422(RdNH422 rd)
        {
            rd422Svr.save(rd);
        }

        public void sv423(RdNH423 rd)
        {
            rd423Svr.save(rd);
        }

        public void sv424(RdNH424 rd)
        {
            rd424Svr.save(rd);
        }

        public void sv431(RdNH431 rd)
        {
            rd431Svr.save(rd);
        }

        public void sv432(RdNH432 rd)
        {
            rd432Svr.save(rd);
        }

        public void sv426FM(RdNH426FM rd)
        {
            rd426FMSvr.save(rd);
        }

        public void sv426LLJ(RdNH426LLJ rd)
        {
            rd426LLJSvr.save(rd);
        }

        public void sv426SJB(RdNH426SJB rd)
        {
            rd426SJBSvr.save(rd);
        }

        public void sv426XH(RdNH426XH rd)
        {
            rd426XHSvr.save(rd);
        }

        public void sv426YWA(RdNH426YWA rd)
        {
            rd426YWASvr.save(rd);
        }

        public void sv426YWB(RdNH426YWB rd)
        {
            rd426YWBSvr.save(rd);
        }

        public void sv426ZJ(RdNH426ZJ rd)
        {
            rd426ZJSvr.save(rd);
        }

        public void svAlarm426(Alarm426 rd)
        {
            int cs = rd.getAlarming();
            String endts = rd.getEndedts();
            String modifyts = rd.getModified();
            String alarmId = rd.getAlarmid();
            QueryWrapper<Alarm426> awrapper = new QueryWrapper<Alarm426>().eq("alarmid",alarmId);
            Alarm426 a = alarm426Svr.getOne(awrapper);
            if(a!=null)
            {
                a.setAlarming(cs);
                a.setEndedts(endts);
                a.setModified(modifyts);
                alarm426Svr.updateById(a);
            }
            else
            {
                rd.setShipname("宁化426");
                alarm426Svr.save(rd);
            }
        }

        public void sv426Appeal(RDNH426APPEAL rd)
        {
            rdnh426APPEALSvr.save(rd);
        }
        //LPG3300-----------------------------------------------------------------------------------
        public void svlpg3300DJZT01(Lpg3300djzt01 rd) {lpg3300DJZT01Svr.save(rd);}
        public void svlpg3300DJZT02(Lpg3300djzt02 rd) {lpg3300DJZT02Svr.save(rd);}
        public void svlpg3300CJDR01(Lpg3300cjdr01 rd) {lpg3300CJDR01Svr.save(rd);}
        public void svAlarmInfo(Lpg3300devAlarmInfo rd) {lpg3300devAlarmInfoSvr.save(rd);}
        public void svdevOpsPlan(Lpg3300devOpsPlan rd) {lpg3300devOpsPlanSvr.save(rd);}
        public void svReqFaultDiagnosis(Lpg3300ReqFaultDiagnosis rd) {lpg3300ReqFaultDiagnosisSvr.save(rd);}

        //LPG3300-----------------------------------------------------------------------------------
        public void svBc7500p11(Bc7500Zydjp11 rd) {bc7500Zydjp11Service.save(rd);}
        public void svBc7500p12(Bc7500Zydjp12 rd) {bc7500Zydjp12Service.save(rd);}
        public void svBc7500p21(Bc7500Zydjp21 rd) {bc7500Zydjp21Service.save(rd);}
        public void svBc7500p22(Bc7500Zydjp22 rd) {bc7500Zydjp22Service.save(rd);}
        public void svBcAlarmInfo(Bc7500DevAlarmInfo rd) {bc7500DevAlarmInfoService.save(rd);}
        public void svBcDevOpsPlan(Bc7500DevOpsPlan rd) {bc7500DevOpsPlanService.save(rd);}
        public void svBcReqFaultDiagnosis(Bc7500ReqFaultDiagnosis rd) {bc7500ReqFaultDiagnosisService.save(rd);}
    }
}
