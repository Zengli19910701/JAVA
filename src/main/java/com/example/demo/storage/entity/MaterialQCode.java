package com.example.demo.storage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("ST_MATERIALQCODE")
public class MaterialQCode {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;

    /** 物料号**/
    private String mNo;
    /** 物料编码**/
    private String mNum;
    /** 物料名称**/
    private String mName;
    /**ERP条码**/
    private String erpCode;
    /**创建时间**/
    private Date createDate;
    /**零件图号*/
    private String arCodice;
    /**所属工号**/
    private String coCodice;
    /**工号名称**/
    private String coDescom;
    /**规格型号**/
    private String ggxh;
    /**材料牌号**/
    private String clph;
    /**计量单位**/
    private String jldw;
    /**数量**/
    private String qty;
    /**炉批号**/
    private String pici;
    /**零件名称**/
    private String partname;
    /**批次号**/
    private String olCodice;
    /**尺寸**/
    private String cuttingsize;
    /**单件标识**/
    private String qrtype;
    /**单件编号**/
    private String qrcontent;
    /**时间**/
    private Date qrtime;
    /**错误信息**/
    private String erroMsg;
    /**错误时间**/
    private Date erroTime;
    /**虚拟名称**/
    private String virtualArDesart;
    /**虚拟规格型号**/
    private String virtualGgxh;
    /**创建人**/
    private String createman;
    /**备注**/
    private String beizhu;
    /**部门**/
    private String dept;
    /**确认人**/
    private String qrer;
    /**物料分类 关联BAS_KNIFTOOLSTYPE**/
    private String fmaterialtypeid;

}
