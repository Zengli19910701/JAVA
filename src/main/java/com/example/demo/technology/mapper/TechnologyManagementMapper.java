package com.example.demo.technology.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.technology.model.TechnologyManagementProcessModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description: 工艺编制  BIZ_ERP_ORDER
 * @Author: jeecg-boot
 * @Author: jeecg-boot
 * @Date:   2020-02-11
 * @Version: V1.0
 */
public interface TechnologyManagementMapper extends BaseMapper<TechnologyManagementProcessModel>{
    List<TechnologyManagementProcessModel> selectTec(@Param("boomId") String boomId);

}
