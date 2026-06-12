package com.example.demo.cargoDataAnalysis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("RDNH421")
public class RdNH421 {
    //时间戳Unix类型
    private  String  ts;
    //SLOPP温度-中部
    private double tempdataslopp;
    //SLOPS温度-中部
    private double tempdataslops;
    //COT5S温度-中部
    private double tempdatacot5s;
    //COT5P温度-中部
    private double tempdatacot5p;
    //COT4S温度-中部
    private double tempdatacot4s;
    //COT4P温度-中部
    private double tempdatacot4p;
    //COT3S温度-中部
    private double tempdatacot3s;
    //COT3P温度-中部
    private double tempdatacot3p;
    //COT2S温度-中部
    private double tempdatacot2s;
    //COT2P温度-中部
    private double tempdatacot2p;
    //COT1S温度-中部
    private double tempdatacot1s;
    //COT1P温度-中部
    private double tempdatacot1p;
    //SLOPP温度-底部
    private double tempdatasloppd;
    //SLOPS温度-底部
    private double tempdataslopsd;
    //COT5S温度-底部
    private double tempdatacot5sd;
    //COT5P温度-底部
    private double tempdatacot5pd;
    //COT4S温度-底部
    private double tempdatacot4sd;
    //COT4P温度-底部
    private double tempdatacot4pd;
    //COT3S温度-底部
    private double tempdatacot3sd;
    //COT3P温度-底部
    private double tempdatacot3pd;
    //COT2S温度-底部
    private double tempdatacot2sd;
    //COT2P温度-底部
    private double tempdatacot2pd;
    //COT1S温度-底部
    private double tempdatacot1sd;
    //COT1P温度-底部
    private double tempdatacot1pd;
    //SLOPP高高位报警：0/正常，1/报警
    private int gaogaoweisotp;
    //SLOPS高高位报警：0/正常，1/报警
    private int gaogaoweisots;
    //COT5S高高位报警：0/正常，1/报警
    private int gaogaoweis5;
    //COT5P高高位报警：0/正常，1/报警
    private int gaogaoweip5;
    //COT4S高高位报警：0/正常，1/报警
    private int gaogaoweis4;
    //COT4P高高位报警：0/正常，1/报警
    private int gaogaoweip4;
    //COT3S高高位报警：0/正常，1/报警
    private int gaogaoweis3;
    //COT3P高高位报警：0/正常，1/报警
    private int gaogaoweip3;
    //COT2S高高位报警：0/正常，1/报警
    private int gaogaoweis2;
    //COT2P高高位报警：0/正常，1/报警
    private int gaogaoweip2;
    //COT1S高高位报警：0/正常，1/报警
    private int gaogaoweis1;
    //COT1P高高位报警：0/正常，1/报警
    private int gaogaoweip1;
    //SLOPP高位报警：0/正常，1/报警
    private int gaoweisotp;
    //SLOPS高位报警：0/正常，1/报警
    private int gaoweisots;
    //COT5S高位报警：0/正常，1/报警
    private int gaoweis5;
    //COT5P高位报警：0/正常，1/报警
    private int gaoweip5;
    //COT4S高位报警：0/正常，1/报警
    private int gaoweis4;
    //COT4P高位报警：0/正常，1/报警
    private int gaoweip4;
    //COT3S高位报警：0/正常，1/报警
    private int gaoweis3;
    //COT3P高位报警：0/正常，1/报警
    private int gaoweip3;
    //COT2S高位报警：0/正常，1/报警
    private int gaoweis2;
    //COT2P高位报警：0/正常，1/报警
    private int gaoweip2;
    //COT1S高位报警：0/正常，1/报警
    private int gaoweis1;
    //COT1P高位报警：0/正常，1/报警
    private int gaoweip1;
    //SLOPP液位
    private double leveldataslopp;
    //SLOPS液位
    private double leveldataslops;
    //COT5S液位
    private double leveldatacot5s;
    //COT5P液位
    private double leveldatacot5p;
    //COT4S液位
    private double leveldatacot4s;
    //COT4P液位
    private double leveldatacot4p;
    //COT3S液位
    private double leveldatacot3s;
    //COT3P液位
    private double leveldatacot3p;
    //COT2S液位
    private double leveldatacot2s;
    //COT2P液位
    private double leveldatacot2p;
    //COT1S液位
    private double leveldatacot1s;
    //COT1P液位
    private double leveldatacot1p;
    //SLOPP压力
    private double pressureddatasotp;
    //SLOPS压力
    private double pressureddatasots;
    //COT5P压力
    private double pressureddatacot5p;
    //COT4P压力
    private double pressureddatacot4p;
    //COT3P压力
    private double pressureddatacot3p;
    //COT2P压力
    private double pressureddatacot2p;
    //COT1P压力
    private double pressureddatacot1p;
    //COT5S压力
    private double pressureddatacot5s;
    //COT4S压力
    private double pressureddatacot4s;
    //COT3S压力
    private double pressureddatacot3s;
    //COT2S压力
    private double pressureddatacot2s;
    //COT1S压力
    private double pressureddatacot1s;
}
