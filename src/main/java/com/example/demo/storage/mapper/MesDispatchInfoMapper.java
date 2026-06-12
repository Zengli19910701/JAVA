package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.storage.entity.MesDispatchInfo;
import com.example.demo.storage.model.MesDispatchInfoModel;
import com.example.demo.storage.model.MesDispatchModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface MesDispatchInfoMapper extends BaseMapper<MesDispatchInfo> {
    //获取配送任务详细列表
    IPage<MesDispatchModel> getDispatchInfoByDcList(Page<MesDispatchModel> page,
                                                    @Param("search") String search, @Param("deptcode") String deptcode);

    List<MesDispatchInfoModel> getDispatchByid(@Param("id") String id);
}
