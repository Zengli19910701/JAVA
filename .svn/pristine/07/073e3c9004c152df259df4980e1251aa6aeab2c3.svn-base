package com.example.demo.storage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.storage.entity.MesDispatch;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.model.DSerchModel;
import com.example.demo.storage.model.MesDispatchModel;
import com.example.demo.storage.model.StLostocktotalsModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface MesDispatchService extends IBaseService<MesDispatch> {
    //获取配送任务列表
    IPage<MesDispatchModel> getDispatchByDcList(Page<MesDispatchModel> page, String search, String deptcode);

    IPage<MesDispatchModel> getDList(Page<MesDispatchModel> page, @Param("fsearchModel") DSerchModel fsearchModel);

    List<StLostocktotals> getCodeInfo(@Param("arCodice") String arCodice, @Param("department") String department,
                                      @Param("coCodice") String coCodice, @Param("olCodice") String olCodice);

    List<StLostocktotalsModel> getCodeInfo1(@Param("outqty") String outqty,
                                            @Param("arCodice") String arCodice, @Param("department") String department,
                                            @Param("erpcode") String erpcode,
                                            @Param("coCodice") String coCodice, @Param("olCodice") String olCodice,
                                            @Param("psname") String psname);

    List<BasDevPeople> getfsmanlist(@Param("macodice") String macodice);
}
