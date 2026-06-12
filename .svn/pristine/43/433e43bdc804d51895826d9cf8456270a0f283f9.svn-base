package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("st_location_file")
public class LocationFile {

    @Id
    @TableId(type = IdType.UUID)
    private String id;

    private String locationNo;

    private String locationName;

    private String remarks;

    private String rgeName;

    @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd ")
    private Date rgeDate;

    private String stStorageId;

}
