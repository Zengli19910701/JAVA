package com.example.demo.basic.model;

import lombok.Data;

@Data
public class BasProcessTypeModel {
    private String id;
    /**
     * 工序分类编号
     */
    private String fnumber;
    /**
     * 工序分类名称
     */
    private String fname;
    /**
     * 工序分类父节点Id
     */
    private String parentid;
    /**
     * 是否叶子节点
     */
    private String fisleaf;
    /**
     * 层级
     */
    private String fleve;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 是否删除
     */
    private String hideflag;

}
