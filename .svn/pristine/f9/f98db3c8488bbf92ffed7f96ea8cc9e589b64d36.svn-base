package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_KUADDRESS")
//库位表
public class BasKuAddress {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    //库位编号
    private String kwnum;
    //库位名称
    private String kwname;
    //所在部门编码
    private String deptnum;
    //所在部门名称
    private String deptname;
    //备注
    private String remarks;
}
