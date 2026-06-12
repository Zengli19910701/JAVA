package com.example.demo.check.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.check.mapper.CheckInfoMapper;
import com.example.demo.check.model.CheckInfoModel;
import com.example.demo.check.model.SearchParamsModel;
import com.example.demo.check.model.SearchParamsModell;
import com.example.demo.check.service.CheckInfoService;
import com.example.demo.station.entity.WsFirstCheck;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class CheckInfoServiceImpl extends BaseServiceImpl<CheckInfoMapper, WsFirstCheck> implements CheckInfoService {

    @Resource
    private CheckInfoMapper checkInfoMapper;

    @Override
    public IPage<CheckInfoModel> queryCheckInfoList(Page<CheckInfoModel> page,SearchParamsModel spm) {
       return checkInfoMapper.queryCheckInfoList(page,spm);
    }

    @Override
    public List<Map<String, Object>> queryFirstCheckInfo(String laId, String osId, String userId) {
        return checkInfoMapper.queryFirstCheckInfo(laId, osId, userId);
    }

    @Override
    public String selecpici(String laId) {
        return checkInfoMapper.selecpici(laId);
    }

    @Override
    public List<Map<String, Object>> selLable() {
        return checkInfoMapper.selLable();
    }

    @Override
    public String selCheckgroupID(String userId) {
        return checkInfoMapper.selCheckgroupID(userId);
    }

    @Override
    public IPage<CheckInfoModel> getProCheckInfo(Page<CheckInfoModel> page,SearchParamsModell spm) {
        return checkInfoMapper.getProCheckInfo(page,spm);
    }

    @Override
    public String selS(String laId) {
        return checkInfoMapper.selS(laId);
    }

    @Override
    public List<String> selOsId(String laId) {
        return checkInfoMapper.selOsId(laId);
    }

    @Override
    public int selFGtimes(String laId,String osId) {
        return checkInfoMapper.selFGtimes(laId,osId );
    }

    @Override
    public List<Map<String, Object>> selList(Map<String, String> map) {
        return checkInfoMapper.selList(map);
    }


    @Override
    public int updateCheckResult(String c_Info, String c_Result, String c_status, String userId, String c_symbol, String lp_Id, String os_id, int FG_times) {
        return checkInfoMapper.updateCheckResult(c_Info,c_Result,c_status,userId,c_symbol,lp_Id,os_id,FG_times);
    }

    @Override
    public String selCheckMan(String laId) {
        return checkInfoMapper.selCheckMan(laId);
    }

    @Override
    public int updateS(String userId, String laId) {
        return checkInfoMapper.updateS(userId, laId);
    }

    @Override
    public int updateS1(String ol_codice) {
        return checkInfoMapper.updateS1(ol_codice) ;
    }

    @Override
    public int upOLLaSingle(String os_id, String laId) {
        return checkInfoMapper.upOLLaSingle(os_id, laId);
    }

    @Override
    public int selectCount(String laId, String FG_times, String os_id) {
        return checkInfoMapper.selectCount(laId, FG_times, os_id);
    }

    @Override
    public int upOlsResult(String os_id, String laId) {
        return checkInfoMapper.upOlsResult(os_id, laId);
    }

    @Override
    public int upOlsResult1(String os_id, String laId) {
        return checkInfoMapper.upOlsResult1( os_id, laId);
    }

    @Override
    public int updatGoodAndUnlessNum(String laId) {
        return  checkInfoMapper.updatGoodAndUnlessNum(laId);
    }

    @Override
    public int selCstatus(String laId, String FG_times) {
        return checkInfoMapper.selCstatus( laId, FG_times);
    }

    @Override
    public int selCstatus1(String laId, String FG_times) {
        return checkInfoMapper.selCstatus1(laId, FG_times);
    }

    @Override
    public int selecFdsimpl(String userId) {
        return checkInfoMapper.selecFdsimpl(userId);
    }

    @Override
    public int upSLaAbnormalRecord(int di_m, String laId) {
        return checkInfoMapper.upSLaAbnormalRecord(di_m, laId);
    }

    @Override
    public int updLavori(String laId) {
        return checkInfoMapper.updLavori(laId);
    }

    @Override
    public int insMachineTaskFinishNew(String laId) {
        return checkInfoMapper.insMachineTaskFinishNew(laId);
    }

    @Override
    public int uOLSingle(String ol_codice) {
        return checkInfoMapper.uOLSingle(ol_codice);
    }

    @Override
    public int uOLSingle1(String ol_codice) {
        return checkInfoMapper.uOLSingle1(ol_codice);
    }

    @Override
    public int upOrdiniDiLavoro(String ol_codice) {
        return checkInfoMapper.upOrdiniDiLavoro(ol_codice);
    }

    @Override
    public List<Map<String, Object>> seleInfo(String laId) {
        return checkInfoMapper.seleInfo(laId);
    }

    @Override
    public List<Map<String, Object>> sellistInfo(String laId, String osId) {
        return checkInfoMapper.sellistInfo(laId, osId);
    }

    @Override
    public List<Map<String, Object>> getProcessCheckInfo(String laId, String singleNo) {
        return checkInfoMapper.getProcessCheckInfo(laId, singleNo);
    }

    @Override
    public int selCount3(String laId) {
        return checkInfoMapper.selCount3(laId);
    }

    @Override
    public int selMax(String laId) {
        return checkInfoMapper.selMax(laId);
    }

    @Override
    public int selCount5(String laId, String osId) {
        return checkInfoMapper.selCount5(laId, osId);
    }

    @Override
    public List<Map<String, Integer>> selListls(String laId) {
        return checkInfoMapper.selListls(laId);
    }

    @Override
    public int insertW(Map<String, Integer> map) {
        return checkInfoMapper.insertW( map);
    }

    @Override
    public List<Map<String, Object>> getCheckMachineList(String laId,String osId) {
        return checkInfoMapper.getCheckMachineList(laId,osId);
    }

}
