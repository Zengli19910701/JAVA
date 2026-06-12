package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BAS_SINGLEINFO")
public class BasSingleinfo {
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

    /**单件编号 关联ST_MATERIALQCODE ERP_code
     * */
    private String singleNo;

    /**顺序号*/
    private int orderno;

    /**是否有效 0无效/1有效 */
    private String isVaild;

    /**报工id*/
    private String fbId;

    /**是否合格 0不合格/1合格*/
    private String cStatus;

    /**返工次数*/
    private int fgTimes;

    /**不合格次数*/
    private int bhTimes;

    /**单件状态 0 提交首件检验 5 首件通过 10 首件不通过 15 自检中 20专检中 25流检中 35返工 40返修*/
    private int olsStatus;

    /**是否弃用 1/弃用，0/在用*/
    private int isBad;

    /**炉批号*/
    private String pici;
}
