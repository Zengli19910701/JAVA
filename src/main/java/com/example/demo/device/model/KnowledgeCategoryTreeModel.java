package com.example.demo.device.model;

import com.example.demo.device.entity.KnowledgeCategory;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class KnowledgeCategoryTreeModel {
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
    private List<KnowledgeCategoryTreeModel> children = new ArrayList<>();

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
     * 排序路径
     */
    private String sortPath;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 创建人ID
     */

    public KnowledgeCategoryTreeModel(KnowledgeCategory knowledgeCategory) {
        this.name = knowledgeCategory.getSortPath() + " " + knowledgeCategory.getCategoryName();
        this.categoryName = knowledgeCategory.getCategoryName();
        this.id = knowledgeCategory.getId();
        this.parentId = knowledgeCategory.getParentId();
        this.sortPath = knowledgeCategory.getSortPath();
        this.hideFlag = knowledgeCategory.getHideFlag();
        this.remarks = knowledgeCategory.getRemarks();
    }

    public List<KnowledgeCategoryTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<KnowledgeCategoryTreeModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }
}
