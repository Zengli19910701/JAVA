package com.example.demo.technology.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.technology.entity.TecTempChanged;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TecTempChangedMapper extends BaseMapper<TecTempChanged> {

    //  获取一级部门信息
    List<Map<String,Object>> getFirstDeptname(@Param("userId") String userId);

}
