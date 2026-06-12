package com.example.demo.basic.model;

import com.example.demo.basic.entity.BasMaterialGroup;
import lombok.Data;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class BasMaterialGroupModel {
    /**
     * 显示的数据名字
     * */
    private String name;
    /**
     * 是否根节点
     * */
    private boolean isLeaf;
    /**
     * 子节点数据
     */
    private List<BasMaterialGroupModel> children = new ArrayList<>();

    /**
     * 主键
     */
    private String id;
    /**
     * 种类名称
     */
    private String categoryName;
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
     * 备注
     */
    private String remark;
    /**
     * 分类层级
     */
    private Integer categoryLevel;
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

    public BasMaterialGroupModel(BasMaterialGroup basMaterialGroup) {
        this.id = basMaterialGroup.getFid();
        this.name = basMaterialGroup.getFnumber()+" "+basMaterialGroup.getFnameL2();
        this.categoryName = basMaterialGroup.getFnameL2();
        this.parentId = basMaterialGroup.getFparentid();
        this.sortPath = basMaterialGroup.getFlongnumber().substring(basMaterialGroup.getFlongnumber().lastIndexOf("!")<0?0:basMaterialGroup.getFlongnumber().lastIndexOf("!")+1);
        this.hideFlag = basMaterialGroup.getFdeletedstatus();
        this.categoryLevel = basMaterialGroup.getFlevel();
        this.createUserId = basMaterialGroup.getFcreatorid();
        this.createTime = basMaterialGroup.getFcreatetime();
        this.isLeaf= basMaterialGroup.getFisleaf() == 1;

    }

    public List<BasMaterialGroupModel> getChildren() {
        return children;
    }

    public void setChildren(List<BasMaterialGroupModel> children) {
//        if (children==null){
//            this.isLeaf=true;
//        }
        this.children = children;
    }
}
