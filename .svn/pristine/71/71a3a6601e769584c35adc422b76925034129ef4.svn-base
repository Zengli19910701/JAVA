package com.example.demo.technology.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProductionSfTreeBomModel  implements Serializable {
    private static final long serialVersionUID = 1L;
    private boolean isLeaf;
    // 以下所有字段均与SysDepart相同

    public boolean isLeaf() {
        return isLeaf;
    }

    public void setLeaf(boolean leaf) {
        isLeaf = leaf;
    }








    private List<ProductionSfTreeBomModel > children = new ArrayList<>();

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public List<ProductionSfTreeBomModel> getChildren() {
        return children;
    }

    public void setChildren(List <ProductionSfTreeBomModel> children) {

        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int  getbattributeFlag() {
        return battributeFlag;
    }

    public void setBlsseIfmade(int battributeFlag) {
        this.battributeFlag = battributeFlag;
    }

    public String getPlanStartDate() {
        return planStartDate;
    }

    public void setPlanStartDate(String planStartDate) {
        this.planStartDate = planStartDate;
    }

    public String getPlanEndDate() {
        return planEndDate;
    }

    public void setPlanEndDate(String planEndDate) {
        this.planEndDate = planEndDate;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getLength() {
        return Length;
    }

    public void setLength(int Length) {
        this.Length = Length;
    }

    public int getWidth() {
        return Width;
    }

    public void setWidth(int  Width) {
        this. Width =  Width;
    }

    public int getHeight() {
        return Height;
    }

    public void setHeight(int Height) {
        this. Height =  Height;
    }

    public String getParentid() {
        return parentid;
    }
    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public ProductionSfTreeBomModel(ProductionSfBomModel productionBomModel) {
        this.Plates=productionBomModel.getPlates();
        this.Category=productionBomModel.getCategory();
        this.parentid=productionBomModel.getParentid();
        this.name=productionBomModel.getbName();
        this.id=    productionBomModel.getId();

        this.num=  productionBomModel.getNum();
        this.battributeFlag=productionBomModel.getbattributeFlag();
        this.planStartDate=productionBomModel.getStartTime();
        this.planEndDate=productionBomModel.getEndTime();
        this.priority=10;
        this. Length=500;
        this.Width= 500;
        this.Height=   500;



    }

    public ProductionSfTreeBomModel() { }
    private String parentid;
    private String name;
    private String id;
    private int num;
    private int battributeFlag;
    private String planStartDate;
    private String planEndDate;
    private int priority;
    private int Length;
    private int  Width;

    public String getPlates() {
        return Plates;
    }

    public void setPlates(String plates) {
        Plates = plates;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    private String Plates;
    private String Category;
    private int Height;

//
//    public ProductionSfTreeBomModel(ProductionSfTreeBomModel productionSfTreeBomModel) {
//
//        }
}