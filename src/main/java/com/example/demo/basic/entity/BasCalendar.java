package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("BAS_CALENDAR")
public class BasCalendar {
    /**
     * 主键，工作日历编号
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;


    /**选择年份*/
    private String year;

    /**节假日日期*/
    private String day;

    /**节假日状态*/
    private String state;

    /**所属组织*/
    private String organizationId;
    /**班次*/
    private String workstaff;
}
