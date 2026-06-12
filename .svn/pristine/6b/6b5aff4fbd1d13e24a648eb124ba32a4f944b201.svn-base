package com.example.demo.production.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuNXinfos;
import com.example.demo.production.model.ManuNXinfosModel;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface ManuNXinfosService extends IBaseService<ManuNXinfos> {
    //根据内协申请单单号，查询内协申请详细信息
    List<ManuNXinfosModel> getManuNXinfosList(String nxnum);
    //根据内协申请单单号，查询内协申请详细信息，传递到ERP
    List<ManuNXinfosModel>getManuNXToERPList(String nxnum);
}
