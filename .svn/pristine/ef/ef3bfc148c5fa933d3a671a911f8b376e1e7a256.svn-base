package com.example.demo.device.model;

import com.example.demo.device.entity.DeviceCategory;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DeviceCategoryTreeModel {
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
    private List<DeviceCategoryTreeModel> children = new ArrayList<>();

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

    public DeviceCategoryTreeModel(DeviceCategory deviceCategory) {
        this.name = deviceCategory.getSortPath() + " " + deviceCategory.getCategoryName();
        this.categoryName = deviceCategory.getCategoryName();
        this.id = deviceCategory.getId();
        this.parentId = deviceCategory.getParentId();
        this.sortPath = deviceCategory.getSortPath();
        this.hideFlag = deviceCategory.getHideFlag();
        this.remarks = deviceCategory.getRemarks();
    }

    public List<DeviceCategoryTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<DeviceCategoryTreeModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }
}
