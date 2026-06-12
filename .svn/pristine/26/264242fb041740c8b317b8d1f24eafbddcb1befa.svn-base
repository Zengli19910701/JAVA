package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class EmptyLocationModel {

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String ID;

    /**
     * 货位编码
     */
    private String cPosCode;

    /**
     * 货位名称
     */
    private String cPosName;

    /**
     * 仓库编码
     */
    private String cWhCode;

}
