package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.models.auth.In;
import lombok.Data;

@Data
@TableName("OL_La_Single")
public class OLLaSingle {
    @TableId(type = IdType.UUID)
    private Integer ls_Id;
    private Integer os_Id;
    private Integer la_Id;
    private Integer fb_Id;
    private Integer ols_status;
    private Integer Is_Flag;
    private String Ols_Result;
    private Integer FG_times;
    private Integer BH_times;
}
