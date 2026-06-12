package com.example.demo.afterservice.model;

import lombok.Data;

@Data
public class PlantypeModel {
    private int jd;                            //服务类型为6的数量
    private int jb;                            //服务类型为4的数量
    private int jz;                            //服务类型为1的数量
    private int md;                            //服务类型为5的数量
    private int mb;                            //服务类型为3的数量
    private int mz;                            //服务类型为2的数量
    private int qt;                            //服务类型为7的数量
    private int zs;                            //记录总数
    /**
     * 日期范围
     */
    private String [] datelist;
}
