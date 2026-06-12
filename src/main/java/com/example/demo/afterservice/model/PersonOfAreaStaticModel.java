package com.example.demo.afterservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class PersonOfAreaStaticModel {
    private String remark;                //区域
    private String deptName;              //部门
    private String userName;              //姓名
    private String userNumber;            //工号
    private String serviceProject;        //服务工号
    private String area;                  //所在城市
    private Date finishDate;              //预计完工时间
    private Date lastRecord;              //最后填报时间
    /**
     * 日期范围
     */
    private String [] datelist;
}
