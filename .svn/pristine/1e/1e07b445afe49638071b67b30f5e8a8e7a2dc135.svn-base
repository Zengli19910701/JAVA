package com.example.demo.machineDataAnalysis.util;

import com.example.demo.machineDataAnalysis.entity.DeviceStatus;
import com.example.demo.machineDataAnalysis.model.DeviceIndexModel;
import com.example.demo.machineDataAnalysis.service.DeviCurrentStatusService;
import com.example.demo.machineDataAnalysis.service.DeviHistoryStatusService;
import com.example.demo.machineDataAnalysis.service.DeviceStatusService;
import com.example.demo.superTools.mqtt.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.*;

@Component
public class DateDeal {

    public static String actSpeed = "";//主轴实际转速
    public static String actFeedrate = "";//实际进给速度
    public static String deviceMode = "";//设备操作模式
    public static String runStatus = "";//程序运行状态
    public static String cmdSpeed = "";//主轴设定转速
    public static String cycleTime = "";//程序运行时间
    public static String progName = "";//当前程序名称
    public static String driverLoad = "";//主轴负载
    public static String alarmNumber = "";//当前报警号
    public static String aaCur = "";//主轴电流
    public static String actSpeed2 = "";//通道2主轴实际转速
    public static String actFeedrate2 = "";//通道2实际进给速度
    public static String deviceMode2 = "";//通道2设备操作模式
    public static String runStatus2 = "";//通道2程序运行状态
    public static String cycleTime2 = "";//通道2程序运行时间
    public static String progName2 = "";//通道2当前程序名称

    //缓存设备实时参数数据
    public static Map<String, DeviceStatus> deviceStatusMap = new HashMap<String, DeviceStatus>();
    SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMdd");

    @Autowired
    DeviCurrentStatusService deviCurrentStatusService;

    @Autowired
    DeviHistoryStatusService deviHistoryStatusService;

    @Autowired
    DeviceStatusService deviceStatusService;


    //缓存设备状态参数

    @Scheduled(cron = "0/4 * * * * *")
    public void updateStatus() throws Exception{
        //定时获取缓存中的数据更新到数据库中
        //遍历集合更新设备参数
        DeviceIndexModel deviceIndexModel = new DeviceIndexModel();
//        CargoStatusModel deviceStatus = new CargoStatusModel();

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.HOUR_OF_DAY, 24);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date stime = calendar.getTime();
        if(Callback.deviceIndexMap.size()>0){
            Callback.deviceIndexMap.forEach((id,deviceData) ->{
                if(id.length()>0 && deviceData.getCommStatus().equals("1")){
                    //更新到最新的实时状态数据
                    deviCurrentStatusService.updateDeviceCurrentStatus(deviceData);
                }
                if(deviceStatusMap.containsKey(id)){
                    //状态发生变化则入库
                    if(deviceStatusMap.get(id).getMStatus() != deviceData.getMStatus()){

                        //更新数据库状态结束时间
                        //判断结束时间是否跨天
                        if(fmt.format(deviceStatusMap.get(id).getStatusStartTime()).equals(fmt.format(deviceData.getEventTime()))){

                            deviceStatusMap.get(id).setStatusEndTime(deviceData.getEventTime());
                            deviceStatusService.updateDeviceStatus(deviceStatusMap.get(id));

                        }else{
                            deviceStatusMap.get(id).setStatusEndTime(stime);
                            deviceStatusService.updateDeviceStatus(deviceStatusMap.get(id));
                            deviceStatusMap.get(id).setStatusStartTime(stime);
                            deviceStatusMap.get(id).setStatusEndTime(deviceData.getEventTime());
                            deviceStatusMap.get(id).setId(UUID.randomUUID().toString().replace("-", ""));
                            deviceStatusMap.get(id).setCreatedTime(new Date());
                            deviceStatusService.save(deviceStatusMap.get(id));
                        }

                        //更新缓存数据
                        deviceStatusMap.get(id).setMStatus(deviceData.getMStatus());
                        deviceStatusMap.get(id).setStatusStartTime(deviceData.getEventTime());
                        deviceStatusMap.get(id).setStatusEndTime(null);
                        //新增状态数据
                        deviceStatusMap.get(id).setId(UUID.randomUUID().toString().replace("-", ""));
                        deviceStatusMap.get(id).setCreatedTime(new Date());
                        deviceStatusService.save(deviceStatusMap.get(id));
                    }
                }else{
                    //首条数据同时入库，入缓存
                    //首先更新库中结束时间为空的数据
                    DeviceStatus deviceStatus = new DeviceStatus();
                    deviceStatus.setId(UUID.randomUUID().toString().replace("-", ""));
                    deviceStatus.setEquiId(id);
                    deviceStatus.setMStatus(deviceData.getMStatus());
                    deviceStatus.setStatusStartTime(deviceData.getEventTime());
                    deviceStatus.setCreatedTime(new Date());
                    deviceStatusMap.put(id,deviceStatus);
                    deviceStatusService.save(deviceStatus);
                }

            });
        }

        //实时数据入库
    }

    //定时存储设备实时参数历史数据
    @Scheduled(cron = "0/6 * * * * *")
    public void InsertHistData() throws Exception{
        //定时获取缓存中的数据存储至历史数据库中
        if(Callback.deviceIndexMap.size()>0){
            Callback.deviceIndexMap.forEach((id,deviceData) ->{
                if(id.length()>0 && deviceData.getCommStatus().equals("1")){
                    deviceData.setId(UUID.randomUUID().toString().replace("-", ""));
                    deviHistoryStatusService.save(deviceData);
                }
            });
        }
    }

}
