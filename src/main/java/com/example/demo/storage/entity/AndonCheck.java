package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;


@Data
@TableName("ST_ANDONDIRTYDATACHECK")
public class AndonCheck {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 最后搜索时间
     */
    private Date lastquerydatetime;
    /**
     * 最后灯灭时间
     */
    private Date lastlightsoutdatetime;
    /**
     * 操作人
     */
    private String userworknumber;


}

