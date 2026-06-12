package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@TableName("TECHNOLOGYFILE")
public class TechnologyFile {
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    private String fileName;
    private String fileType;
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date fileDate;
    private String filePath;
    private String userName;
    private String fileSize;
    private String fjMainid;
    private String fileAaa;



}
