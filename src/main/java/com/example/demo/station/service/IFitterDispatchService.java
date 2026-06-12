package com.example.demo.station.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.model.FitterDispatchModel;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.TaskModel;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;


public interface IFitterDispatchService extends IBaseService<OrdiniDiLavoro> {

    //查询页面所有数据
    IPage<FitterDispatchModel> getAllInfoList(Page<FitterDispatchModel> page, @Param("fsearchModel") FSearchModel searchModel);


    Map<String, Object> getOneInfo(@Param("laId") String laId);

    //钳工
    List<String> getEmployee();

    String getEmployeeID(@Param("manname") String manname);

    String getDiMatrico(@Param("manId") String manId);

    int getManInEquipmentBound(@Param("maCodiceLS") String maCodiceLS, @Param("diMatrico") String diMatrico);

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
