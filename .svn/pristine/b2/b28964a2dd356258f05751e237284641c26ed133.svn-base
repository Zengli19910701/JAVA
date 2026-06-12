package com.example.demo.device.model;


import com.example.demo.technology.model.BomMiddleModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DeviceDeptTreeModel {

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
    private Integer fisleaf;
    /**
     * 子节点数据
     */
    private List<DeviceDeptTreeModel> children = new ArrayList<>();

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


    public DeviceDeptTreeModel(BomMiddleModel bomMiddleModel) {
        this.fid = bomMiddleModel.getFid();
        this.fname = bomMiddleModel.getFname()+"("+bomMiddleModel.getFbomseq()+")";
        this.fparentid = bomMiddleModel.getFparentid();
        this.fbompath = bomMiddleModel.getFbompath();
        this.flevel = bomMiddleModel.getFlevel();
    }

    public DeviceDeptTreeModel(String fname) {
        this.fname = fname;
    }

    public DeviceDeptTreeModel() {

    }

    public List<DeviceDeptTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<DeviceDeptTreeModel> children) {
        if (children==null){
            this.fisleaf=1;
        }
        this.children = children;
    }
}
