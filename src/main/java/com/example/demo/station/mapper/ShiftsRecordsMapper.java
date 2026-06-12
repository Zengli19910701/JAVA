package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.station.entity.OrdiniDiLavoro;
import com.example.demo.station.model.FSearchModel;
import com.example.demo.station.model.ShiftsRecordsModel;
import com.example.demo.station.model.hourQueryModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface ShiftsRecordsMapper extends BaseMapper<OrdiniDiLavoro> {

    List<Map<String, Object>> getaa();

    //int intoAA();

//    int intoAB();

    List<ShiftsRecordsModel> selectAll(@Param("userName") String userName, @Param("tplidt") List<String> tplidt);

    List<ShiftsRecordsModel> selectAll2(@Param("userName") String userName);

//    int dropAA();
//
//    int dropAB();

//    int selectdiMatricoBegin(@Param("userName") String userName);

//    Map<String, Object> selectUserAndGfid(@Param("maCodice") String maCodice);

    int count1(@Param("maCodice") String maCodice);

    int upsf(@Param("diMatricoBegin") String diMatricoBegin, @Param("maCodice") String maCodice);

    int upsr(@Param("diMatricoBegin") String diMatricoBegin, @Param("user") String user);

    int upsl(@Param("gfIdF") String gfIdF);

    int upsll(@Param("gfIdF") String gfIdF);

//    int inssr(@Param("banzu") String banzu, @Param("diMatricoBegin") Integer diMatricoBegin);

    String selectindentity(@Param("banzu") String banzu, @Param("diMatricoBegin") String diMatricoBegin);

    int inssf(@Param("grId") String grId, @Param("maCodice") String maCodice,
              @Param("banzu") String banzu, @Param("diMatricoBegin") String diMatricoBegin, @Param("userName") String userName);

    String selectLaid(@Param("maCodice") String maCodice);

//    int inssl(@Param("gfId") String gfId, @Param("laId") String laId);

    int inssll(@Param("gfId") String gfId, @Param("maCodice") String maCodice);

//    Integer selectuserLogin(@Param("userName") String userName);

    //String getdate();

    Map<String, String> selectGD(@Param("gfId") String gfId);

    Map<String, Object> selesctUGM(@Param("gfId") String gfId);

    int count2(@Param("maCodice") String maCodice);

    int upsfe(@Param("userLogin") String userLogin, @Param("maCodice") String maCodice);

    int upsre(@Param("userLogin") String userLogin, @Param("user") String user);

    int upsle(@Param("gfIdF") String gfIdF);

    int upslle(@Param("gfIdF") String gfIdF);

//    int inssfe(@Param("gfId") String gfId, @Param("diMatricoJoin") String diMatricoJoin);

    String getgfid(@Param("userName") String userName, @Param("maCodice") String maCodice, @Param("tplidt") List<String> tplidt);

    List<Map<String, String>> macodic1(@Param("userName") String userName, @Param("maCodice") String maCodice);

    List<Map<String, String>> macodic2(@Param("gfId") String gfId, @Param("maCodice") String maCodice);

    List<Map<String, String>> selectuserlist(@Param("maCodice") String maCodice);

    List<Map<String, String>> selectuserlist1(@Param("maCodice") String maCodice, @Param("userName") String userName);

    int upsfe(@Param("maCodice") String maCodice);

    String getGfid(@Param("grId") String grId);

    int inssfs(@Param("grId") String grId, @Param("maCodice") String maCodice, @Param("banzu") String banzu,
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
               @Param("di_matrico_join") String di_matrico_join);

    int addupsr(@Param("banzu") String banzu, @Param("hidGfid") String hidGfid);

    int addupsf(@Param("maCodice") String maCodice, @Param("banzu") String banzu,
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
                @Param("di_matrico_join") String di_matrico_join, @Param("hidGfid") String hidGfid);

    Map<String, Object> selectone(@Param("gfId") String gfId);

    int getendtime(@Param("gfId") String gfId);


}
