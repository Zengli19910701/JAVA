package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.model.FitterDispatchModel;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.TaskModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface FitterDispatchMapper extends BaseMapper<OrdiniDiLavoro> {

    //查询页面所有数据
    IPage<FitterDispatchModel> getAllInfoList(Page<FitterDispatchModel> page, @Param("fsearchModel") FSearchModel searchModel);

    //获取当前工序设备名称
    Map<String, Object> getOneInfo(@Param("laId") String laId);

    //钳工
    List<String> getEmployee();

    //获得员工ID
    String getEmployeeID(@Param("manname") String manname);

    String getDiMatrico(@Param("manId") String manId);

    int getManInEquipmentBound(@Param("maCodiceLS") String maCodiceLS, @Param("diMatrico") String diMatrico);

    //添加数据
    int insManInEquipmentBound(@Param("maCodiceLS") String maCodiceLS,
                               @Param("diMatrico") String diMatrico,
                               @Param("userId") String userId,
                               @Param("date") String date, @Param("manname") String manname);

    int getManInCDFM(@Param("maCodiceLS") String maCodiceLS);

    int insManInCDFM(@Param("maCodiceLS") String maCodiceLS);

    int getManInFMacchine(@Param("maCodiceLS") String maCodiceLS);

    int insManInFMacchine(@Param("maCodiceLS") String maCodiceLS);

    int getManInEquipmentBoundQian(@Param("maCodiceLS") String maCodiceLS, @Param("diMatrico") String diMatrico);

    int insManInEquipmentBoundQian(@Param("maCodiceLS") String maCodiceLS,
                                   @Param("diMatrico") String diMatrico,
                                   @Param("userId") String userId,
                                   @Param("date") String date,
                                   @Param("laId") String laId);

    //修改数据
    int updateLavori(@Param("maCodiceLS") String maCodiceLS, @Param("laId") String laId);

}
