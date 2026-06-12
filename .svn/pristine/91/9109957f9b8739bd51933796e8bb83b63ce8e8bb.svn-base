package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("WIP_TASK_END_USER")
public class WipTaskEndUser {
    private static final long serialVersionUID=1L;

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;

    private String taskId;

    private String taskEndId;

    private String userId;

    @TableField(exist = false)
    private String userName;

    private Float workHour;

    public WipTaskEndUser(){}

    public WipTaskEndUser(String id, String taskId, String taskEndId, String userId){
        this.id=id;
        this.taskId=taskId;
        this.taskEndId=taskEndId;
        this.userId=userId;
    }
}
