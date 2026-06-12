package com.example.demo.basic.model;

import com.example.demo.basic.entity.BasKniftoolsType;
import lombok.Data;

import java.util.Date;

@Data
public class BasKniftoolsTypeModel {
    /**
     * 主键
     */
    private String id;
    /**
     * 种类名称
     */
    private String name;
    /**
     * 父ID
     */
    private String parentId;
    /**
     * 分类树路径

     */
    private String sortPath;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;

    /**
     * 分类层级
     */
    private Integer flevel;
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

    public BasKniftoolsTypeModel(BasKniftoolsType basKniftoolsType) {
        this.id = basKniftoolsType.getMtCodice();
        this.name = basKniftoolsType.getMtName();
        this.parentId = basKniftoolsType.getParentMtCodice();
        this.sortPath = basKniftoolsType.getMtCodice();
        this.hideFlag = Integer.valueOf(basKniftoolsType.getDatastatus());
        this.createUserName = basKniftoolsType.getCreateUserName();
        this.createTime = basKniftoolsType.getCreateTime();
    }
}
