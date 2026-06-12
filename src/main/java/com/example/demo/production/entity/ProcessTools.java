package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("WS_PROCESSTOOLS")
public class ProcessTools {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工序ID:关联SC_MANUPROCESSES的ID
     */
    private String smid;
    /**
     * 工具ID:关联BAS_KNIFTOOLS的ID
     */
    private String toolid;
    /**
     * 数量
     */
    private int qty;
    /**
     * ERP条码
     */
    private String erpcode;
    /**
     * 配送人
     */
    private String mover;
    /**
     * 配送时间
     */
    private Date movetime;
    /**
     * 状态 :0:保存/1:提交/2:审核/3:关闭
     */
    private String status;
    /**
     * 确认人
     */
    private String confirmer;
    /**
     * 确认时间
     */
    private Date confirmtime;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 类型 :0:工艺/1:手工新增
     */
    private String type;
    /**
     * 创建人
     */
    private String creater;
    /**
     * 创建时间
     */
    private Date createtime;

}
