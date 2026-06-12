package com.example.demo.station.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;
@Data
public class OperazioniModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String opCodice;

    /**
     * 项目编号
     */
    private String opDesope;

    /**
     * 项目名称
     */
    private String opColor;

    /**
     * 项目状态
     */
    private String topCodice;

    /**
     * 产品类别编码
     */
    private String DataStatus;

    /**
     * 产品类别名称
     */
    private String opReadytime;

    /**
     * 产品编码
     */
    private String opTime;
}
