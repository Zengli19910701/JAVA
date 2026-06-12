package com.example.demo.basic.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class BasSingleinfoModel {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /**
     * 批次号 关联WS_MANUBATCHS
     * */
    private String olCodice;

    /**单件编号 关联ST_MATERIALQCODE ERP_code*/
    private String singleNo;

    /**顺序号*/
    private int orderno;

    /**是否有效*/
    private String isVaild;

    /**报工id*/
    private String fbId;

    /**是否合格*/
    private String cStatus;

    /**返工次数*/
    private String fgTimes;

    /**不合格次数*/
    private String bhTimes;

    /**单件状态*/
    private String olsStatus;

    /**是否弃用 1/弃用，0/在用*/
    private int isBad;

    /**炉批号*/
    private String pici;
}
