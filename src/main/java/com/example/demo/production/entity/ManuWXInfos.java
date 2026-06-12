package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("SC_MANUWXINFOS")
public class ManuWXInfos {
    /**
     * 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 外协申请单号
     */
    private String wxnum;
    /**
     * 外协申请合并单号id
     */
    private String wxhbid;
    /**
     * 生产订单编号
     */
    private String smnum;
    /**
     * 派工任务ID
     */
    private String smpid;
    /**
     * 外协工作中心
     */
    private String wxwc;
    /**
     * 外协厂家
     */
    private String wxer;
    /**
     * 出厂数量
     */
    private double outqty;
    /**
     * 出厂日期
     */
    private Date outdate;
    /**
     * 回厂数量
     */
    private double inqty;
    /**
     * 回厂日期
     */
    private Date indate ;
    /**
     * 预计出厂日期
     */
    private Date preoutdate;
    /**
     * 预计回厂日期
     */
    private Date prebackdate;
    /**
     * 工时（定额）
     */
    private double workhour;
    /**
     * 检验组
     */
    private String checkgroup;
    /**
     * 备注
     */
    private String remarks;
}
