package com.example.demo.afterservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.Date;

@Data
@TableName("spring_afterservice.t_areacity")
public class AreaCity {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Long cityId;			//ID
    private String cityNum;			//城市编号
    private Long areaId;					//所属区域
    private String province;			//省/直辖市
    private String city;				//地级市
    private String remark;				//备注
}
