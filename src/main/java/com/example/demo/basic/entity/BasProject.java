package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("BD_PROJECT")
public class BasProject {

    /**D
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 项目编号
     */
    private String projectNo;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 项目状态:0：准备1：执行2：关闭3：暂停4：取消5：入库6：发货7:交付
     */
    private String projectState;
    /**
     * 创建人ID
     */
    private String createUserId;
    /**
     * 创建人
     */
    private String createUserName;
    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 期望交货期
     */
    private String qwjfq;

    /**
     * 项目类别:1:军 0:民
     */
    private String protype;
    /**
     * 交付产品编码
     */
    private String productNo;
    /**
     * 交付产品名称
     */
    private String productName;
    /**
     * 船号
     */
    private String shipNo;
    /**
     * 船东
     */
    private String shipOwner;
    /**
     * 工期
     */
    private int timeLimit;
    /**
     * 主承制部门
     */
    private String mainDept;
    /**
     * 是否MES上线
     */
    private String isOnMes;
    /**
     * 是否ERP上线
     */
    private String isOnErp;
    /**
     * 是否关注
     */
    private String isgz;

    //计划数量
    private String jhsl;

    //计量单位
    private String jldw;

    //订货客户
    private String dhkh;

    //计划开工时间
    private String jhkgsj;

    //计划完工时间
    private String jhwgsj;

    //数据状态
    private int datastatus;
}
