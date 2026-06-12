package com.example.demo.cargoDataAnalysis.util;

import com.example.demo.cargoDataAnalysis.entity.CargoAlarmInfo;
import com.example.demo.cargoDataAnalysis.service.CargoCurrentStatusService;
import com.example.demo.cargoDataAnalysis.service.CargoHistoryStatusService;
import com.example.demo.cargoDataAnalysis.service.CargoModelInfoService;
import com.example.demo.cargoDataAnalysis.service.CargoStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;
import java.util.*;

@Component
public class CargoDateDeal {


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
    public static Map<String, CargoAlarmInfo> cargoStatusMap = new HashMap<String, CargoAlarmInfo>();
    SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMdd");

    @Autowired
    CargoModelInfoService cargoModelInfoService;

    @Autowired
    CargoCurrentStatusService cargoCurrentStatusService;

    @Autowired
    CargoHistoryStatusService cargoHistoryStatusService;

    @Autowired
    CargoStatusService cargoStatusService;


    @Scheduled(cron = "0/4 * * * * *")
    public void updateStatus() throws Exception {


        //cargoStatusService.listAll("DEV_ID");

    }

    //缓存设备状态参数

//    @Scheduled(cron = "0/4 * * * * *")
//    public void updateStatus() throws Exception{
//        //定时获取缓存中的数据更新到数据库中
//        //遍历集合更新设备参数
//        CargoIndexModel cargoIndexModel = new CargoIndexModel();
////        CargoStatusModel cargoStatus = new CargoStatusModel();
//
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        calendar.set(Calendar.HOUR_OF_DAY, 24);
//        calendar.set(Calendar.MINUTE, 0);
//        calendar.set(Calendar.SECOND, 0);
//        Date stime = calendar.getTime();
//        if(Callback.cargoIndexMap.size()>0){
//            Callback.cargoIndexMap.forEach((id,deviceData) ->{
//                if(id.length()>0 && cargoData.getCommStatus().equals("1")){
//                    cargoCurrentStatusService.updateCargoCurrentStatus(cargoData);
//                }
//                if(cargoStatusMap.containsKey(id)){
//                    //状态发生变化则入库
//                    if(cargoStatusMap.get(id).getMStatus() != cargoData.getMStatus()){
//
//                        //更新数据库状态结束时间
//                        //判断结束时间是否跨天
//                        if(fmt.format(cargoStatusMap.get(id).getStatusStartTime()).equals(fmt.format(cargoData.getEventTime()))){
//
//                            cargoStatusMap.get(id).setStatusEndTime(cargoData.getEventTime());
//                            cargoStatusService.updateCargoStatus(cargoStatusMap.get(id));
//
//                        }else{
//                            cargoStatusMap.get(id).setStatusEndTime(stime);
//                            cargoStatusService.updateCargoStatus(cargoStatusMap.get(id));
//                            cargoStatusMap.get(id).setStatusStartTime(stime);
//                            cargoStatusMap.get(id).setStatusEndTime(cargoData.getEventTime());
//                            cargoStatusMap.get(id).setId(UUID.randomUUID().toString().replace("-", ""));
//                            cargoStatusMap.get(id).setCreatedTime(new Date());
//                            cargoStatusService.save(cargoStatusMap.get(id));
//                        }
//
//                        //更新缓存数据
//                        cargoStatusMap.get(id).setMStatus(cargoData.getMStatus());
//                        cargoStatusMap.get(id).setStatusStartTime(cargoData.getEventTime());
//                        cargoStatusMap.get(id).setStatusEndTime(null);
//                        //新增状态数据
//                        cargoStatusMap.get(id).setId(UUID.randomUUID().toString().replace("-", ""));
//                        cargoStatusMap.get(id).setCreatedTime(new Date());
//                        cargoStatusService.save(cargoStatusMap.get(id));
//                    }
//                }else{
//                    //首条数据同时入库，入缓存
//                    //首先更新库中结束时间为空的数据
//                    CargoAlarmInfo cargoStatus = new CargoAlarmInfo();
//                    cargoStatus.setId(UUID.randomUUID().toString().replace("-", ""));
//                    cargoStatus.setEquiId(id);
//                    cargoStatus.setMStatus(cargoData.getMStatus());
//                    cargoStatus.setStatusStartTime(cargoData.getEventTime());
//                    cargoStatus.setCreatedTime(new Date());
//                    cargoStatusMap.put(id,cargoStatus);
//                    cargoStatusService.save(cargoStatus);
//                }
//
//            });
//        }
//
//        //实时数据入库
//    }
//
//    //定时存储设备实时参数历史数据
//    @Scheduled(cron = "0/6 * * * * *")
//    public void InsertHistData() throws Exception{
//        //定时获取缓存中的数据存储至历史数据库中
//        if(Callback.cargoIndexMap.size()>0){
//            Callback.cargoIndexMap.forEach((id,cargoData) ->{
//                if(id.length()>0 && cargoData.getCommStatus().equals("1")){
//                    cargoData.setId(UUID.randomUUID().toString().replace("-", ""));
//                    cargoHistoryStatusService.save(cargoData);
//                }
//            });
//        }
//    }

}
