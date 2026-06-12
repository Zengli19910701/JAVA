package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.storage.entity.storageMaintenance;
import com.example.demo.storage.model.materialSerchModel;
import com.example.demo.storage.model.mmModel;
import com.example.demo.storage.model.mmSerchModel;
import com.example.demo.storage.model.storageMaintenanceModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface MMaintenanceMapper extends BaseMapper<storageMaintenance> {

    List<mmModel> getList(@Param("fsearchModel") mmSerchModel fsearchModel);

    int totalList(@Param("fsearchModel") mmSerchModel fsearchModel);

    List<mmModel> selectone(@Param("Id") String Id);

    List<Map<String, Object>> getCODESCOM();

    String selecterpcode(@Param("nowno") String nowno);

    String selectmacodice(@Param("nowno") String nowno);


}
