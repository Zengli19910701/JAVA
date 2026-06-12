package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_trainmanage.course_lzw_ref")
public class CourseLzwRef {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private int id;
    private String workNumber;
    private String courseNumber;
    private boolean completeStudy;
    private int studyMinuteTime;
}
