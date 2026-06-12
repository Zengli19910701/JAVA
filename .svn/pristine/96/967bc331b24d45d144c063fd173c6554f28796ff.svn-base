package com.example.demo.trainmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class TeacherModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private long teacherId;				//教师ID
    private String teacherNumber;		//教师编码
    private String teacherName;			//教师姓名
    private String techerCategory;			//教师类别
    private Long birthYear;							//出生年份，用于获取年龄
    private String gender;				//性别
    private String contactInfo;			//联系方式
    private String qualify;				//资质
    private String teacherMajor;		//教师专业
    private String lessonSubject;		//学科方向
    private Long userId;					//用户
}
