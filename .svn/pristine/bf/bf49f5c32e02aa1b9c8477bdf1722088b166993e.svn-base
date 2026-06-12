package com.example.demo.production.model;

import com.example.demo.basic.entity.BasInventoryCategory;
import com.example.demo.production.entity.Node;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

@Data
public class NodeTreeModel {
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
    private List<NodeTreeModel> children = new ArrayList<>();

    /**
     * 主键
     */
    private String id;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 计划开始时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planStartTime;
    /**
     * 计划结束时间
     */
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planEndTime;
    /**
     * 实际开始时间
     */
    private Date actualStartTime;
    /**
     * 实际结束时间
     */
    private Date actualEndTime;
    /**
     * 姓名
     */
    private Integer sequence;
    /**
     * 姓名
     */
    private String jointId;
    /**
     * 父ID
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String parentId;
    /**
     * 责任人ID
     */
    private String liableUserId;
    /**
     * 责任人姓名
     */
    private String liableUserName;

    public NodeTreeModel(Node node) {
        this.id = node.getId();
        this.name = node.getNodeName();
        this.parentId = node.getParentId();
        this.jointId = node.getJointId();
        this.sequence = node.getSequence();
        this.planStartTime = node.getPlanStartTime();
        this.planEndTime = node.getPlanEndTime();
        this.actualStartTime = node.getActualStartTime();
        this.actualEndTime = node.getActualEndTime();
        this.liableUserId = node.getLiableUserId();
        this.liableUserName = node.getLiableUserName();
    }

    public List<NodeTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<NodeTreeModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }
}
