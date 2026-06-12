package com.example.demo.production.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("SC_MANUSCZBDJ")
public class ManuSczbDJ {
    /**
     * 主键-zm
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 生产订单号
     */
    private String scnum;
    /**
     * 单件编号
     */
    private String singlenum;
    /**
     * 批次号
     */
    private String smnum;
    /**
     * 转运人
     */
    private String moveman;
    /**
     * 创建时间
     */
    private Date createtime;
    /**
     * 单件Id
     */
    private String singleid;
    /**
     * 派工单Id，关联WS_ORDERJOBS
     */
    private String laId;

}
