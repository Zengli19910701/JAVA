package com.example.demo.djgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_partyaffair.t_file")
public class Standardmanual {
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
}
