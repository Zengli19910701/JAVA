package com.example.demo.station.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.csicit.ace.dbplus.service.impl.BaseServiceImpl;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.mapper.ShiftsRecordsMapper;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.ShiftsRecordsModel;
import com.example.demo.station.service.IShiftsRecordsService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave1")
public class ShiftsRecordsServiceImpl extends BaseServiceImpl<ShiftsRecordsMapper, OrdiniDiLavoro> implements IShiftsRecordsService {

    @Override
    public List<Map<String, Object>> getaa() {
        return baseMapper.getaa();
    }

//    @Override
//    public int intoAA() {
//        return baseMapper.intoAA();
//    }

//    @Override
//    public int intoAB() {
//        return baseMapper.intoAB();
//    }

    @Override
    public List<ShiftsRecordsModel> selectAll(@Param("userName") String userName, @Param("tplidt") List<String> tplidt) {
        return baseMapper.selectAll(userName, tplidt);
    }

    @Override
    public List<ShiftsRecordsModel> selectAll2(@Param("userName") String userName) {
        return baseMapper.selectAll2(userName);
    }

//    @Override
//    public int dropAA() {
//        return baseMapper.dropAA();
//    }
//
//    @Override
//    public int dropAB() {
//        return baseMapper.dropAB();
//    }

//    @Override
//    public int selectdiMatricoBegin(@Param("userName") String userName) {
//        return baseMapper.selectdiMatricoBegin(userName);
//    }

//    @Override
//    public Map<String, Object> selectUserAndGfid(@Param("maCodice") String maCodice) {
//        return baseMapper.selectUserAndGfid(maCodice);
//    }

    @Override
    public int count1(@Param("maCodice") String maCodice) {
        return baseMapper.count1(maCodice);
    }

    @Override
    public int upsf(@Param("diMatricoBegin") String diMatricoBegin, @Param("maCodice") String maCodice) {
        return baseMapper.upsf(diMatricoBegin, maCodice);
    }

    @Override
    public int upsr(@Param("diMatricoBegin") String diMatricoBegin, @Param("user") String user) {
        return baseMapper.upsr(diMatricoBegin, user);
    }

    @Override
    public int upsl(@Param("gfIdF") String gfIdF) {
        return baseMapper.upsl(gfIdF);
    }

    @Override
    public int upsll(@Param("gfIdF") String gfIdF) {
        return baseMapper.upsll(gfIdF);
    }

//    @Override
//    public int inssr(@Param("banzu") String banzu, @Param("diMatricoBegin") Integer diMatricoBegin) {
//        return baseMapper.inssr(banzu, diMatricoBegin);
//    }

    @Override
    public String selectindentity(@Param("banzu") String banzu, @Param("diMatricoBegin") String diMatricoBegin) {
        return baseMapper.selectindentity(banzu, diMatricoBegin);
    }

    @Override
    public int inssf(@Param("grId") String grId, @Param("maCodice") String maCodice,
                     @Param("banzu") String banzu, @Param("diMatricoBegin") String diMatricoBegin, @Param("userName") String userName) {
        return baseMapper.inssf(grId, maCodice, banzu, diMatricoBegin, userName);
    }

    @Override
    public String selectLaid(@Param("maCodice") String maCodice) {
        return baseMapper.selectLaid(maCodice);
    }

//    @Override
//    public int inssl(@Param("gfId") String gfId, @Param("laId") String laId) {
//        return baseMapper.inssl(gfId, laId);
//    }

    @Override
    public int inssll(@Param("gfId") String gfId, @Param("maCodice") String maCodice) {
        return baseMapper.inssll(gfId, maCodice);
    }

//    @Override
//    public Integer selectuserLogin(@Param("userName") String userName) {
//        return baseMapper.selectuserLogin(userName);
//    }

//    @Override
//    public String getdate() {
//        return baseMapper.getdate();
//    }

    @Override
    public Map<String, String> selectGD(@Param("gfId") String gfId) {
        return baseMapper.selectGD(gfId);
    }

    @Override
    public Map<String, Object> selesctUGM(@Param("gfId") String gfId) {
        return baseMapper.selesctUGM(gfId);
    }

    @Override
    public int count2(@Param("maCodice") String maCodice) {
        return baseMapper.count2(maCodice);
    }

    @Override
    public int upsfe(@Param("userLogin") String userLogin, @Param("maCodice") String maCodice) {
        return baseMapper.upsfe(userLogin, maCodice);
    }

    @Override
    public int upsre(@Param("userLogin") String userLogin, @Param("user") String user) {
        return baseMapper.upsre(userLogin, user);
    }

    @Override
    public int upsle(@Param("gfIdF") String gfIdF) {
        return baseMapper.upsle(gfIdF);
    }

    @Override
    public int upslle(@Param("gfIdF") String gfIdF) {
        return baseMapper.upslle(gfIdF);
    }

//    @Override
//    public int inssfe(@Param("gfId") String gfId, @Param("diMatricoJoin") String diMatricoJoin) {
//        return baseMapper.inssfe(gfId, diMatricoJoin);
//    }

    @Override
    public String getgfid(@Param("userName") String userName, @Param("maCodice") String maCodice, @Param("tplidt") List<String> tplidt) {
        return baseMapper.getgfid(userName, maCodice, tplidt);
    }

    @Override
    public List<Map<String, String>> macodic1(@Param("userName") String userName, @Param("maCodice") String maCodice) {
        return baseMapper.macodic1(userName, maCodice);
    }

    @Override
    public List<Map<String, String>> macodic2(@Param("gfId") String gfId, @Param("maCodice") String maCodice) {
        return baseMapper.macodic2(gfId, maCodice);
    }

    @Override
    public List<Map<String, String>> selectuserlist(@Param("maCodice") String maCodice) {
        return baseMapper.selectuserlist(maCodice);
    }

    @Override
    public List<Map<String, String>> selectuserlist1(@Param("maCodice") String maCodice, @Param("userName") String userName) {
        return baseMapper.selectuserlist1(maCodice, userName);
    }

    @Override
    public int upsfe(@Param("maCodice") String maCodice) {
        return baseMapper.upsfe(maCodice);
    }

    @Override
    public String getGfid(@Param("grId") String grId) {
        return baseMapper.getGfid(grId);
    }

    @Override
    public int inssfs(@Param("grId") String grId, @Param("maCodice") String maCodice, @Param("banzu") String banzu,
                      @Param("diMatricoBegin") String diMatricoBegin, @Param("prepared_process") Integer prepared_process,
                      @Param("prepared_tech") Integer prepared_tech, @Param("half_process") Integer half_process,
                      @Param("fm_is_normal") Integer fm_is_normal, @Param("la_is_rational") Integer la_is_rational,
                      @Param("prepared_card") Integer prepared_card, @Param("conform_dedicatedTool") Integer conform_dedicatedTool,
                      @Param("prepared_cppDocu") Integer prepared_cppDocu, @Param("conform_universalTool") Integer conform_universalTool,
                      @Param("prepared_dedicatedTool") Integer prepared_dedicatedTool, @Param("lastla_is_pass") Integer lastla_is_pass,
                      @Param("prepared_universal") Integer prepared_universal, @Param("zhuangjiaadjust") Integer zhuangjiaadjust,
                      @Param("finished_La_Content") String finished_La_Content, @Param("processingPart_measure") String processingPart_measure,
                      @Param("check_situation") String check_situation, @Param("descri_disqualification") String descri_disqualification,
                      @Param("descri_abnormal") String descri_abnormal, @Param("descri_confirmNo") String descri_confirmNo,
                      @Param("descri_other") String descri_other, @Param("di_matrico_zhuE") String di_matrico_zhuE,
                      @Param("di_matrico_fuE") String di_matrico_fuE, @Param("di_matrico_main") String di_matrico_main,
                      @Param("di_matrico_join") String di_matrico_join) {
        return baseMapper.inssfs(grId, maCodice, banzu, diMatricoBegin, prepared_process, prepared_tech, half_process,
                fm_is_normal, la_is_rational, prepared_card, conform_dedicatedTool, prepared_cppDocu, conform_universalTool,
                prepared_dedicatedTool, lastla_is_pass, prepared_universal, zhuangjiaadjust, finished_La_Content, processingPart_measure,
                check_situation, descri_disqualification, descri_abnormal, descri_confirmNo, descri_other, di_matrico_zhuE, di_matrico_fuE,
                di_matrico_main, di_matrico_join);
    }

    @Override
    public int addupsr(@Param("banzu") String banzu, @Param("hidGfid") String hidGfid) {
        return baseMapper.addupsr(banzu, hidGfid);
    }

    @Override
    public int addupsf(@Param("maCodice") String maCodice, @Param("banzu") String banzu,
                       @Param("prepared_process") Integer prepared_process, @Param("prepared_tech") Integer prepared_tech,
                       @Param("half_process") Integer half_process,
                       @Param("fm_is_normal") Integer fm_is_normal, @Param("la_is_rational") Integer la_is_rational,
                       @Param("prepared_card") Integer prepared_card, @Param("conform_dedicatedTool") Integer conform_dedicatedTool,
                       @Param("prepared_cppDocu") Integer prepared_cppDocu, @Param("conform_universalTool") Integer conform_universalTool,
                       @Param("prepared_dedicatedTool") Integer prepared_dedicatedTool, @Param("lastla_is_pass") Integer lastla_is_pass,
                       @Param("prepared_universal") Integer prepared_universal, @Param("zhuangjiaadjust") Integer zhuangjiaadjust,
                       @Param("finished_La_Content") String finished_La_Content, @Param("processingPart_measure") String processingPart_measure,
                       @Param("check_situation") String check_situation, @Param("descri_disqualification") String descri_disqualification,
                       @Param("descri_abnormal") String descri_abnormal, @Param("descri_confirmNo") String descri_confirmNo,
                       @Param("descri_other") String descri_other, @Param("di_matrico_zhuE") String di_matrico_zhuE,
                       @Param("di_matrico_fuE") String di_matrico_fuE, @Param("di_matrico_main") String di_matrico_main,
                       @Param("di_matrico_join") String di_matrico_join, @Param("hidGfid") String hidGfid) {
        return baseMapper.addupsf(maCodice, banzu, prepared_process, prepared_tech, half_process, fm_is_normal,
                la_is_rational, prepared_card, conform_dedicatedTool, prepared_cppDocu, conform_universalTool,
                prepared_dedicatedTool, lastla_is_pass, prepared_universal, zhuangjiaadjust, finished_La_Content,
                processingPart_measure, check_situation, descri_disqualification, descri_abnormal, descri_confirmNo,
                descri_other, di_matrico_zhuE, di_matrico_fuE, di_matrico_main, di_matrico_join, hidGfid);
    }

    @Override
    public Map<String, Object> selectone(@Param("gfId") String gfId) {
        return baseMapper.selectone(gfId);
    }

    @Override
    public int getendtime(@Param("gfId") String gfId) {
        return baseMapper.getendtime(gfId);
    }


}
