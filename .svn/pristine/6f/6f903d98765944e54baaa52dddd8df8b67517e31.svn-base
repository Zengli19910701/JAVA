package com.example.demo.station.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

//交接班副岗人员信息
@Data
@TableName("WS_WORKCHANGE_FD")
public class WsWorkChangeFG {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String glId;
    //设备记录交接表ID 关联WS_DEVCHANGE
    private String gfId;
    //下班一副岗
    private String diMatricoJoin;
    //创建时间
    private Date timeCreate;


}
