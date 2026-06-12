package com.example.demo.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.storage.entity.MesDispatch;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.model.DSerchModel;
import com.example.demo.storage.model.MesDispatchModel;
import com.example.demo.storage.model.StLostocktotalsModel;
import com.example.demo.storage.model.agvcallModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MesDispatchMapper extends BaseMapper<MesDispatch> {
    //获取配送任务列表
    IPage<MesDispatchModel> getDispatchByDcList(Page<MesDispatchModel> page,
                                                @Param("search") String search, @Param("deptcode") String deptcode);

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
