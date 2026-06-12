package com.example.demo.technology.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("TEC_ROUTEINFOS")
public class RouteInfos {
    /**
     * 主键
     */
    @Id
    @TableId(type = IdType.UUID)
    private String id;
    /**
     * 工艺路线编码
     */
    private String routenum;
    /**
     * 工序编码
     */
    private String processnum;
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 工序序号
     */
    private String sequence;
    /**
     * 工作中心编码
     */
    private String wcnum;
    /**
     * 是否关键工序:0/否，1/是
     */
    private String isgj;
    /**
     * 工艺属性
     */
    private String gysx;
    /**
     * 定额工时
     */
    private String degs;
    /**
     * 委外类型:无=1,内部协同=2,工序委外=3
     */
    private String wwlx;
    /**
     * 主制部门编码
     */
    private String deptnum;
    /**
     * 检验标识:1/自检，2/自检+专检
     */
    private String checkflag;
    /**
     * 资料编号
     */
    private String datanum;
    /**
     * NC程序编号
     */
    private String ncnum;
    /**
     * 备注
     */
    private String remark;

}
