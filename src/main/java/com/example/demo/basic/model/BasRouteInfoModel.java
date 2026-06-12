package com.example.demo.basic.model;


import com.example.demo.basic.entity.BasRouteInfo;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;


@Data
public class BasRouteInfoModel
{
    private String id;

    /**
     * 路线编码
     */
    private String routeNum;

    /**
     * 路线名称
     */
    private String routeName;

    /**
     * 备注
     */
    private String remark;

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
    private List<BasRouteInfoModel> children = new ArrayList<>();
    /**
     * 父ID
     */
    private String parentId;
    /**
     * 分类树路径

     */
    private String sortPath;
    /**
     * 隐藏标识
     */
    private Integer hideFlag;
    /**
     * 分类层级
     */
    private Integer routeLevel;

    public BasRouteInfoModel(BasRouteInfo basRouteInfo)
    {
        this.id=basRouteInfo.getId();
        this.name=basRouteInfo.getRouteNum()+" "+basRouteInfo.getRouteName();
        this.routeNum=basRouteInfo.getRouteNum();
        this.routeName=basRouteInfo.getRouteName();
        this.routeLevel=basRouteInfo.getRouteLevel();
        this.hideFlag=basRouteInfo.getHideFlag();
        this.sortPath=basRouteInfo.getSortPath();
        this.parentId=basRouteInfo.getParentId();
    }

    public List<BasRouteInfoModel> getChildren() {
        return children;
    }

    public void setChildren(List<BasRouteInfoModel> children) {
        if (children==null){
            this.isLeaf=true;
        }
        this.children = children;
    }
}
