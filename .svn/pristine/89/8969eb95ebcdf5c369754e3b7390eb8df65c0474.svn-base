package com.example.demo.aps.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("APS_BAS_SHIFT")
public class ApsBasShift {

    /**D
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 出勤模式编号
     */
    private String shiftNo;

    /**
     * 出勤模式名称
     */
    private String shiftName;

    //出勤模式開始时间
    private String shiftBegin;

    //出勤模式結束时间
    private String shiftEnd;

    //出勤時長
    private String during;
    /**
     * 出勤模式状态:0：准备1：执行2：关闭3：暂停4：取消5：入库6：发货7:交付
     */
    private String shiftState;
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

    //数据状态
    private int datastatus;

    //備註
    private String remark;
}
