package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("APS_BAS_DEVICETYPE")//设备分类信息表
public class ApsBasDeviceType {
    /**
     * 主键,分类编码
     */
    @Id
    @TableId(type = IdType.UUID)
    private String mtCodice;
    /**
     * 分类名称
     */
    private String mtName;
    /**
     * 上级分类编码
     */
    private String parentMtCodice;
    /**
     * 创建人ID
     */
    private String createUserId;
    /**
     * 创建人
     */
    private String createUserName;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 数据状态
     */
    private String datastatus;


}
