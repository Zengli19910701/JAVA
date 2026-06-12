package com.example.demo;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SzfADemoApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("123");
    }

    private String getValue(JSONObject obj,String key){
        if(obj.containsKey(key)){
            return obj.get(key).toString();
        }else{
            return  "";
        }
    }

    @Test
    public void getMqttData() {
        String Message = "{\"body\": \n" +
                "{\"things\": \n" +
                "[\n" +
                "{\"id\": \"GunChiji\", \"items\": [{\"properties\": {\"WCS_AXIS_X_2\": -900.04, \"WCS_AXIS_X\": -900.04, \"ACT_SPEED2\": 0.0, \"CMD_SPEED\": 150.0, \"ACT_SPEED3\": 0.0, \"AA_CUR\": 0.0, \"ALARM_NUMBER\": 0, \"DEVICE_MODE\": 2, \"RUN_STATUS\": 2, \"ACT_SPEED\": 0.0, \"DRIVER_LOAD\": 0.0, \"ACT_FEEDRATE\": 1400.0, \"PROG_NAME\": \"_N\", \"CYCLE_TIME\": 0.0}, \"qBad\": [], \"ts\": 1678428574000}], \"thingType\": \"Device\"}, \n" +
                "{\"id\": \"ZuanChuang\", \"items\": [{\"properties\": {\"ACT_SPEED2\": 0.0, \"CMD_SPEED\": 0.0, \"AA_CUR\": 0.0, \"ALARM_NUMBER\": 0, \"DEVICE_MODE\": 0, \"RUN_STATUS\": 0, \"ACT_SPEED\": 0.0, \"DRIVER_LOAD\": 0.0, \"ACT_FEEDRATE\": 0.0, \"PROG_NAME\": \"\", \"CYCLE_TIME\": 0.0}, \"qBad\": [], \"ts\": 1678428574000}], \"thingType\": \"Device\"}, \n" +
                "{\"id\": \"LiChe16M_2\", \"items\": [{\"properties\": {\"RUN_STATUS_2\": 0, \"AA_TORQUE\": 0.0, \"CMD_SPEED\": 0.0, \"ACT_SPEED3\": 0.0, \"ACT_SPEED2\": 0.0, \"ACT_FEEDRATE2\": 0.0, \"AA_CUR\": 0.0, \"ALARM_NUMBER\": 0, \"DEVICE_MODE\": 0, \"RUN_STATUS\": 0, \"ACT_SPEED\": 0.0, \"DRIVER_LOAD\": 1.15, \"ACT_FEEDRATE\": 0.0, \"PROG_NAME\": \"_N\", \"CYCLE_TIME\": 0.0}, \"qBad\": [], \"ts\": 1678428574000}], \"thingType\": \"Device\"}, \n" +
                "{\"id\": \"LiChe10M_2\", \"items\": [{\"properties\": {\"CMD_SPEED\": 0.0, \"AA_CUR\": 0.0, \"ALARM_NUMBER\": 0, \"DEVICE_MODE\": 0, \"RUN_STATUS\": 0, \"ACT_SPEED\": 0.0, \"DRIVER_LOAD\": 0.0, \"ACT_FEEDRATE\": 0.0, \"PROG_NAME\": \"_N\", \"CYCLE_TIME\": 445.81}, \"qBad\": [], \"ts\": 1678428574000}], \"thingType\": \"Device\"}, \n" +
                "{\"id\": \"LiChe10M_1\", \"items\": [{\"properties\": {\"CMD_SPEED\": 0.0, \"AA_CUR\": 0.0, \"ALARM_NUMBER\": 0, \"DEVICE_MODE\": 0, \"RUN_STATUS\": 0, \"ACT_SPEED\": 0.0, \"DRIVER_LOAD\": 0.0, \"ACT_FEEDRATE\": 0.0, \"PROG_NAME\": \"_N\", \"CYCLE_TIME\": 745.58}, \"qBad\": [], \"ts\": 1678428574000}], \"thingType\": \"Device\"}, \n" +
                "{\"id\": \"LiChe16M_1\", \"items\": [{\"properties\": {\"RUN_STATUS_3\": 1, \"CMD_SPEED\": 0.0, \"ACT_SPEED3\": 0.0, \"RUN_STATUS_2\": 0, \"ACT_FEEDRATE2\": 0.0, \"ACT_SPEED2\": 0.0, \"AA_CUR\": 0.0, \"ALARM_NUMBER\": 0, \"DEVICE_MODE\": 0, \"RUN_STATUS\": 0, \"ACT_SPEED\": 0.0, \"DRIVER_LOAD\": 0.02, \"ACT_FEEDRATE\": 0.0, \"PROG_NAME\": \"_N\", \"CYCLE_TIME\": 0.0}, \"qBad\": [], \"ts\": 1678428574000}], \"thingType\": \"Device\"}\n" +
                "]\n" +
                "}\n" +
                "}";

        JSONObject jsonObject = (JSONObject) JSONObject.toJSON(JSON.parse(Message));
        JSONObject body = (JSONObject) JSONObject.toJSON(jsonObject.get("body"));
        Object things = body.get("things");
        JSONArray objects = JSONArray.parseArray(things.toString());
        String wcs_axis_x_2 = "";
        String wcs_axis_x = "";
        String act_speed2 = "";
        String cmd_speed = "";
        String act_speed3 = "";
        String aa_cur = "";
        String alarm_number = "";
        String device_mode = "";
        String run_status = "";
        String act_speed = "";
        String driver_load = "";
        String act_feedrate = "";
        String prog_name = "";
        String cycle_time = "";
        for(int i = 0;i <=  objects.size()-1;i++){
            Object o = objects.get(i);
            JSONObject data = (JSONObject) JSONObject.toJSON(o);
            String id = data.get("id").toString();
            Object items1 = data.get("items");
            JSONArray items = JSONArray.parseArray(items1.toString());
            if(items.size()>0){
                Object o1 = items.get(0);
                JSONObject machineData = (JSONObject) JSONObject.toJSON(o1);
                JSONObject properties = (JSONObject) JSONObject.toJSON(machineData.get("properties"));

                wcs_axis_x_2 = getValue(properties,"WCS_AXIS_X_2");
                wcs_axis_x = getValue(properties,"WCS_AXIS_X");
                act_speed2 = getValue(properties,"ACT_SPEED2");
                cmd_speed = getValue(properties,"CMD_SPEED");
                act_speed3 = getValue(properties,"ACT_SPEED3");
                aa_cur = getValue(properties,"AA_CUR");
                alarm_number = getValue(properties,"ALARM_NUMBER");
                device_mode = getValue(properties,"DEVICE_MODE");
                run_status = getValue(properties,"RUN_STATUS");
                act_speed = getValue(properties,"ACT_SPEED");
                driver_load = getValue(properties,"DRIVER_LOAD");
                act_feedrate = getValue(properties,"ACT_FEEDRATE");
                prog_name = getValue(properties,"PROG_NAME");
                cycle_time = getValue(properties,"CYCLE_TIME");

            }

            System.out.println("设备名称:"+id+"wcs_axis_x_2:"+wcs_axis_x_2
                    +"wcs_axis_x:"+wcs_axis_x
                    +"act_speed2:"+act_speed2
                    +"cmd_speed:"+cmd_speed
                    +"act_speed3:"+act_speed3
                    +"aa_cur:"+aa_cur
                    +"alarm_number:"+alarm_number
                    +"device_mode:"+device_mode
                    +"run_status:"+run_status
                    +"act_speed:"+act_speed
                    +"driver_load:"+driver_load
                    +"act_feedrate:"+act_feedrate
                    +"prog_name:"+prog_name
                    +"cycle_time:"+cycle_time);

        }

    }

}
