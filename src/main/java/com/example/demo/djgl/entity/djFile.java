package com.example.demo.djgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@TableName("spring_base.t_file")
public class djFile {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    private String fileName;
    private String fileType;
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT")
    private Date fileDate;
    private String filePath;
    private String userName;
    private String fileSize;
    private String fjMainid;
    private String fileAaa;
}
