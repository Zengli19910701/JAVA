package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("RDNH426YWA")
public class RdNH426YWA {
    //时间戳Unix类型
    private  String  ts;
    //1P货舱液位高度,tagnum:2
    private  double  cot1pinnage;
    //1P货舱压力,tagnum:3
    private  double  cot1ppressure;
    //1P平均温度（根据液位情况取值计算）,tagnum:8
    private  double  cot1paveragetemp;
    //1S货舱液位高度,tagnum:12
    private  double  cot1sinnage;
    //1S货舱压力,tagnum:13
    private  double  cot1spressure;
    //1S平均温度（根据液位情况取值计算）,tagnum:18
    private  double  cot1saveragetemp;
    //2P货舱液位高度,tagnum:22
    private  double  cot2pinnage;
    //2P货舱压力,tagnum:23
    private  double  cot2ppressure;
    //2P平均温度（根据液位情况取值计算）,tagnum:28
    private  double  cot2paveragetemp;
    //2S货舱液位高度,tagnum:32
    private  double  cot2sinnage;
    //2S货舱压力,tagnum:33
    private  double  cot2spressure;
    //2S平均温度（根据液位情况取值计算）,tagnum:38
    private  double  cot2saveragetemp;
    //3P货舱液位高度,tagnum:42
    private  double  cot3pinnage;
    //3P货舱压力,tagnum:43
    private  double  cot3ppressure;
    //3P平均温度（根据液位情况取值计算）,tagnum:48
    private  double  cot3paveragetemp;
    //3S货舱液位高度,tagnum:52
    private  double  cot3sinnage;
    //3S货舱压力,tagnum:53
    private  double  cot3spressure;
    //3S平均温度（根据液位情况取值计算）,tagnum:58
    private  double  cot3saveragetemp;
    //4P货舱液位高度,tagnum:62
    private  double  cot4pinnage;
    //4P货舱压力,tagnum:63
    private  double  cot4ppressure;
    //4P平均温度（根据液位情况取值计算）,tagnum:68
    private  double  cot4paveragetemp;
    //4S货舱液位高度,tagnum:72
    private  double  cot4sinnage;
    //4S货舱压力,tagnum:73
    private  double  cot4spressure;
    //4S平均温度（根据液位情况取值计算）,tagnum:78
    private  double  cot4saveragetemp;
    //5P货舱液位高度,tagnum:82
    private  double  cot5pinnage;
    //5P货舱压力,tagnum:83
    private  double  cot5ppressure;
    //5P平均温度（根据液位情况取值计算）,tagnum:88
    private  double  cot5paveragetemp;
    //5S货舱液位高度,tagnum:92
    private  double  cot5sinnage;
    //5S货舱压力,tagnum:93
    private  double  cot5spressure;
    //5S平均温度（根据液位情况取值计算）,tagnum:98
    private  double  cot5saveragetemp;
    //SLOPP货舱液位高度,tagnum:102
    private  double  sloppinnage;
    //SLOPP货舱压力,tagnum:103
    private  double  slopppressure;
    //SLOPP平均温度（根据液位情况取值计算）,tagnum:108
    private  double  sloppaveragetemp;
    //SLOPS货舱液位高度,tagnum:112
    private  double  slopsinnage;
    //SLOPS货舱压力,tagnum:113
    private  double  slopspressure;
    //SLOPS平均温度（根据液位情况取值计算）,tagnum:118
    private  double  slopsaveragetemp;
    //压载泵1进口压力,tagnum:121
    private  double  no1yzbinp;
    //压载泵1出口压力,tagnum:123
    private  double  no1yzboutp;
    //压载泵2进口压力,tagnum:125
    private  double  no2yzbinp;
    //压载泵2出口压力,tagnum:127
    private  double  no2yzboutp;
    //洗舱泵1进口压力,tagnum:129
    private  double  no1xcbinp;
    //洗舱泵1出口压力,tagnum:131
    private  double  no1xcboutp;
    //洗舱泵2进口压力,tagnum:133
    private  double  no2xcbinp;
    //洗舱泵2出口压力,tagnum:135
    private  double  no2xcboutp;
    //BW1P压载舱液位,tagnum:184
    private  double  no1wbtplevel;
    //BW2P压载舱液位,tagnum:188
    private  double  no2wbtplevel;
    //BW3P压载舱液位,tagnum:192
    private  double  no3wbtplevel;
    //BW4P压载舱液位,tagnum:196
    private  double  no4wbtplevel;
    //BW5P压载舱液位,tagnum:200
    private  double  no5wbtplevel;
    //BW1S压载舱液位,tagnum:204
    private  double  no1wbtslevel;
    //BW2S压载舱液位,tagnum:208
    private  double  no2wbtslevel;
    //BW3S压载舱液位,tagnum:212
    private  double  no3wbtslevel;
    //BW4S压载舱液位,tagnum:216
    private  double  no4wbtslevel;
    //BW5S压载舱液位,tagnum:220
    private  double  no5wbtslevel;
}
