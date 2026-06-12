package com.example.demo.aps.model;


import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ApsManuOrderTreeModel {

    /**
     * 主键
     */
    private String fid;
    /**
     * 显示的数据名字
     * */
    private String fname;
    /**
     * 是否根节点
     * */
//    private Integer fisleaf;
    /**
     * 子节点数据
     */
    private List<ApsManuOrderTreeModel> children = new ArrayList<>();

    /**
     * 父ID
     */
    private String fparentid;
    /**
     * 分类树路径
     */
    private String fbompath;

    /**
     * 分类层级
     */
    private Integer flevel;
    public ApsManuOrderTreeModel(ApsManuOrderModel apsManuOrderModel) {
        this.fid = apsManuOrderModel.getOlId();
        this.fname = apsManuOrderModel.getArdesart()+"("+apsManuOrderModel.getBomorder()+")";
//        this.fparentid = apsManuOrderModel.getFparentid();
        this.fbompath = apsManuOrderModel.getBomorder();
//        this.flevel = apsManuOrderModel.getFlevel();
    }
    public ApsManuOrderTreeModel() {

    }

    public List<ApsManuOrderTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<ApsManuOrderTreeModel> children) {
//        if (children==null){
//            this.fisleaf=1;
//        }
        this.children = children;
    }
}
