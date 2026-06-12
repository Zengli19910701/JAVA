package com.example.demo.storage.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.basic.entity.BasDevPeople;
import com.example.demo.storage.entity.MesDispatch;
import com.example.demo.storage.entity.StLostocktotals;
import com.example.demo.storage.mapper.MesDispatchMapper;
import com.example.demo.storage.model.DSerchModel;
import com.example.demo.storage.model.MesDispatchModel;
import com.example.demo.storage.model.StLostocktotalsModel;
import com.example.demo.storage.service.MesDispatchService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesDispatchServiceImpl extends BaseServiceImpl<MesDispatchMapper, MesDispatch> implements MesDispatchService {
    @Override
    public IPage<MesDispatchModel> getDispatchByDcList(Page<MesDispatchModel> page, String search, String deptcode) {
        return baseMapper.getDispatchByDcList(page, search, deptcode);
    }

    @Override
    public IPage<MesDispatchModel> getDList(Page<MesDispatchModel> page, @Param("fsearchModel") DSerchModel fsearchModel) {
        return baseMapper.getDList(page, fsearchModel);
    }

    @Override
    public List<StLostocktotals> getCodeInfo(@Param("arCodice") String arCodice, @Param("department") String department,
                                             @Param("coCodice") String coCodice, @Param("olCodice") String olCodice) {
        return baseMapper.getCodeInfo(arCodice, department, coCodice, olCodice);
    }

    @Override
    public List<StLostocktotalsModel> getCodeInfo1(@Param("outqty") String outqty,
                                                   @Param("arCodice") String arCodice, @Param("department") String department,
                                                   @Param("erpcode") String erpcode,
                                                   @Param("coCodice") String coCodice, @Param("olCodice") String olCodice,
                                                   @Param("psname") String psname) {
        return baseMapper.getCodeInfo1(outqty, arCodice, department, erpcode, coCodice, olCodice, psname);
    }

    @Override
    public List<BasDevPeople> getfsmanlist(@Param("macodice") String macodice) {
        return baseMapper.getfsmanlist(macodice);
    }

}
