package com.example.demo.production.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class ScBOMTreeModel {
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
    private List<ScBOMTreeModel> children = new ArrayList<>();

    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 工作订单ID
     */
    private String workOrderId;
    /**
     * BOM节点ID
     */
    private String tecBomId;
    /**
     * 计划开始时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planStartTime;
    /**
     * 计划结束时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date planEndTime;
    /**
     * 实际开始时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualStartTime;
    /**
     * 实际结束时间
     */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date actualEndTime;
    /**
     * 状态标识
     */
    private Integer stateFlag;

    //tec_bom parentId
    private String parentId;
    // 存货编号
    private String inventoryNo;
    // 存货名称
    private String inventoryName;


    public ScBOMTreeModel(ScBOMModel scBOMModel) {
        this.name = scBOMModel.getInventoryNo()+" "+scBOMModel.getInventoryName();
        this.id = scBOMModel.getId();
        this.workOrderId = scBOMModel.getWorkOrderId();
        this.tecBomId = scBOMModel.getTecBomId();
        this.planStartTime = scBOMModel.getPlanStartTime();
        this.planEndTime = scBOMModel.getPlanEndTime();
        this.actualStartTime = scBOMModel.getActualStartTime();
        this.actualEndTime = scBOMModel.getActualEndTime();
        this.stateFlag = scBOMModel.getStateFlag();

        this.parentId = scBOMModel.getParentId();

        this.inventoryNo = scBOMModel.getInventoryNo();
        this.inventoryName = scBOMModel.getInventoryName();
    }

    public List<ScBOMTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<ScBOMTreeModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }




}
