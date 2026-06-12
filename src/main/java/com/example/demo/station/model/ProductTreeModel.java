package com.example.demo.station.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class ProductTreeModel implements Serializable {
    private static final long serialVersionUID=1L;

    private String key;
    private String value;
    private String name;
    private boolean leaf;

    private String id;

    private String code;

    private String parentId;

    private List<ProductTreeModel> children=new ArrayList<>();

    public ProductTreeModel(ProductModel productModel){
        this.key=productModel.getId();
        this.value=productModel.getCode();
        this.name=productModel.getCode();
        this.id=productModel.getId();
        this.parentId=productModel.getParentId();
        this.code=productModel.getCode();
    }

    public List<ProductTreeModel> getChildren() {
        return children;
    }

    public void setChildren(List<ProductTreeModel> children) {
        if(children==null){
            this.leaf=true;
        }
        this.children = children;
    }
}
