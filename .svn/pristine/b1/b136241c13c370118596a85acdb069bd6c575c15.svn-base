package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.ManuNXinfos;
import com.example.demo.production.model.ManuNXinfosModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ManuNXinfosMapper extends BaseMapper<ManuNXinfos> {
    //根据内协申请单单号，查询内协申请详细信息
    List<ManuNXinfosModel> getManuNXinfosList(@Param("nxnum") String nxnum);

    //根据内协申请单单号，查询内协申请详细信息，传递到ERP
    List<ManuNXinfosModel>getManuNXToERPList(@Param("nxnum") String nxnum);
}
