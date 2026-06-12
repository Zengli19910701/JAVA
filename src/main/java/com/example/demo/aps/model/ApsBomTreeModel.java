package com.example.demo.aps.model;


import com.example.demo.aps.model.ApsBomModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ApsBomTreeModel {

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
    private List<ApsBomTreeModel> children = new ArrayList<>();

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

//    /**
//     * 创建人ID
//     */
//    private String createUserId;
//    /**
//     * 创建人
//     */
//    private String createUserName;
//    /**
//     * 创建时间
//     */
//    private Date createTime;

    public ApsBomTreeModel(ApsBomModel apsBomModel) {
        this.fid = apsBomModel.getFid();
        this.fname = apsBomModel.getFname()+"("+apsBomModel.getFbomseq()+")";
        this.fparentid = apsBomModel.getFparentid();
        this.fbompath = apsBomModel.getFbompath();
        this.flevel = apsBomModel.getFlevel();
    }
    public ApsBomTreeModel() {

    }

    public List<ApsBomTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<ApsBomTreeModel> children) {
        if (children==null){
            this.fisleaf=1;
        }
        this.children = children;
    }
}
