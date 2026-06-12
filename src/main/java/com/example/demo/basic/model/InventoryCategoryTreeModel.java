package com.example.demo.basic.model;

import com.example.demo.basic.entity.BasInventoryCategory;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class InventoryCategoryTreeModel {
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
    private List<InventoryCategoryTreeModel> children = new ArrayList<>();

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

    public InventoryCategoryTreeModel(BasInventoryCategory basInventoryCategory) {
        this.id = basInventoryCategory.getId();
        this.name = basInventoryCategory.getSortPath()+" "+basInventoryCategory.getCategoryName();
        this.categoryName = basInventoryCategory.getCategoryName();
        this.parentId = basInventoryCategory.getParentId();
        this.sortPath = basInventoryCategory.getSortPath();
        this.hideFlag = basInventoryCategory.getHideFlag();
        this.categoryLevel = basInventoryCategory.getCategoryLevel();
        this.createUserId = basInventoryCategory.getCreateUserId();
        this.createUserName = basInventoryCategory.getCreateUserName();
        this.createTime = basInventoryCategory.getCreateTime();

    }

    public List<InventoryCategoryTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<InventoryCategoryTreeModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }
}
