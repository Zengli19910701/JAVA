package com.example.demo.djgl.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class PartydayModel {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private long fileId;
    private String fileName;
    private String fileUrl;
    private String fileType;
    private String fileSize;
    private Date createTime;
    private String remark;
//    private String userName;
//    private String fjMainid;
//    private String fileAaa;
    private long year;
    private long month;
    private long fileParent;
}
