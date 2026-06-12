package com.example.demo.BC7500.model;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Bc7500RepFaultDiagnosisModel {
    /**
     * 回复id
     */
    @TableId
    private String replyId;

    /**
     * 请求id
     */
    private String requestId;

    /**
     * 回复类型
     */
    private String replyType;

    /**
     * 回复时间
     */
    private Long ts;

    /**
     * 设备ID
     */
    private String devId;

    /**
     * 设备属性ID
     */
    private String devModelId;

    /**
     * 设备类型
     */
    private String devType;

    /**
     * 产品型号
     */
    private String productModel;

    /**
     * 综合报警故障模型
     */
    private String multiAlarmModelId;

    /**
     * 综合报警信息ID
     */
    private String multiAlarmAlarmId;

    /**
     * 故障类别
     */
    private String faultCa;

    /**
     * 报警类型
     */
    private String alarmType;

    /**
     * 危害等级度
     */
    private String hazardLevel;

    /**
     * 专家id
     */
    private String expertId;

    /**
     * 专家姓名
     */
    private String expertName;

    /**
     *
     */
    private String description;

    /**
     * 1为处理；0为未处理
     */
    private Long modified;

    /**
     * 建议解决方法
     */
    private String solutions;

    /**
     * 产生故障的现象
     */
    private String phenomenon;
}
