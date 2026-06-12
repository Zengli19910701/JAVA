package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("RDNH426FM")
public class RdNH426FM {
    //时间戳Unix类型
    private  String  ts;
    //COT1P高位报警：0/不报，1/报警,tagnum:13
    private  int  cot1phalarm;
    //COT1P高高位报警：0/不报，1/报警,tagnum:14
    private  int  cot1phhalarm;
    //COT2P高位报警：0/不报，1/报警,tagnum:15
    private  int  cot2phalarm;
    //COT2P高高位报警：0/不报，1/报警,tagnum:16
    private  int  cot2phhalarm;
    //COT3P高位报警：0/不报，1/报警,tagnum:17
    private  int  cot3phalarm;
    //COT3P高高位报警：0/不报，1/报警,tagnum:18
    private  int  cot3phhalarm;
    //COT4P高位报警：0/不报，1/报警,tagnum:19
    private  int  cot4phalarm;
    //COT4P高高位报警：0/不报，1/报警,tagnum:20
    private  int  cot4phhalarm;
    //COT5P高位报警：0/不报，1/报警,tagnum:21
    private  int  cot5phalarm;
    //COT5P高高位报警：0/不报，1/报警,tagnum:22
    private  int  cot5phhalarm;
    //SLOPP高位报警：0/不报，1/报警,tagnum:23
    private  int  slopphalarm;
    //SLOPP高高位报警：0/不报，1/报警,tagnum:24
    private  int  slopphhalarm;
    //COT1S高位报警：0/不报，1/报警,tagnum:25
    private  int  cot1shalarm;
    //COT1S高高位报警：0/不报，1/报警,tagnum:26
    private  int  cot1shhalarm;
    //COT2S高位报警：0/不报，1/报警,tagnum:27
    private  int  cot2shalarm;
    //COT2S高高位报警：0/不报，1/报警,tagnum:28
    private  int  cot2shhalarm;
    //COT3S高位报警：0/不报，1/报警,tagnum:29
    private  int  cot3shalarm;
    //COT3S高高位报警：0/不报，1/报警,tagnum:30
    private  int  cot3shhalarm;
    //COT4S高位报警：0/不报，1/报警,tagnum:31
    private  int  cot4shalarm;
    //COT4S高高位报警：0/不报，1/报警,tagnum:32
    private  int  cot4shhalarm;
    //COT5S高位报警：0/不报，1/报警,tagnum:33
    private  int  cot5shalarm;
    //COT5S高高位报警：0/不报，1/报警,tagnum:34
    private  int  cot5shhalarm;
    //SLOPS高位报警：0/不报，1/报警,tagnum:35
    private  int  slopshalarm;
    //SLOPS高高位报警：0/不报，1/报警,tagnum:36
    private  int  slopshhalarm;
}
