package com.example.demo.station.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.mapper.FitterDispatchMapper;
import com.example.demo.station.model.FitterDispatchModel;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.service.IFitterDispatchService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class FitterDispatchServiceImpl extends BaseServiceImpl<FitterDispatchMapper, OrdiniDiLavoro> implements IFitterDispatchService {

    @Override
    public IPage<FitterDispatchModel> getAllInfoList(Page<FitterDispatchModel> page, @Param("fsearchModel") FSearchModel searchModel) {
        return baseMapper.getAllInfoList(page, searchModel);
    }

    //钳工
    @Override
    public List<String> getEmployee() {
        return baseMapper.getEmployee();
    }

    @Override
    public Map<String, Object> getOneInfo(@Param("laId") String laId) {
        return baseMapper.getOneInfo(laId);
    }

    @Override
    public String getEmployeeID(@Param("manname") String manname) {
        return baseMapper.getEmployeeID(manname);
    }

    @Override
    public String getDiMatrico(@Param("manId") String manId) {
        return baseMapper.getDiMatrico(manId);
    }

    @Override
    public int getManInEquipmentBound(@Param("maCodiceLS") String maCodiceLS, @Param("diMatrico") String diMatrico) {
        return baseMapper.getManInEquipmentBound(maCodiceLS, diMatrico);
    }

    @Override
    public int insManInEquipmentBound(@Param("maCodiceLS") String maCodiceLS,
                                      @Param("diMatrico") String diMatrico,
                                      @Param("userId") String userId,
                                      @Param("date") String date, @Param("manname") String manname) {
        return baseMapper.insManInEquipmentBound(maCodiceLS, diMatrico, userId, date, manname);
    }

    @Override
    public int getManInCDFM(@Param("maCodiceLS") String maCodiceLS) {
        return baseMapper.getManInCDFM(maCodiceLS);
    }

    @Override
    public int insManInCDFM(@Param("maCodiceLS") String maCodiceLS) {
        return baseMapper.insManInCDFM(maCodiceLS);
    }

    @Override
    public int getManInFMacchine(@Param("maCodiceLS") String maCodiceLS) {
        return baseMapper.getManInFMacchine(maCodiceLS);
    }

    @Override
    public int insManInFMacchine(@Param("maCodiceLS") String maCodiceLS) {
        return baseMapper.insManInFMacchine(maCodiceLS);
    }

    @Override
    public int getManInEquipmentBoundQian(@Param("maCodiceLS") String maCodiceLS, @Param("diMatrico") String diMatrico) {
        return baseMapper.getManInEquipmentBoundQian(maCodiceLS, diMatrico);
    }

    @Override
    public int insManInEquipmentBoundQian(@Param("maCodiceLS") String maCodiceLS,
                                          @Param("diMatrico") String diMatrico,
                                          @Param("userId") String userId,
                                          @Param("date") String date,
                                          @Param("laId") String laId) {
        return baseMapper.insManInEquipmentBoundQian(maCodiceLS, diMatrico, userId, date, laId);
    }

    //修改数据
    @Override
    public int updateLavori(@Param("maCodiceLS") String maCodiceLS, @Param("laId") String laId) {
        return baseMapper.updateLavori(maCodiceLS, laId);
    }
}
