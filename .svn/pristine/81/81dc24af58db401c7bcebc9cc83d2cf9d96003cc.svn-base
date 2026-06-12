package com.example.demo.production.service;

import com.csicit.ace.dbplus.service.IBaseService;
import com.example.demo.production.entity.ManuWXInfos;
import com.example.demo.production.model.ManuWXInfosModel;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface ManuWXInfosService extends IBaseService<ManuWXInfos> {
    //根据外协申请单编号，查询外协申请详细信息
    List<ManuWXInfosModel> getManuWXinfosList(String wxnum);
    //根据外协申请单编号，查询详细信息传递到ERP
    List<ManuWXInfosModel>  getManuWXToERPList(String wxnum);
}
