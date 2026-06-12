package com.example.demo.technology.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class BOMTreeModel {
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
    private List<BOMTreeModel> children = new ArrayList<>();

    /**
     * 主键
     */
    private String id;
    /**
     * 存货ID
     */
    private String inventoryId;
    /**
     * 父ID
     */
    private String parentId;
    /**
     * 排序号
     */
    private String sequence;
    /**
     * 隐藏标识
     */
    private String hideFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 数量（用量）
     */
    private Float num;
    /**
     * 单位
     */
    private String mainUnit;
    /**
     * 系列（标记同一个BOM的节点）
     */
    private String versionId;

    //存货编号
    private String inventoryNo;
    //存货名称
    private String inventoryName;
    //存货规格
    private String specifications;
    //是否自制
    private Integer isSelfmade;
    //父节点存货编码
    private String parentInventoryNo;
    //父节点存货名称
    private String parentInventoryName;
    //父节点编码+名称
    private String parentName;

    public BOMTreeModel(BOMModel bomModel) {
        this.name = bomModel.getInventoryNo()+" "+bomModel.getInventoryName();
        this.id = bomModel.getId();
        this.parentId = bomModel.getParentId();
        this.num = bomModel.getNum();
        this.mainUnit = bomModel.getMainUnit();
        this.inventoryNo = bomModel.getInventoryNo();
        this.inventoryName = bomModel.getInventoryName();
        this.specifications = bomModel.getSpecifications();
        this.isSelfmade = bomModel.getIsSelfMade();
        this.versionId = bomModel.getTecVersionId();
        this.parentName = bomModel.getParentInventoryNo()+" "+bomModel.getParentInventoryName();
    }

    public List<BOMTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<BOMTreeModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }
}
