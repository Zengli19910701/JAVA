package com.example.demo.station.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.*;
import com.example.demo.station.mapper.OperatorProblemMapper;
import com.example.demo.station.model.*;
import com.example.demo.station.service.IOperatorProblemService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
@DS("slave1")
public class OperatorProblemServiceImpl extends BaseServiceImpl<OperatorProblemMapper, OrdiniDiLavoro> implements IOperatorProblemService {


    @Autowired
    private OperatorProblemMapper operatorProblemMapper;

    @Override
    public List<OperazioniTotalModel> getAllInfoList(SearchModel searchModel) {
        return operatorProblemMapper.getAllInfoList(searchModel);
    }

    @Override
    public int getTotal(SearchModel searchModel) {
        return operatorProblemMapper.getTotal(searchModel);
    }

    @Override
    public List<String> getEmployee(int laId) {
        return operatorProblemMapper.getEmployee(laId);
    }

    @Override
    public String artRemark(int laId) {
        return operatorProblemMapper.artRemark(laId);
    }

    @Override
    public String partRemark(int laId) {
        return operatorProblemMapper.partRemark(laId);
    }

    @Override
    public String delegateRemark(int laId) {
        return operatorProblemMapper.delegateRemark(laId);
    }

    @Override
    public List<String> barCodeIsTrueB(String ERP_CodeP) {
        return operatorProblemMapper.barCodeIsTrueB(ERP_CodeP);
    }


    @Override
    public String barCodeIsTrueB2(String ERP_CodeP) {
        return operatorProblemMapper.barCodeIsTrueB2(ERP_CodeP);
    }

    @Override
    public String getOlCodice(int laId) {
        return operatorProblemMapper.getOlCodice(laId);
    }

    @Override
    public Integer getOlCodiceCount(String ol_codice) {
        return operatorProblemMapper.getOlCodiceCount(ol_codice);
    }

    @Override
    public Integer getReadyCount(int laId, String ol_codice) {
        return operatorProblemMapper.getReadyCount(laId, ol_codice);
    }

    @Override
    public Integer upSD(int laId) {
        return operatorProblemMapper.upSD(laId);
    }

    @Override
    public Integer upSQ(int laId) {
        return operatorProblemMapper.upSQ(laId);
    }

    @Override
    public Integer upSD1(int laId) {
        return operatorProblemMapper.upSD1(laId);
    }

    @Override
    public Integer upSQ1(int laId) {
        return operatorProblemMapper.upSQ1(laId);
    }

    @Override
    public List<String> artBus(String ol_codice) {
        return operatorProblemMapper.artBus(ol_codice);
    }

    @Override
    public String getdepartment(String userName) {
        return operatorProblemMapper.getdepartment(userName);
    }

    @Override
    public int getLevel(String userName) {
        return operatorProblemMapper.getLevel(userName);
    }

    @Override
    public String getParentDeperment5(String department) {
        return operatorProblemMapper.getParentDeperment5(department);
    }

    @Override
    public String getParentDeperment4(String department) {
        return operatorProblemMapper.getParentDeperment4(department);
    }

    @Override
    public List<Map<String, String>> totalInfo(String department, int laId) {
        return operatorProblemMapper.totalInfo(department, laId);
    }

    @Override
    public ERPCode getERP(String ERP_Code) {
        return operatorProblemMapper.getERP(ERP_Code);
    }

    @Override
    public WareLibKW getWareLibKW(String ERP_Code) {
        return operatorProblemMapper.getWareLibKW(ERP_Code);
    }

    @Override
    public List<WareLibKW> getPsName(String ERP_Code) {
        return operatorProblemMapper.getPsName(ERP_Code);
    }

    @Override
    public WareStorage getPsNameAanS(String ERP_Code, String department) {
        return operatorProblemMapper.getPsNameAanS(ERP_Code, department);
    }

    @Override
    public float getQty(String ERP_Code, String department, String ps_name) {
        return operatorProblemMapper.getQty(ERP_Code, department, ps_name);
    }

    @Override
    public ERPCode getErp(String ERP_Code) {
        return operatorProblemMapper.getERP(ERP_Code);
    }

    @Override
    public int getWareLibraryCount(String mNum, String department) {
        return operatorProblemMapper.getWareLibraryCount(mNum, department);
    }


    @Override
    public int upWareLibrary(String mNum, String department) {
        return operatorProblemMapper.upWareLibrary(mNum, department);
    }

    @Override
    public int upWareLibKW(String mNum, String ps_name, String department, String coCodice) {
        return operatorProblemMapper.upWareLibKW(mNum, ps_name, department, coCodice);
    }

    @Override
    public String getPN(int laId) {
        return operatorProblemMapper.getPN(laId);
    }

    @Override
    public int getR(String ps_name2) {
        return operatorProblemMapper.getR(ps_name2);
    }

    @Override
    public int getU(String userName) {
        return operatorProblemMapper.getU(userName);
    }

    @Override
    public int getE1(String ERP_Code) {
        return operatorProblemMapper.getE1(ERP_Code);
    }

    @Override
    public int getE2(String ERP_Code) {
        return operatorProblemMapper.getE2(ERP_Code);
    }

    @Override
    public Reparti getPart(String userName) {
        return operatorProblemMapper.getPart(userName);
    }

    @Override
    public int getStatusTotal(String ERP_Code, String department) {
        return operatorProblemMapper.getStatusTotal(ERP_Code, department);
    }

    @Override
    public int getStatus2(String ERP_Code, String department) {
        return operatorProblemMapper.getStatus2(ERP_Code, department);
    }

    @Override
    public String getPSname1(String ERP_Code) {
        return operatorProblemMapper.getPSname1(ERP_Code);
    }

    @Override
    public float getQTY2(String mNum, String department) {
        return operatorProblemMapper.getQTY2(mNum, department);
    }

    @Override
    public float getQTY(String ERP_Code, String department, String pSname) {
        return operatorProblemMapper.getQTY(ERP_Code, department, pSname);
    }


    @Override
    public int getSize(String mNum, String department) {
        return operatorProblemMapper.getSize(mNum, department);
    }

    @Override
    public int insertWareLibrary(WareLibrary wareLibrary) {
        return operatorProblemMapper.insertWareLibrary(wareLibrary);
    }

    @Override
    public int upWareLibrary1(WareLibrary wareLibrary) {
        return operatorProblemMapper.upWareLibrary1(wareLibrary);
    }

    @Override
    public int getWLKtotal(String mNum, String ps_name2, String coCodice, String department) {
        return operatorProblemMapper.getWLKtotal(mNum, ps_name2, coCodice, department);
    }

    @Override
    public int insertInfo1(WareLibKW wareLibKW) {
        return operatorProblemMapper.insertInfo1(wareLibKW);
    }

    @Override
    public int updateWLK(WareLibKW wareLibKW) {
        return operatorProblemMapper.updateWLK(wareLibKW);
    }

    @Override
    public OLSingle getOLSingle(String ERP_Code) {
        return operatorProblemMapper.getOLSingle(ERP_Code);
    }

    @Override
    public Lavori getLavori(int laId) {
        return operatorProblemMapper.getLavori(laId);
    }

    @Override
    public int getSDCount(int laId, int osId, String ERP_Code) {
        return operatorProblemMapper.getSDCount(laId, osId, ERP_Code);
    }

    @Override
    public int insertSczbDj(SczbDj sczbDj) {
        return operatorProblemMapper.insertSczbDj(sczbDj);
    }

    @Override
    public int upSczbDj(SczbDj sczbDj) {
        return operatorProblemMapper.upSczbDj(sczbDj);
    }

    @Override
    public int selectCount1(int laId) {
        return operatorProblemMapper.selectCount1(laId);
    }

    @Override
    public int selectCount2(int laId) {
        return operatorProblemMapper.selectCount2(laId);
    }

    @Override
    public int upLavori1(int laId) {
        return operatorProblemMapper.upLavori1(laId);
    }

    @Override
    public int upLavori2(int laId) {
        return operatorProblemMapper.upLavori2(laId);
    }

    @Override
    public String getPici(String single_No) {
        return operatorProblemMapper.getPici(single_No);
    }

    @Override
    public Map<String, String> getPociAll(String pici, String single_No) {
        return operatorProblemMapper.getPociAll(pici, single_No);
    }

    @Override
    public Map<String, String> getPociAll1(String single_No) {
        return operatorProblemMapper.getPociAll1(single_No);
    }


    @Override
    public List<Map<String, Object>> getList1(String single_No) {
        return operatorProblemMapper.getList1(single_No);
    }

    @Override
    public int getOsId(String single_No) {
        return operatorProblemMapper.getOsId(single_No);
    }

    @Override
    public String getOperator2(int laId) {
        return operatorProblemMapper.getOperator2(laId);
    }

    @Override
    public int getCountState(int laId, int osId) {
        return operatorProblemMapper.getCountState(laId, osId);
    }

    @Override
    public String getCstatus(int laId, int osId) {
        return operatorProblemMapper.getCstatus(laId, osId);
    }

    @Override
    public int getCountZize1(int laId, int osId) {
        return operatorProblemMapper.getCountZize1(laId, osId);
    }

    @Override
    public String getCJUser(int laId, int osId) {
        return operatorProblemMapper.getCJUser(laId, osId);
    }

    @Override
    public String getDate(int laId, int osId) {
        return operatorProblemMapper.getDate(laId, osId);
    }

    @Override
    public List<Map<String, String>> getMap(int laId, int osId) {
        return operatorProblemMapper.getMap(laId, osId);
    }


    @Override
    public int getOutCount(int laId) {
        return operatorProblemMapper.getOutCount(laId);
    }

    @Override
    public String getO(int laId) {
        return operatorProblemMapper.getO(laId);
    }


    @Override
    public Map<String, Object> getReshlt(int laId, String single_No) {
        return operatorProblemMapper.getReshlt(laId, single_No);
    }


    @Override
    public int getLac(int laId) {
        return operatorProblemMapper.getLac(laId);
    }

    @Override
    public Map<String, String> getName(int laId) {
        return operatorProblemMapper.getName(laId);
    }

    @Override
    public int getLaIdOld(String maCodice) {
        return operatorProblemMapper.getLaIdOld(maCodice);
    }


    @Override
    public String getArUdm2(int laIdOld) {
        return operatorProblemMapper.getArUdm2(laIdOld);
    }

    @Override
    public String getArUdm3(int laId) {
        return operatorProblemMapper.getArUdm3(laId);
    }

    @Override
    public int getCount1(String olCodice, int lac) {
        return operatorProblemMapper.getCount1(olCodice, lac);
    }

    @Override
    public int getCount2(int laIdOld) {
        return operatorProblemMapper.getCount2(laIdOld);
    }

    @Override
    public int getStatus(int laIdOld) {
        return operatorProblemMapper.getStatus(laIdOld);
    }

    @Override
    public int getSpcMark(String maCodice) {
        return operatorProblemMapper.getSpcMark(maCodice);
    }


    @Override
    public int getCount3(int laId) {
        return operatorProblemMapper.getCount3(laId);
    }

    @Override
    public int getCount4(int laId) {
        return operatorProblemMapper.getCount4(laId);
    }

    @Override
    public int getCount5(int laId) {
        return operatorProblemMapper.getCount5(laId);
    }

    @Override
    public int getCount6(int laId) {
        return operatorProblemMapper.getCount6(laId);
    }

    @Override
    public int getCount7(int laId) {
        return operatorProblemMapper.getCount7(laId);
    }

    @Override
    public int getLaStatus(int laId) {
        return operatorProblemMapper.getLaStatus(laId);
    }

    @Override
    public int upLa1(String userId, int laId) {
        return operatorProblemMapper.upLa1(userId, laId);
    }

    @Override
    public int upLa2(String userId, int laId) {
        return operatorProblemMapper.upLa2(userId, laId);
    }

    @Override
    public int upLa3(int laId, String userId) {
        return operatorProblemMapper.upLa3(laId, userId);
    }

    @Override
    public List<Map<String, Object>> getInfo(int laId) {
        return operatorProblemMapper.getInfo(laId);
    }

    @Override
    public String getMc(int laId) {
        return operatorProblemMapper.getMc(laId);
    }

    @Override
    public int getGf(String maCodice) {
        return operatorProblemMapper.getGf(maCodice);
    }

    @Override
    public int getCount8(int gfId) {
        return operatorProblemMapper.getCount8(gfId);
    }

    @Override
    public int insertInfo(SGroupShiftLaLL sGroupShiftLaLL) {
        return operatorProblemMapper.insertInfo(sGroupShiftLaLL);
    }

    @Override
    public String selectOlCodice(int laId) {
        return operatorProblemMapper.selectOlCodice(laId);
    }

    @Override
    public int getCount9(int laId) {
        return operatorProblemMapper.getCount9(laId);
    }

    @Override
    public int insertInfo2(int laId, String olCodice) {
        return operatorProblemMapper.insertInfo2(laId, olCodice);
    }

    @Override
    public int getCount10(int laId) {
        return operatorProblemMapper.getCount10(laId);
    }

    @Override
    public int insertInfo3(int laId, String olCodice) {
        return operatorProblemMapper.insertInfo3(laId, olCodice);
    }

    @Override
    public int deleteLaid() {
        return operatorProblemMapper.deleteLaid();
    }

    @Override
    public String selectMaCodice(int laId) {
        return operatorProblemMapper.selectMaCodice(laId);
    }

    @Override
    public int getCount11(int laId, String maCodice) {
        return operatorProblemMapper.getCount11(laId, maCodice);
    }

    @Override
    public int insertInfo4(int laId, String maCodice) {
        return operatorProblemMapper.insertInfo4(laId, maCodice);
    }

    @Override
    public int updateMes(int laId, String maCodice) {
        return operatorProblemMapper.updateMes(laId, maCodice);
    }


    @Override
    public int getCount12(int laId) {
        return operatorProblemMapper.getCount12(laId);
    }

    @Override
    public int upLaStatus(int laId) {
        return operatorProblemMapper.upLaStatus(laId);
    }

    @Override
    public int upOrdiniDiLavoro(int laId) {
        return operatorProblemMapper.upOrdiniDiLavoro(laId);
    }

    @Override
    public String getMaCodice(int laId) {
        return operatorProblemMapper.getMaCodice(laId);
    }

    @Override
    public int getCount13(String maCodice) {
        return operatorProblemMapper.getCount13(maCodice);
    }

    @Override
    public int getGfId(String maCodice) {
        return operatorProblemMapper.getGfId(maCodice);
    }

    @Override
    public int getCount14(int gfId) {
        return operatorProblemMapper.getCount14(gfId);
    }

    @Override
    public int insSGroupShiftLa(int gfId, int laId) {
        return operatorProblemMapper.insSGroupShiftLa(gfId, laId);
    }

    @Override
    public int upSGroupShiftLa(int gfId) {
        return operatorProblemMapper.upSGroupShiftLa(gfId);
    }

    @Override
    public int upSGroupShiftLaLL(int laId) {
        return operatorProblemMapper.upSGroupShiftLaLL(laId);
    }

    @Override
    public int insSGroupShiftLa1(int laId) {
        return operatorProblemMapper.insSGroupShiftLa1(laId);
    }

    @Override
    public int upSGroupShiftLaLL1(int laId) {
        return operatorProblemMapper.upSGroupShiftLaLL1(laId);
    }


    @Override
    public int getCount15(int laId) {
        return operatorProblemMapper.getCount15(laId);
    }

    @Override
    public float gettime1(int laId) {
        return operatorProblemMapper.gettime1(laId);
    }

    @Override
    public float gettime2(int laId) {
        return operatorProblemMapper.gettime2(laId);
    }

    @Override
    public float gettime3(int laId) {
        return operatorProblemMapper.gettime3(laId);
    }

    @Override
    public int getFGTimes(int laId) {
        return operatorProblemMapper.getFGTimes(laId);
    }

    @Override
    public List<Map<String, Object>> selBG(Map<String, Object> map) {
        return operatorProblemMapper.selBG(map);
    }

    @Override
    public List<Map<String, Object>> selGs(int laId) {
        return operatorProblemMapper.selGs(laId);
    }

    @Override
    public int getCount16(int laId) {
        return operatorProblemMapper.getCount16(laId);
    }

    @Override
    public int getCount17(int fg_times, int laId, int os_id) {
        return operatorProblemMapper.getCount17(fg_times, laId, os_id);
    }

    @Override
    public int getCount18(int fg_times, int laId, int os_id) {
        return operatorProblemMapper.getCount18(fg_times, laId, os_id);
    }

    @Override
    public List<Map<String, String>> getMen(String maCodice) {
        return operatorProblemMapper.getMen(maCodice);
    }

    @Override
    public List<Map<String, Object>> getPSnameSel(String deparment) {
        return operatorProblemMapper.getPSnameSel(deparment);
    }

    @Override
    public int getKY() {
        return operatorProblemMapper.getKY();
    }

    @Override
    public int selLaTime(int laId) {
        return operatorProblemMapper.selLaTime(laId);
    }

    @Override
    public int getCount19(int laId) {
        return operatorProblemMapper.getCount19(laId);
    }

    @Override
    public List<Map<String, Object>> getPSnameSel1(String deparment, String psN) {
        return operatorProblemMapper.getPSnameSel1(deparment, psN);
    }

    @Override
    @DS("master")
    public int insErrorLog(int laId, String userName, String single_No, String errorContent) {
        return operatorProblemMapper.insErrorLog(laId, userName, single_No, errorContent);
    }

    @Override
    public int getCount20(String ps_name) {
        return operatorProblemMapper.getCount20(ps_name);
    }

    @Override
    public int getCount21(String userName) {
        return operatorProblemMapper.getCount21(userName);
    }

    @Override
    public int getCount22(String ERP_Code) {
        return operatorProblemMapper.getCount22(ERP_Code);
    }

    @Override
    public int getCount23(String ERP_Code) {
        return operatorProblemMapper.getCount23(ERP_Code);
    }


    @Override
    public int selSumW(String ERP_Code, String department) {
        return operatorProblemMapper.selSumW(ERP_Code, department);
    }

    @Override
    public int selWsStatus(String ERP_Code, String department) {
        return operatorProblemMapper.selWsStatus(ERP_Code, department);
    }

    @Override
    public String selPsName1(String ERP_Code) {
        return operatorProblemMapper.selPsName1(ERP_Code);
    }

    @Override
    public int selQty(String ERP_Code, String department, String psName1) {
        return operatorProblemMapper.selQty(ERP_Code, department, psName1);
    }

    @Override
    public int selNumOut(String mNum, String department) {
        return operatorProblemMapper.selNumOut(mNum, department);
    }

    @Override
    public int inserWareStorage(String mNum, String userName, String psName1, String ERP_Code, String coCodice, String department, String olCodice) {
        return operatorProblemMapper.inserWareStorage(mNum, userName, psName1, ERP_Code, coCodice, department, olCodice);
    }

    @Override
    public int updaIs(String mNum, String ps_name1, String department, String ERP_Code) {
        return operatorProblemMapper.updaIs(mNum, ps_name1, department, ERP_Code);
    }

    @Override
    public int inserWareStorager(String mNum, String userName, String psName1, String ERP_Code, String coCodice, String department, String olCodice) {
        return operatorProblemMapper.inserWareStorager(mNum, userName, psName1, ERP_Code, coCodice, department, olCodice);
    }

    @Override
    public int seleWareLibKC(String mNum, String psName1, String department, String ERP_Code) {
        return operatorProblemMapper.seleWareLibKC(mNum, psName1, department, ERP_Code);
    }

    @Override
    public int updaWareLibKC(String mNum, String psName1, String department, String ERP_Code) {
        return operatorProblemMapper.updaWareLibKC(mNum, psName1, department, ERP_Code);
    }

    @Override
    public int inseWareLibKC(String department, String psName1, String mNum, String mNo, String mName, String coCodice, String olCodice, String ERP_Code, String jldw) {
        return operatorProblemMapper.inseWareLibKC(department, psName1, mNum, mNo, mName, coCodice, olCodice, ERP_Code, jldw);
    }

    @Override
    public int insFeedBack(int laId, String sl, String gs, String bgMen, String strBJSingle_No, String userName) {
        return operatorProblemMapper.insFeedBack(laId, sl, gs, bgMen, strBJSingle_No, userName);
    }

    @Override
    public String selFdId(int laId) {
        return operatorProblemMapper.selFdId(laId);
    }

    @Override
    public int selOLLaSingles(int os_id, int laId) {
        return operatorProblemMapper.selOLLaSingles(os_id, laId);
    }

    @Override
    public int insOLLaSingle(int os_id, int laId, String fdId) {
        return operatorProblemMapper.insOLLaSingle(os_id, laId, fdId);
    }

    @Override
    public int update(String fdId, int os_id, int laId) {
        return operatorProblemMapper.update(fdId, os_id, laId);
    }

    @Override
    public int insKYFeedBack(int laId, String sl, String gs, String bgMen, String strBJSingle_No, String userName) {
        return operatorProblemMapper.insKYFeedBack(laId, sl, gs, bgMen, strBJSingle_No, userName);
    }

    @Override
    public int getCount24(int laId) {
        return operatorProblemMapper.getCount24(laId);
    }

    @Override
    public Map<String, Object> selFeedBack(int fdId, String userName) {
        return operatorProblemMapper.selFeedBack(fdId, userName);
    }

    @Override
    public int deleFeedBack(int fdId, String userName) {
        return operatorProblemMapper.deleFeedBack(fdId, userName);
    }

    @Override
    public List<Map<String, Object>> selLJ(String laId) {
        return operatorProblemMapper.selLJ(laId);
    }

    @Override
    public int getCount25(String ERP_Code) {
        return operatorProblemMapper.getCount25(ERP_Code);
    }

    @Override
    public int getCount26(String laId, String ERP_Code) {
        return operatorProblemMapper.getCount26(laId, ERP_Code);
    }

    @Override
    public Map<String, Object> selBDMeaJDCheckConfig(String ERP_Code) {
        return operatorProblemMapper.selBDMeaJDCheckConfig(ERP_Code);
    }

    @Override
    public int insCheckMachineList(String laId, String userName, String ERP_Code, Date LastCheckDate, Date NextCheckDate, String Checkperiod) {
        return operatorProblemMapper.insCheckMachineList(laId, userName, ERP_Code, LastCheckDate, NextCheckDate, Checkperiod);
    }

    @Override
    public int upCheckMachineList(String laId, String ERP_Code) {
        return operatorProblemMapper.upCheckMachineList(laId, ERP_Code);
    }

    @Override
    public int deleteCheckMachineList(String id) {
        return operatorProblemMapper.deleteCheckMachineList(id);
    }

    @Override
    public List<Map<String, Object>> seleSJ(int laId, int os_id) {
        return operatorProblemMapper.seleSJ(laId, os_id);
    }

    @Override
    public int upCheckfirst(int laId) {
        return operatorProblemMapper.upCheckfirst(laId);
    }

    @Override
    public String selecpici(int laId) {
        return operatorProblemMapper.selecpici(laId);
    }

    @Override
    public List<Map<String, Object>> selSql() {
        return operatorProblemMapper.selSql();
    }

    @Override
    public int getCount27(int laId) {
        return operatorProblemMapper.getCount27(laId);
    }

    @Override
    public int getNum(int laId) {
        return operatorProblemMapper.getNum(laId);
    }

    @Override
    public int insLAPartOpInfo(int laId, String JY_Info, int num) {
        return operatorProblemMapper.insLAPartOpInfo(laId, JY_Info, num);
    }

    @Override
    public int selLpid() {
        return operatorProblemMapper.selLpid();
    }

    @Override
    public int insFristCheck(int lp_Id, int os_id, String userName, String checkResult, String resultStatus) {
        return operatorProblemMapper.insFristCheck(lp_Id, os_id, userName, checkResult, resultStatus);
    }

    @Override
    public int iCheckResul(int lp_Id, int os_id, String userName, String checkResult, String resultStatus, int FG_times) {
        return operatorProblemMapper.iCheckResul(lp_Id, os_id, userName, checkResult, resultStatus, FG_times);
    }

    @Override
    public int getCount28(int os_id, int laId) {
        return operatorProblemMapper.getCount28(os_id, laId);
    }

    @Override
    public int instOLLaSingle(int os_id, int laId) {
        return operatorProblemMapper.instOLLaSingle(os_id, laId);
    }

    @Override
    public int getCount29(int lp_Id, int laId) {
        return operatorProblemMapper.getCount29(lp_Id, laId);
    }

    @Override
    public int delFristCheckItem(int lp_Id, int os_id) {
        return operatorProblemMapper.delFristCheckItem(lp_Id, os_id);
    }

    @Override
    public int delFristCheck(int lp_Id, int os_id) {
        return operatorProblemMapper.delFristCheck(lp_Id, os_id);
    }

    @Override
    public int delLAPartOpInfo(int lp_Id, int laId) {
        return operatorProblemMapper.delLAPartOpInfo(lp_Id, laId);
    }

    @Override
    public int delOLLaSingle(int os_id, int laId) {
        return operatorProblemMapper.delOLLaSingle(os_id, laId);
    }

    @Override
    public String selLastatu(int laId) {
        return operatorProblemMapper.selLastatu(laId);
    }

    @Override
    public int getCount30(int lp_id, int os_id) {
        return operatorProblemMapper.getCount30(lp_id, os_id);
    }

    @Override
    public int instFristCheck(int lp_id, int os_id, String userName, String fcs_Info, String fcs_Result, String fcs_status, String fcs_symbol) {
        return operatorProblemMapper.instFristCheck(lp_id, os_id, userName, fcs_Info, fcs_Result, fcs_status, fcs_symbol);
    }

    @Override
    public int getCount31(int lp_id, int os_id) {
        return operatorProblemMapper.getCount31(lp_id, os_id);
    }

    @Override
    public int instCheckResult(int lp_id, int os_id, String userName, String fcs_Info, String fcs_Result, String fcs_status, String fcs_symbol) {
        return operatorProblemMapper.instCheckResult(lp_id, os_id, userName, fcs_Info, fcs_Result, fcs_status, fcs_symbol);
    }

    @Override
    public int updaCheckResult(String fcs_Info, String fcs_Result, String fcs_status, String fcs_symbol, int lp_id, int os_id) {
        return operatorProblemMapper.updaCheckResult(fcs_Info, fcs_Result, fcs_status, fcs_symbol, lp_id, os_id);
    }

    @Override
    public int updatFristCheck(String fcs_Info, String fcs_Result, String fcs_status, String fcs_symbol, int lp_id, int os_id) {
        return operatorProblemMapper.updatFristCheck(fcs_Info, fcs_Result, fcs_status, fcs_symbol, lp_id, os_id);
    }

    @Override
    public int seOLLaSingle(int os_id, int laId) {
        return operatorProblemMapper.seOLLaSingle(os_id, laId);
    }

    @Override
    public int inOLLaSingle(int os_id, int laId) {
        return operatorProblemMapper.inOLLaSingle(os_id, laId);
    }

//    @Override
//    public int getCount32(Map<String, Object> map) {
//        return operatorProblemMapper.getCount32( map);
//    }
    //------------------------------------------------------------------

    @Override
    public List<OLLaSingle> selOLLaSingle(int laId, int os_id) {
        return operatorProblemMapper.selOLLaSingle(laId, os_id);
    }

    @Override
    public int updaLavori(int laId) {
        return operatorProblemMapper.updaLavori(laId);
    }

    @Override
    public int getCount01(int laId, int os_id) {
        return operatorProblemMapper.getCount01(laId, os_id);
    }

    @Override
    public int inserOLLaSingle(int laId, int os_id) {
        return operatorProblemMapper.inserOLLaSingle(laId, os_id);
    }

    @Override
    public int updatOLLaSingle(int laId, int os_id) {
        return operatorProblemMapper.updatOLLaSingle(laId, os_id);
    }

    @Override
    public int selFGtimes(int laId, int os_id) {
        return operatorProblemMapper.selFGtimes(laId, os_id);
    }

    @Override
    public List<Map<String, Object>> selSubMinistry(int os_id, int FG_times, int laId) {
        return operatorProblemMapper.selSubMinistry(os_id, FG_times, laId);
    }

    @Override
    public int inseCheckResult(int lp_Id, int os_id, String userName, String checkResult, String resultStatus, int FG_times) {
        return operatorProblemMapper.inseCheckResult(lp_Id, os_id, userName, checkResult, resultStatus, FG_times);
    }

    @Override
    public int sOL_La_Single(int os_id, int laId, int FG_times) {
        return operatorProblemMapper.sOL_La_Single(os_id, laId, FG_times);
    }

    @Override
    public int deCheckResultItem(int lp_Id, int os_id) {
        return operatorProblemMapper.deCheckResultItem(lp_Id, os_id);
    }

    @Override
    public int deCheckResult(int lp_Id, int os_id, int FG_times) {
        return operatorProblemMapper.deCheckResult(lp_Id, os_id, FG_times);
    }

    @Override
    public int deLAPartOpInfo(int lp_Id, int laId) {
        return operatorProblemMapper.deLAPartOpInfo(lp_Id, laId);
    }

    @Override
    public int getCount33(int lp_id, int os_id, int FG_times) {
        return operatorProblemMapper.getCount33(lp_id, os_id, FG_times);
    }

    @Override
    public int insertCheckResult(int lp_id, int os_id, String cs_Info, String cs_Result, String cs_status, String userName, String cs_symbol, int FG_times) {
        return operatorProblemMapper.insertCheckResult(lp_id, os_id, cs_Info, cs_Result, cs_status, userName, cs_symbol, FG_times);
    }

    @Override
    public int updateCheckResult(String cs_Info, String cs_Result, String cs_status, String cs_symbol, int lp_id, int os_id, int FG_times) {
        return operatorProblemMapper.updateCheckResult(cs_Info, cs_Result, cs_status, cs_symbol, lp_id, os_id, FG_times);
    }

    @Override
    public int selOLLaSingl(int os_id, int laId) {
        return operatorProblemMapper.selOLLaSingl(os_id, laId);
    }

    @Override
    public int insertOLLaSingle(int os_id, int laId) {
        return operatorProblemMapper.insertOLLaSingle(os_id, laId);
    }

    @Override
    public int updateOLLaSingle(int os_id, int laId) {
        return operatorProblemMapper.updateOLLaSingle(os_id, laId);
    }

    @Override
    public int upUnqualifiedList(int laId, int os_id) {
        return operatorProblemMapper.upUnqualifiedList(laId, os_id);
    }

    @Override
    public List<Integer> selOLSingle(String ol_codice, int laId) {
        return operatorProblemMapper.selOLSingle(ol_codice, laId);
    }

    @Override
    public int insWriteOSID(int laId, String osid) {
        return operatorProblemMapper.insWriteOSID(laId, osid);
    }

    @Override
    public List<Map<String, Object>> selectosid(@Param("laId") int laId){
        return operatorProblemMapper.selectosid(laId);
    }

    @Override
    public int selectosidone(@Param("laId") int laId){ return operatorProblemMapper.selectosidone(laId);}

    @Override
    public int getCount34(int laId, int FG_times) {
        return operatorProblemMapper.getCount34(laId, FG_times);
    }

    @Override
    public int getCount35(int laId) {
        return operatorProblemMapper.getCount35(laId);
    }

    @Override
    public int getCount36(int laId, int FG_times, int os_id) {
        return operatorProblemMapper.getCount36(laId, FG_times, os_id);
    }

    @Override
    public int upOLLaSinglea(int os_id, int laId) {
        return operatorProblemMapper.upOLLaSinglea(os_id, laId);
    }

    @Override
    public int upOLLaSingleb(int os_id, int laId) {
        return operatorProblemMapper.upOLLaSingleb(os_id, laId);
    }

    @Override
    public int upLavoria(int laId) {
        return operatorProblemMapper.upLavoria(laId);
    }

    @Override
    public int getCount37(int laId) {
        return operatorProblemMapper.getCount37(laId);
    }

    @Override
    public int upLavorib(int laId) {
        return operatorProblemMapper.upLavorib(laId);
    }

    @Override
    public int upLavoric(int laId) {
        return operatorProblemMapper.upLavoric(laId);
    }

    @Override
    public String seMacodice(int laId) {
        return operatorProblemMapper.seMacodice(laId);
    }

    @Override
    public int getCount38(String maCodice) {
        return operatorProblemMapper.getCount38(maCodice);
    }

    @Override
    public int seGfid(String maCodice) {
        return operatorProblemMapper.seGfid(maCodice);
    }

    @Override
    public int getCount39(int gf_id) {
        return operatorProblemMapper.getCount39(gf_id);
    }

    @Override
    public int insSGroupShiftLaa(int gf_id) {
        return operatorProblemMapper.insSGroupShiftLaa(gf_id);
    }

    @Override
    public int upSGroupShiftLaa(int gf_id) {
        return operatorProblemMapper.upSGroupShiftLaa(gf_id);
    }

    @Override
    public int seLaidshebeinext(String maCodice) {
        return operatorProblemMapper.seLaidshebeinext(maCodice);
    }

    @Override
    public float seLaCodseq(int laId) {
        return operatorProblemMapper.seLaCodseq(laId);
    }

    @Override
    public int seLaidpicinext(int laId, float la_codseq) {
        return operatorProblemMapper.seLaidpicinext(laId, la_codseq);
    }


    @Override
    public int upTimea(int laIda) {
        return operatorProblemMapper.upTimea(laIda);
    }

    @Override
    public int upTimeb(int laIdb) {
        return operatorProblemMapper.upTimeb(laIdb);
    }

    //--------------------------------------------------------------------------------------
    @Override
    public int getIsPaused(String id) {
        return operatorProblemMapper.getIsPaused(id);
    }

    @Override
    public int insPause(String id, String ma, String sta, String reas, String usernum) {
        return operatorProblemMapper.insPause(id, ma, sta, reas, usernum);
    }

    @Override
    public void upLavoriStat(String sta, String laId) {
        operatorProblemMapper.upLavoriStat(sta, laId);
    }

    @Override
    public int getIsInGroupShift(String maco) {
        return operatorProblemMapper.getIsInGroupShift(maco);
    }

    @Override
    public int getMaxGroupShift(String maco) {
        return operatorProblemMapper.getMaxGroupShift(maco);
    }

    @Override
    public int getCnGroupShiftLa(String gfid) {
        return operatorProblemMapper.getCnGroupShiftLa(gfid);
    }

    @Override
    public int insGfLa(int laId, int gfid) {
        return operatorProblemMapper.insGfLa(laId, gfid);
    }

    @Override
    public int upGfLa(int gfid) {
        return operatorProblemMapper.upGfLa(gfid);
    }

    @Override
    public String getOpcodiecBylaId(Integer laId) {
        return operatorProblemMapper.getOpcodiecBylaId(laId);
    }

    @Override
    public String getOldStaBylaId(String laId) {
        return operatorProblemMapper.getOldStaBylaId(laId);
    }

    @Override
    public int upMacchineLaid(String laId, String maco) {
        return operatorProblemMapper.upMacchineLaid(laId, maco);
    }

    @Override
    public int upLaZThfsj(String laId) {
        return operatorProblemMapper.upLaZThfsj(laId);
    }

    @Override
    public int gettime2CNT(Integer laId) {
        return operatorProblemMapper.gettime2CNT(laId);
    }

    //机加零件配送
    @Override
    public int getlaId(@Param("laId") Integer laId){return operatorProblemMapper.getlaId(laId);}
    @Override
    public int getrcId(@Param("laId") Integer laId){return operatorProblemMapper.getrcId(laId);}
    @Override
    public int getTotalPre(@Param("laid") Integer laid,@Param("rcid") Integer rcid){return operatorProblemMapper.getTotalPre(laid, rcid);}
    @Override
    public IPage<DispatchJjModel> getdispatchJjInfo(Page<DispatchJjModel> page, @Param("laid") Integer laid,@Param("rcid") Integer rcid) {
        return operatorProblemMapper.getdispatchJjInfo(page, laid, rcid);
    }
    @Override
    public List<DispatchJjModel> getdispatchJjInfoPre(@Param("laid") Integer laid,@Param("rcid") Integer rcid,@Param("startNum") Integer startNum,
                                                      @Param("endNum") Integer endNum){
        return  operatorProblemMapper.getdispatchJjInfoPre(laid, rcid,startNum,endNum);
    }
    @Override
    public int countPsMain(@Param("laId") Integer laId,@Param("pstype") String pstype){return operatorProblemMapper.countPsMain(laId,pstype);}
    @Override
    public String selectPsMainpsCodeold(@Param("laId") Integer laId,@Param("pstype") String pstype){return  operatorProblemMapper.selectPsMainpsCodeold(laId, pstype);}
    @Override
    public int countPsItem(@Param("laId") Integer laId,@Param("pstype") String pstype){return operatorProblemMapper.countPsItem(laId,pstype);}
    @Override
    public Integer selectPsMainId(@Param("psCode") String psCode){return operatorProblemMapper.selectPsMainId(psCode);}
    @Override
    public int countPsItemarUdm2(@Param("Id") Integer Id,@Param("arUdm2") String arUdm2,@Param("drawno") String drawno){
        return  operatorProblemMapper.countPsItemarUdm2(Id, arUdm2, drawno);
    }
    @Override
    public Integer countPsItemarUdm2Qt(@Param("laId") Integer laId,@Param("arUdm2") String arUdm2,@Param("drawno") String drawno){
        return  operatorProblemMapper.countPsItemarUdm2Qt(laId, arUdm2, drawno);
    }
    @Override
    public int insPSListMain(@Param("laId") int laId,@Param("psCode") String psCode,
                      @Param("userName") String userName, @Param("pstype") String pstype){
        return operatorProblemMapper.insPSListMain(laId, psCode,userName, pstype);
    }
    @Override
    public int insPSListItem(@Param("Id") int Id,@Param("dbQtanec") int dbQtanec,
                      @Param("userName") String userName,@Param("arUdm2") String arUdm2,
                      @Param("laId") int laId,@Param("arDesart") String arDesart,@Param("materialSpec") String materialSpec,
                      @Param("qtyPs") int qtyPs,@Param("drawno") String drawno,@Param("bomCLPH") String bomCLPH, @Param("pstype") String pstype){
        return operatorProblemMapper.insPSListItem(Id, dbQtanec, userName, arUdm2, laId, arDesart, materialSpec, qtyPs, drawno, bomCLPH,pstype);
    }
    @Override
    public int upPSListItemdate(@Param("qtyPs") int qtyPs,@Param("Id") Integer Id,@Param("arUdm2") String arUdm2,@Param("drawno") String drawno){return operatorProblemMapper.upPSListItemdate(qtyPs,Id,arUdm2,drawno);}
    @Override
    public String selectPsMainpsCode(){return  operatorProblemMapper.selectPsMainpsCode();}
    @Override
    public int upPSItemps(@Param("laId") Integer laId){return operatorProblemMapper.upPSItemps(laId);}
    @Override
    public int upPsMainps(@Param("laId") Integer laId){return operatorProblemMapper.upPsMainps(laId);}
    @Override
    public int deletePSItemps(@Param("Id") int Id){return operatorProblemMapper.deletePSItemps(Id);}

    //刀工具配送
    @Override
    public List<DispatchDgjModel> getdispatchDgjInfolaid(@Param("laId") Integer laId,@Param("startNum") Integer startNum,
                                                         @Param("endNum") Integer endNum){
        return operatorProblemMapper.getdispatchDgjInfolaid(laId,startNum,endNum);
    }
    @Override
    public int getdispatchDgjInfolaidtotal(@Param("laId") Integer laId){
        return operatorProblemMapper.getdispatchDgjInfolaidtotal(laId);
    }
    @Override
    public List<DispatchDgjModel> getdispatchDgjInfoque(@Param("dgjSearchModel") DgjSearchModel dgjSearchModel){
        return  operatorProblemMapper.getdispatchDgjInfoque(dgjSearchModel);
    }
    @Override
    public int getdispatchDgjInfoquetotal(@Param("dgjSearchModel") DgjSearchModel dgjSearchModel){
        return operatorProblemMapper.getdispatchDgjInfoquetotal(dgjSearchModel);
    }
    @Override
    public int insLAFAFM(@Param("laId") Integer laId,@Param("arCodice") String arCodice,
                         @Param("Qtyps") int Qtyps,@Param("userName") String userName){
        return  operatorProblemMapper.insLAFAFM(laId, arCodice, Qtyps, userName);
    }
    @Override
    public List<DispatchJjModel> getdispatchDgjInfoPre(@Param("laId") Integer laId,@Param("startNum") Integer startNum,
                                                       @Param("endNum") Integer endNum){
        return operatorProblemMapper.getdispatchDgjInfoPre(laId,startNum,endNum);
    }
    @Override
    public int getDgjTotalPre(@Param("laId") Integer laId){
        return operatorProblemMapper.getDgjTotalPre(laId);
    }
//    @Override
//    public List<DispatchDgjModel> getdispatchDgjInfo(@Param("DgjSearchModel") DgjSearchModel dgjSearchModel){
//        return operatorProblemMapper.getdispatchDgjInfo(dgjSearchModel);
//    }
//    @Override
//    public int getdispatchDgjInfototal(@Param("DgjSearchModel") DgjSearchModel dgjSearchModel){
//        return operatorProblemMapper.getdispatchDgjInfototal(dgjSearchModel);
//    }

    //保存为模板
    @Override
    public String selectarCodice(@Param("laId") Integer laId){ return operatorProblemMapper.selectarCodice(laId);}
    @Override
    public String selectcpFlag(@Param("laId") Integer laId){ return operatorProblemMapper.selectcpFlag(laId);}
    @Override
    public String selectlaCodseq(@Param("laId") Integer laId){ return operatorProblemMapper.selectlaCodseq(laId);}
    @Override
    public String selectopCodice(@Param("laId") Integer laId){ return operatorProblemMapper.selectopCodice(laId);}
    @Override
    public int selectCounttemp(@Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,
                         @Param("laCodseq") String laCodseq,@Param("opCodice") String opCodice){
        return operatorProblemMapper.selectCounttemp(arCodice, cpFlag, laCodseq, opCodice);
    }
    @Override
    public int delTemp(@Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,@Param("laCodseq") String laCodseq,
                 @Param("opCodice") String opCodice){
        return operatorProblemMapper.delTemp(arCodice, cpFlag, laCodseq, opCodice);
    }
    @Override
    public int insTemp(@Param("JYInfo") String JYInfo,@Param("userName") String userName,@Param("cLaCodseq") String cLaCodseq,
                       @Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,@Param("laCodseq") String laCodseq,
                       @Param("opCodice") String opCodice,@Param("counta") String counta){
        return  operatorProblemMapper.insTemp(JYInfo, userName, cLaCodseq, arCodice, cpFlag, laCodseq, opCodice, counta);
    }
    @Override
    public int delOldInfo(@Param("laId") Integer laId){ return operatorProblemMapper.delOldInfo(laId);}
    @Override
    public int delCheckResult(@Param("os_id") Integer os_id){ return operatorProblemMapper.delCheckResult(os_id);}
    @Override
    public  int selectCounttemp1(@Param("laId") Integer laId){ return operatorProblemMapper.selectCounttemp1(laId);}
    @Override
    public String selectJYInfo(@Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,
                               @Param("laCodseq") String laCodseq,@Param("opCodice") String opCodice,@Param("counta") String counta){
        return operatorProblemMapper.selectJYInfo(arCodice, cpFlag, laCodseq, opCodice, counta);
    }
    @Override
    public int selectMaxnum(@Param("laId") Integer laId){ return operatorProblemMapper.selectMaxnum(laId);}
    @Override
    public int insLAPartOpInfonew(@Param("laId") Integer laId,@Param("JYInfo") String JYInfo,
                                  @Param("num") Integer num,@Param("userName") String userName){
        return operatorProblemMapper.insLAPartOpInfonew(laId, JYInfo, num, userName);
    }
    @Override
    public int selectLAPartOpInid(@Param("laId") Integer laId,@Param("JYInfo") String JYInfo,
                                  @Param("num") Integer num,@Param("userName") String userName){
        return operatorProblemMapper.selectLAPartOpInid(laId, JYInfo, num, userName);
    }
    @Override
    public   int insCheckResultnew(@Param("lpId") Integer lpId,@Param("os_id") Integer os_id,@Param("userName") String userName,
                                   @Param("checkResult") String checkResult,@Param("FGtimes") Integer FGtimes){
        return operatorProblemMapper.insCheckResultnew(lpId, os_id, userName, checkResult, FGtimes);
    }
    @Override
    public int insOLLaSinglenew(@Param("os_id") Integer os_id,@Param("laId") Integer laId,@Param("FGtimes") Integer FGtimes){
        return operatorProblemMapper.insOLLaSinglenew(os_id, laId, FGtimes);
    }


}
