package com.example.demo.erp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;
import java.util.Date;

@Data
@TableName("LT_HANDQR")
public class HandlQR {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //识别码
    private String fnumber;
    //项目名称
    private String proname;
    //图号
    private String th;
    //物料编码
    private String materialno;
    //物料名称
    private String materialname;
    //数量
    private double qty;
    //重量
    private double weight;
    //备注
    private String remarks;
    //创建人
    private String creater;
    //创建时间
    private Date createtime;
    //所属部门
    private String dept;
}
