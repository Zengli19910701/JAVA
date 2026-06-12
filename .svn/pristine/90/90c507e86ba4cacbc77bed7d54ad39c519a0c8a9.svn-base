package com.example.demo.technology.model;


import lombok.Data;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class BomMiddleTreeModel {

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
    private List<BomMiddleTreeModel> children = new ArrayList<>();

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

    public BomMiddleTreeModel(BomMiddleModel bomMiddleModel) {
        this.fid = bomMiddleModel.getFid();
        this.fname = bomMiddleModel.getFname()+"("+bomMiddleModel.getFbomseq()+")";
        this.fparentid = bomMiddleModel.getFparentid();
        this.fbompath = bomMiddleModel.getFbompath();
        this.flevel = bomMiddleModel.getFlevel();
    }
    public BomMiddleTreeModel() {

    }

    public List<BomMiddleTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<BomMiddleTreeModel> children) {
        if (children==null){
            this.fisleaf=1;
        }
        this.children = children;
    }
}
