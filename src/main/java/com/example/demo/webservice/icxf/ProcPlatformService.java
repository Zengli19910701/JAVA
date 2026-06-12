package com.example.demo.webservice.icxf;

public interface ProcPlatformService
{
    //获取PDM 在制品信息
    String SelectProcess(String rcCocodice,String rcArcodice);

    //获取PDM 工艺变更（卡片、记录表）
    String SetRountUpdate(String val);

    //获取PDM 工步检验工装信息确认
    String RemindMESJY(String val);

    //获取PDM工步数据
     String getLacodseq(String rcCocodice, String arCodice, String laCodseq, String SNODEID);

    //获取检验数据
     String getCheckInfo(String rcCocodice, String arCodice, String laCodseq, String SNODEID);

    //获取检验数据
     String getProcessFrockData(String rcCocodice, String arCodice, String laCodseq, String SNODEID);
}
