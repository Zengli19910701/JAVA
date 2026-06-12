package com.example.demo.basic.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class BasCalendarStatusModel {
    /**
     * 选择年份
     */
    @Id
    @TableId(type = IdType.UUID)
    private String workday;

    /**休息日选项*/
    private String offday;
    /**自定义休息日*/
    private String[] workdayset;


}
