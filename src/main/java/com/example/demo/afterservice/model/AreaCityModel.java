package com.example.demo.afterservice.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@TableName("spring_logisticsjob.t_task1")
public class AreaCityModel {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long cityId;			//ID
    private String cityNum;			//城市编号
    private Long area_id;					//所属区域
    private String province;			//省/直辖市
    private String City;				//地级市
    private String remark;				//备注
}
