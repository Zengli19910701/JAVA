package com.example.demo.production.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.production.entity.ManuWXInfos;
import com.example.demo.production.model.ManuWXInfosModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ManuWXInfosMapper extends BaseMapper<ManuWXInfos> {
    //根据外协申请单编号，查询外协申请详细信息
    List<ManuWXInfosModel> getManuWXinfosList(@Param("wxnum") String wxnum);
    //根据外协申请单编号，查询详细信息传递到ERP
    List<ManuWXInfosModel>  getManuWXToERPList(@Param("wxnum") String wxnum);
}
