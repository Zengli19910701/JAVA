package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@TableName("PUT_STORAGE_LOG")
@AllArgsConstructor
@NoArgsConstructor
public class PutStorageLog {
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    private String laId;
    private String userName;
    private String singleNo;
    @JsonFormat(pattern ="yyyy-MM-dd")
    private Date createTime;
    private String errorContent;

    public PutStorageLog(String laId, String userName, String singleNo, Date createTime, String errorContent) {
        this.laId = laId;
        this.userName = userName;
        this.singleNo = singleNo;
        this.createTime = createTime;
        this.errorContent = errorContent;
    }

    public PutStorageLog(String laId, String userName, String singleNo, String errorContent) {
        this.laId = laId;
        this.userName = userName;
        this.singleNo = singleNo;
        this.errorContent = errorContent;
    }
}
