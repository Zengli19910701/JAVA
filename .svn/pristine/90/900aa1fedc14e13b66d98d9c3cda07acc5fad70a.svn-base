package com.example.demo.station.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ProductCategoryIdModel implements Serializable {
    private static final long serialVersionUID=1L;

    private String key;

    private String value;

    private String title;

    List<ProductCategoryIdModel> children=new ArrayList<>();

    public ProductCategoryIdModel convert(ProductTreeModel treeModel){
        this.key=treeModel.getId();
        this.value=treeModel.getValue();
        this.title=treeModel.getCode();
        return this;
    }

    public ProductCategoryIdModel convertByProductCategory(ProductModel productModel){
        this.key=productModel.getId();
        this.value=productModel.getId();
        this.title=productModel.getCode();
        return this;
    }

    public List<ProductCategoryIdModel> getChildren(){return children;}

    public void setChildren(List<ProductCategoryIdModel> children) {
        this.children = children;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
