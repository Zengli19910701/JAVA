package com.example.demo.station.model;

import lombok.Data;
import java.util.Date;

@Data
public class WsWorkChangeFGModel {
    private String gl_id;
    //设备记录交接表ID 关联WS_DEVCHANGE
    private String gf_id;
    //下班一副岗
    private String di_matrico_join;
    //创建时间
    private Date time_create;
}
