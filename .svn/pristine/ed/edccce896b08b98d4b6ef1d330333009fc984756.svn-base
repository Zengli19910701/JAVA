package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.models.auth.In;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_APPSTOREMANAGE")
public class StappStoremanage {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String aid;
    /**
     * 创建人
     */
    private String createuser;
    /**
     * 接收人
     */
    private String fsuser;
    /**
     * 库位编码
     */
    private String psname;
    /**
     * 业务类型
     */
    private Integer type;
    /**
     * 库房编码
     */
    private String whid;
    /**
     * 时间
     */
    private Date createdate;
    /**
     * 物料条码
     */
    private String erpcode;
    /**
     * 组件条码
     */
    private String zjcode;
    /**
     * 数量
     */
    private Float qty;
    /**
     * 批次
     */
    private String olcodice;
    /**
     * 状态
     */
    private Integer status;


}

