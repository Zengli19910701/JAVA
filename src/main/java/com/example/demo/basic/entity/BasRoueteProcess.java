package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_ROUTEPROCESS")
public class BasRoueteProcess {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 工艺路线编码
     */
    private String routeId;

    /**
     * 序号
     */
    private String xh;

    /**
     * 工序ID
     */
    private String gxId;

    /**
     * 工序编码
     */
    private String gxNum;

    /**
     * 工序名称
     */
    private String gxName;
    /**
     * 是否最后一道工序
     */
    private Integer isend;
    /**
     * 是否有备料
     */
    private Integer isbl;
    /**
     * 是否专检
     */
    private String inspectionFlag;
}
