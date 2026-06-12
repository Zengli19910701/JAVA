package com.example.demo.trainmanage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_trainmanage.course_lzw")
public class CourseLzw {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String generateid;

    private String courseNumber;
    private String courseType;
    private String studyType;
    private String courseRank;
    private String whetherExamination;
    private String courseName;
    private String teacherName;
    private String teacherId;
    private String courseCredit;
    private boolean requireComment;
    private String expiredDate;
    private boolean requireExamination;
    private String seletedStudentRoleIdArr;
    private String courseCategory;
}
