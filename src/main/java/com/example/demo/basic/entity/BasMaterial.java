package com.example.demo.basic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("BD_MATERIALS")
public class BasMaterial {
    /**主键**/
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**旧物资编码**/
    private String oldnumber;
    /**材料牌号**/
    private String materialtrademark;
    /**基本计量单位**/
    private String baseunit;
    /**物料所属旧分类编码**/
    private String materialgroup;
    /**计划员**/
    private String planner;
    /**默认仓库**/
    private String defaultwarehouse;
    /**军民品属性_名称**/
    private String jm;
    /**图号/采购技术协议编号**/
    private String picturenumber;
    /**计划部门**/
    private String planorg;
    /**是否采购检验**/
    private String purcheck;
    /**物料大类**/
    private String materialclass;
    /**物料属性**/
    private String materialarr;
    /**物料全称**/
    private String name;
    /**物料编码**/
    private String newnumber;
    /**规格型号全称**/
    private String model;
    /**是否虚拟库_名称**/
    private String isvirtual;
    /**是否实物代管_名称**/
    private String isphysicallocation;
    /**供应商**/
    private String supply;
    /**采购员**/
    private String purperson;
    /**收货欠收比率**/
    private String shqsbl;
    /**是否批次管理**/
    private String islot;
    /**密度**/
    private String md;
    /**是否条码管理**/
    private String isqrman;
    /**是否码单管理**/
    private String ismdman;
    /**收货超收比率**/
    private String shcsbl;
    /**保质期**/
    private String bzq;
    /**是否使用批号管理**/
    private String isphman;
    /**是否不控制数量**/
    private String bkssl;
    /**是否保质期管理**/
    private String isbzqgl;
    /**单位体积毛重**/
    private String dwmjmz;
    /**提前期**/
    private String fleadtime;
    /**领料限额超允差（%）**/
    private String fissinhightlimit;
    /**数据状态**/
    private String datastauts;
}
