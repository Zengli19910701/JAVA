package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_PROTECHNOLOGY")
public class BasProtechnology {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 技术专业名称
     */
    private String fname;
    /**
     * 专业类型 材料=1,加工=2
     */
    private String fprotechtype;
    /**
     * 是否隐藏 0：否，1：是
     */
    private String hideflag;

}
