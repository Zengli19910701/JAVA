package com.example.demo.equipmentmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class xtjsModel {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long id;
    private Long faultId;        //故障id
    private String recordThisTime;        //记载时间
    private String userName;        //用户姓名
    private String userNumber;        //用户工号
    private String workingHours;        //工时
    private String thisPeriodEndTime;        //结束时间

    private Long workstationId;         //工作站编号
    private String workstationName;         //工作站名称

    private String search;        //搜索条件
    private String[] datelist;        //日期范围
}
