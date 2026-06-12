package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("SC_MANUPGREQINFOS")
public class ManuPGInfos {
    /**
     * 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 申请单号
     */
    private String pgnum;
    /**
     * 生产任务ID
     */
    private String smpid;
    /**
     * 设备ID
     */
    private String devid;
    /**
     * 设备名称
     */
    private String devname;
    /**
     * 工作中心编码
     */
    private String wcnum;
    /**
     * 工作中心名称
     */
    private String wcname;
    /**
     *计划开始日期
     */
    private Date planstime;
    /**
     * 计划结束日期
     */
    private Date planetime;
    /**
     * 检验组编码
     */
    private String cknum;
    /**
     * 检验组名称
     */
    private String ckname;
    /**
     * 行状态-1/保存，2/提交，3/审核，4/关闭
     */
    private String hstatus;

}
