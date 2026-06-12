package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
@TableName("ST_STORAGEROOM")
public class StorageRoom {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 仓库编号
     */
    private String roomNo;
    /**
     * 仓库名称
     */
    private String roomName;
    /**
     * 仓库级别
     */
    private String roomRating;
    /**
     * 是否货位管理
     */
    private Integer isShelves;
    /**
     * 所属部门ID
     */
    private String depId;
    /**
     * 仓库负责人
     */
    private String directorId;
    /**
     * 库管员ID
     */
    private String storekeeperId;
    /**
     * 仓库地址
     */
    private String address;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 仓库属性
     */
    private String attribute;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 创建人ID
     */
    private String createUserId;
    /**
     * 创建人
     */
    private String createUserName;
    /**
     * 编制时间
     */
    private String createTime;
    /**
     * 隐藏标识
     */
    private String hideFlag;
    /**
     * 所属部门名称
     */
    private String depName;
    /**
     * 仓库负责人名
     */
    private String directorName;
    /**
     * 库管员姓名
     */
    private String storekeeperName;
}

