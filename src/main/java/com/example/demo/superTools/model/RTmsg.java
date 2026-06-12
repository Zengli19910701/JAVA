package com.example.demo.superTools.model;

import lombok.Data;

import java.util.List;

@Data
public class RTmsg
{
    //设备Id
    public static String id;
    //是否在线
    public static boolean online;
    //点位值
    public static List<Devdata> data;
    //时间戳Unix秒
    public static long ts;
}