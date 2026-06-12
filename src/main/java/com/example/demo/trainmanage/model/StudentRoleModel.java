package com.example.demo.trainmanage.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class StudentRoleModel {
    private long trainroleId;				//培训角色id
    private long userId;				//培训人员id
}
