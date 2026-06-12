package com.example.demo.station.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.station.entity.*;
import com.example.demo.station.model.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface OperatorProblemMapper extends BaseMapper<OrdiniDiLavoro> {

    //查询页面所有数据
    List<OperazioniTotalModel> getAllInfoList(@Param("searchModel") SearchModel searchModel);

    //查询总数
    int getTotal(@Param("searchModel") SearchModel searchModel);


    //工艺备注
    String artRemark(@Param("laId") int laId);

    //零件备注
    String partRemark(@Param("laId") int laId);

    //工艺路线
    List<String> artBus(@Param("ol_codice") String ol_codice);

    //派工备注
    String delegateRemark(@Param("laId") int laId);


    //显示界面
    //1，查询部门
    String getdepartment(@Param("userName") String userName);

    //2,查询分类等级
    int getLevel(@Param("userName") String userName);

    //3,查父部门level==5
    String getParentDeperment5(@Param("department") String department);

    //3,查父部门level==4
    String getParentDeperment4(@Param("department") String department);

    //4,查询表格数据
    List<Map<String, String>> totalInfo(@Param("department") String department, @Param("laId") int laId);


    //人员条码失去焦点校验
    List<String> getEmployee(@Param("laId") int laId);

    ///判断单件条码是否正确
    ERPCode getERP(@Param("ERP_Code") String ERP_Code);


    //判断批量条码是否正确
    List<String> barCodeIsTrueB(@Param("ERP_CodeP") String ERP_CodeP);

    //判断批量条码是否正确2
    String barCodeIsTrueB2(@Param("ERP_CodeP") String ERP_CodeP);

    //保存按钮
    //1,查询ol_codice
    String getOlCodice(@Param("laId") int laId);

    //所有的单件数量
    Integer getOlCodiceCount(@Param("ol_codice") String ol_codice);

    //--该工序生产准备好的单件数量
    int getReadyCount(@Param("laId") int laId,
                      @Param("ol_codice") String ol_codice);

    //修改Sczb_Dj_ready
    int upSD(@Param("laId") int laId);

    int upSQ(@Param("laId") int laId);

    //修改Sczb_Dj_ready
    int upSD1(@Param("laId") int laId);

    int upSQ1(@Param("laId") int laId);

    //字段is_checkis_check == "否" 判断是否在库房：搜索有数据表示在库房
    WareLibKW getWareLibKW(@Param("ERP_Code") String ERP_Code);


    /* 出库
     查询库位编码ps_name ，状态（出库/入库/申请退料/已退料）ws_status ，qty数量-->
 */
    List<WareLibKW> getPsName(@Param("ERP_Code") String ERP_Code);

    //查询库位编码和状态库位
    WareStorage getPsNameAanS(@Param("ERP_Code") String ERP_Code, @Param("department") String department);

    //修改控制出库数量
    float getQty(@Param("ERP_Code") String ERP_Code, @Param("department") String department, @Param("ps_name") String ps_name);

    //查询erp数据
    ERPCode getErp(@Param("ERP_Code") String ERP_Code);

    //查库存表数量
    int getWareLibraryCount(@Param("mNum") String mNum, @Param("department") String department);

    //更新库存表数据
    int upWareLibrary(@Param("mNum") String mNum, @Param("department") String department);

    int upWareLibKW(@Param("mNum") String arCodice,
                    @Param("ps_name") String ps_name,
                    @Param("department") String department,
                    @Param("coCodice") String coCodice);

    //获得库位编码
    String getPN(@Param("laId") int laId);

    //库位验证
    int getR(@Param("ps_name2") String ps_name2);

    //员工验证
    int getU(@Param("userName") String userName);

    //erp验证1
    int getE1(@Param("ERP_Code") String ERP_Code);

    //erp验证2
    int getE2(@Param("ERP_Code") String ERP_Code);

    // 查询部门表
    Reparti getPart(@Param("userName") String userName);

    //查询状态
    int getStatusTotal(@Param("ERP_Code") String ERP_Code, @Param("department") String department);

    //复查状态
    int getStatus2(@Param("ERP_Code") String ERP_Code, @Param("department") String department);

    //复查库位
    String getPSname1(@Param("ERP_Code") String ERP_Code);

    //查询出库数量
    float getQTY(@Param("ERP_Code") String ERP_Code, @Param("department") String department, @Param("pSname") String pSname);

    //查询Ware_Library的qty
    float getQTY2(@Param("mNum") String mNum, @Param("department") String department);

    //获取库存表数据
    int getSize(@Param("mNum") String mNum, @Param("department") String department);

    //添加数据
    int insertWareLibrary(@Param("WareLibrary") WareLibrary wareLibrary);

    //更新表数据
    int upWareLibrary1(@Param("wareLibrary") WareLibrary wareLibrary);

    //查询总数
    int getWLKtotal(@Param("mNum") String mNum,
                    @Param("ps_name2") String ps_name2,
                    @Param("coCodice") String coCodice,
                    @Param("department") String department);


    //添加数据
    int insertInfo1(@Param("wareLibKW") WareLibKW wareLibKW);

    //修改数据
    int updateWLK(@Param("wareLibKW") WareLibKW wareLibKW);

    //查询表OL_Single
    OLSingle getOLSingle(@Param("ERP_Code") String ERP_Code);

    //查询表Lavori
    Lavori getLavori(@Param("laId") int laId);

    //查询表Sczb_Dj的count
    int getSDCount(@Param("laId") int laId,
                   @Param("osId") int osId,
                   @Param("ERP_Code") String ERP_Code);

    //添加Sczb_Dj数据
    int insertSczbDj(@Param("sczbDj") SczbDj sczbDj);

    //修改Sczb_Dj
    int upSczbDj(@Param("SczbDj") SczbDj sczbDj);


    //所有需要零件齐套的数量
    int selectCount1(@Param("laId") int laId);

    //已经零件齐套的数量
    int selectCount2(@Param("laId") int laId);

    //修改Lavori
    int upLavori1(@Param("laId") int laId);

    //修改Lavori
    int upLavori2(@Param("laId") int laId);


    //------------------------------------------------------------电子跟道卡：
    //查询pici
    String getPici(@Param("single_No") String single_No);

    //电子跟道卡：
    Map<String, String> getPociAll(@Param("pici") String pici, @Param("single_No") String single_No);

    Map<String, String> getPociAll1(@Param("single_No") String single_No);

    //工序表
    //查询集合
    List<Map<String, Object>> getList1(@Param("single_No") String single_No);

    //查询@os_id
    int getOsId(@Param("single_No") String single_No);

    //查询@operator_2
    String getOperator2(@Param("laId") int laId);

    //查询countc_status
    int getCountState(@Param("laId") int laId, @Param("osId") int osId);

    //查询c_status
    String getCstatus(@Param("laId") int laId, @Param("osId") int osId);

    //查询数据是否存在
    int getCountZize1(@Param("laId") int laId, @Param("osId") int osId);

    //查询@CJ_User
    String getCJUser(@Param("laId") int laId, @Param("osId") int osId);

    //日期@CJ_date
    String getDate(@Param("laId") int laId, @Param("osId") int osId);

    //查询表
    List<Map<String, String>> getMap(@Param("laId") int laId, @Param("osId") int osId);


    //查詢數量Out_factory
    int getOutCount(@Param("laId") int laId);

    //查詢Out_factory
    String getO(@Param("laId") int laId);


    //检验结果
    Map<String, Object> getReshlt(@Param("laId") int laId, @Param("single_No") String single_No);

    //判断是否允许领取
    //当前工序序号
    int getLac(@Param("laId") int laId);

    //获取当前工序设备名称
    Map<String, String> getName(@Param("laId") int laId);

    //获取上一台设备任务编号
    int getLaIdOld(@Param("maCodice") String maCodice);

    //获取上一台设备任务物料编码
    String getArUdm2(@Param("laIdOld") int laIdOld);

    //获取新任务物料编码
    String getArUdm3(@Param("laId") int laId);

    //查询数量
    int getCount1(@Param("olCodice") String olCodice, @Param("lac") int lac);

    int getCount2(@Param("laIdOld") int laIdOld);

    //查询laidold的状态
    int getStatus(@Param("laIdOld") int laIdOld);

    //查询spc_mark
    int getSpcMark(@Param("maCodice") String maCodice);

    //领取
    //1,判断工号是否停工：
    int getCount3(@Param("laId") int laId);

    //判断【准备】按钮中的单件齐套工作是否完成：
    int getCount4(@Param("laId") int laId);

    //3,判断任务是否绑定检验组：
    int getCount5(@Param("laId") int laId);

    //4,判断工序生产配送是否完成：
    int getCount6(@Param("laId") int laId);

    //5,更新任务信息并调用MMC接口
    //5.1 验证设备信息：
    int getCount7(@Param("laId") int laId);

    //5.2 更新任务信息：
    int getLaStatus(@Param("laId") int laId);

    int upLa1(@Param("userId") String userId, @Param("laId") int laId);

    int upLa2(@Param("userId") String userId, @Param("laId") int laId);

    int upLa3(@Param("laId") int laId, @Param("userId") String userId);

    //设备任务状态信息
    List<Map<String, Object>> getInfo(@Param("laId") int laId);

    //5.4更新交接班信息：
    //查询ma_codice
    String getMc(@Param("laId") int laId);

    //查询gf_id
    int getGf(@Param("maCodice") String maCodice);

    //查询数量
    int getCount8(@Param("gfId") int gfId);

    //添加数据
    int insertInfo(@Param("SGroupShiftLaLL") SGroupShiftLaLL sGroupShiftLaLL);

    //5.5生成工序单件信息：
    //查询ol_codice
    String selectOlCodice(@Param("laId") int laId);

    //查询数量
    int getCount9(@Param("laId") int laId);

    //添加数据
    int insertInfo2(@Param("laId") int laId, @Param("olCodice") String olCodice);

    //查询数量
    int getCount10(@Param("laId") int laId);

    //添加数据
    int insertInfo3(@Param("laId") int laId, @Param("olCodice") String olCodice);

    //5.6每领取一条往表中插入数据：
    //删除la_id
    int deleteLaid();

    //查询@macodice
    String selectMaCodice(@Param("laId") int laId);

    //查询数量
    int getCount11(@Param("laId") int laId, @Param("maCodice") String maCodice);

    //添加数据
    int insertInfo4(@Param("laId") int laId, @Param("maCodice") String maCodice);

    //修改数据
    int updateMes(@Param("laId") int laId, @Param("maCodice") String maCodice);


    //判断工号是否停工：
    int getCount12(@Param("laId") int laId);

    //更新任务信息：
    int upLaStatus(@Param("laId") int laId);

    int upOrdiniDiLavoro(@Param("laId") int laId);

    //5.2更新任务信息
    String getMaCodice(@Param("laId") int laId);

    //查询数量
    int getCount13(@Param("maCodice") String maCodice);

    //查询gf_id
    int getGfId(@Param("maCodice") String maCodice);

    //查询数量
    int getCount14(@Param("gfId") int gfId);

    //添加S_GroupShift_La
    int insSGroupShiftLa(@Param("gfId") int gfId, @Param("laId") int laId);

    //修改S_GroupShift_La
    int upSGroupShiftLa(@Param("gfId") int gfId);


    //5.3 更新交接班信息：
    //修改S_GroupShift_La_LL
    int upSGroupShiftLaLL(@Param("laId") int laId);

    //添加S_GroupShift_La
    int insSGroupShiftLa1(@Param("laId") int laId);

    //修改S_GroupShift_La_LL
    int upSGroupShiftLaLL1(@Param("laId") int laId);


    //报工

    //查询数量
    int getCount15(@Param("laId") int laId);

    //查询时间，--已报时间@time2fb_time  --总时间@time3cp_ra_time  --定额时间@time1cp_ra_time
    float gettime1(@Param("laId") int laId);

    float gettime2(@Param("laId") int laId);

    float gettime3(@Param("laId") int laId);

    //查询FG_times
    int getFGTimes(@Param("laId") int laId);

    //查询报工数据
    List<Map<String, Object>> selBG(@Param("map") Map<String, Object> map);

    //报工工时
    List<Map<String, Object>> selGs(@Param("laId") int laId);

    //--获取该工序的检验数
    int getCount16(@Param("laId") int laId);

    //--获取该单件该工序的自检合格数
    int getCount17(@Param("fg_times") int fg_times, @Param("laId") int laId, @Param("os_id") int os_id);

    //--获取该单件该工序的未自检数
    int getCount18(@Param("fg_times") int fg_times, @Param("laId") int laId, @Param("os_id") int os_id);

    //报工人
    List<Map<String, String>> getMen(@Param("maCodice") String maCodice);

    //库位
    List<Map<String, Object>> getPSnameSel(@Param("deparment") String deparment);

    //1.5.1获取跨月工时：（下文称为KY_Rtime）
    int getKY();

    //1.5.2获取工序总工时：总工时= la_qntprv* cp_ra_time（下文称为La_Time）
    int selLaTime(@Param("laId") int laId);

    //1.5.3 判断是否提交了专检：
    int getCount19(@Param("laId") int laId);

    //框2模糊搜索功能
    List<Map<String, Object>> getPSnameSel1(@Param("deparment") String deparment, @Param("psN") String psN);

    //添加错误日志
    int insErrorLog(@Param("laId") int laId, @Param("userName") String userName, @Param("single_No") String single_No, @Param("errorContent") String errorContent);

    //判断库位是否正确
    int getCount20(@Param("ps_name") String ps_name);

    //判断人员是否正确
    int getCount21(@Param("userName") String userName);

    //判断半成品条码
    int getCount22(@Param("ERP_Code") String ERP_Code);

    //判断条码
    int getCount23(@Param("ERP_Code") String ERP_Code);

    //查询sum（ws_status）
    int selSumW(@Param("ERP_Code") String ERP_Code, @Param("department") String department);

    //ws_status
    int selWsStatus(@Param("ERP_Code") String ERP_Code, @Param("department") String department);

    //查询pa_name1
    String selPsName1(@Param("ERP_Code") String ERP_Code);

    //查询出库数量qty
    int selQty(@Param("ERP_Code") String ERP_Code, @Param("department") String department, @Param("psName1") String psName1);

    //查询num_out
    int selNumOut(@Param("mNum") String mNum, @Param("department") String department);

    //添加Ware_Storage
    int inserWareStorage(@Param("mNum") String mNum,
                         @Param("userName") String userName,
                         @Param("psName1") String psName1,
                         @Param("ERP_Code") String ERP_Code,
                         @Param("coCodice") String coCodice,
                         @Param("department") String department,
                         @Param("olCodice") String olCodice);

    //更新库存表数据
    //更新库存明细记录的Is_value为，置为无效记录
    int updaIs(@Param("mNum") String arCodice,
               @Param("ps_name1") String ps_name1,
               @Param("department") String department,
               @Param("ERP_Code") String ERP_Code);

    //添加Ware_Storage
    int inserWareStorager(@Param("mNum") String mNum,
                          @Param("userName") String userName,
                          @Param("psName1") String psName1,
                          @Param("ERP_Code") String ERP_Code,
                          @Param("coCodice") String coCodice,
                          @Param("department") String department,
                          @Param("olCodice") String olCodice);

    //查询Ware_Lib_KC
    int seleWareLibKC(@Param("mNum") String mNum,
                      @Param("psName1") String psName1,
                      @Param("department") String department,
                      @Param("ERP_Code") String ERP_Code);

    //修改Ware_Lib_KC
    int updaWareLibKC(@Param("mNum") String mNum,
                      @Param("psName1") String psName1,
                      @Param("department") String department,
                      @Param("ERP_Code") String ERP_Code);

    //添加Ware_Lib_KC
    int inseWareLibKC(@Param("department") String department,
                      @Param("psName1") String psName1,
                      @Param("mNum") String mNum,
                      @Param("mNo") String mNo,
                      @Param("mName") String mName,
                      @Param("coCodice") String coCodice,
                      @Param("olCodice") String olCodice,
                      @Param("ERP_Code") String ERP_Code,
                      @Param("jldw") String jldw);

    //报工添加数据FeedBack
    int insFeedBack(@Param("laId") int laId,
                    @Param("sl") String sl,
                    @Param("gs") String gs,
                    @Param("bgMen") String bgMen,
                    @Param("strBJSingle_No") String strBJSingle_No,
                    @Param("userName") String userName);

    //跨月报工添加数据FeedBack
    int insKYFeedBack(@Param("laId") int laId,
                      @Param("sl") String sl,
                      @Param("gs") String gs,
                      @Param("bgMen") String bgMen,
                      @Param("strBJSingle_No") String strBJSingle_No,
                      @Param("userName") String userName);

    //查询fd_Id
    String selFdId(@Param("laId") int laId);

    int selOLLaSingles(@Param("os_id") int os_id,
                       @Param("laId") int laId);

    //添加数据
    int insOLLaSingle(@Param("os_id") int os_id,
                      @Param("laId") int laId,
                      @Param("fdId") String fdId);

    //修改数据
    int update(@Param("fdId") String fdId,
               @Param("os_id") int os_id,
               @Param("laId") int laId);

    //判断任务是否暂停
    int getCount24(@Param("laId") int laId);

    //判断任务是否满足撤销条件
    Map<String, Object> selFeedBack(@Param("fdId") int fdId, @Param("userName") String userName);

    //删除FeedBack
    int deleFeedBack(@Param("fdId") int fdId, @Param("userName") String userName);

    //检验量具插入界面
    List<Map<String, Object>> selLJ(@Param("laId") String laId);

    //查询BD_MeaJD_CheckConfig
    int getCount25(@Param("ERP_Code") String ERP_Code);

    //查询CheckMachine_List
    int getCount26(@Param("laId") String laId, @Param("ERP_Code") String ERP_Code);

    //查询BD_MeaJD_CheckConfig
    Map<String, Object> selBDMeaJDCheckConfig(@Param("ERP_Code") String ERP_Code);

    //添加数据CheckMachine_List
    int insCheckMachineList(@Param("laId") String laId,
                            @Param("userName") String userName,
                            @Param("ERP_Code") String ERP_Code,
                            @Param("LastCheckDate") Date LastCheckDate,
                            @Param("NextCheckDate") Date NextCheckDate,
                            @Param("Checkperiod ") String Checkperiod);

    //修改CheckMachine_List
    int upCheckMachineList(@Param("laId") String laId, @Param("ERP_Code") String ERP_Code);

    //删除CheckMachine_List
    int deleteCheckMachineList(@Param("id") String id);

    //首检界面数据
    List<Map<String, Object>> seleSJ(@Param("laId") int laId, @Param("os_id") int os_id);

    //修改首检时间Checkfirst
    int upCheckfirst(@Param("laId") int laId);

    //炉批号pici
    String selecpici(@Param("laId") int laId);

    //下拉框可选值的SQL
    List<Map<String, Object>> selSql();

    //查询数量
    int getCount27(@Param("laId") int laId);

    //查询最大值@num
    int getNum(@Param("laId") int laId);

    //添加数据LA_Part_Op_Info
    int insLAPartOpInfo(@Param("laId") int laId, @Param("JY_Info") String JY_Info, @Param("num") int num);

    //查询lp_id
    int selLpid();

    //添加FristCheck
    int insFristCheck(@Param("lp_Id") int lp_Id,
                      @Param("os_id") int os_id,
                      @Param("userName") String userName,
                      @Param("checkResult") String checkResult,
                      @Param("resultStatus") String resultStatus);

    int getCount28(@Param("os_id") int os_id, @Param("laId") int laId);

    //自检CheckResult
    int iCheckResul(@Param("lp_Id") int lp_Id, @Param("os_id") int os_id, @Param("userName") String userName,
                    @Param("checkResult") String checkResult,
                    @Param("resultStatus") String resultStatus,
                    @Param("FG_times") int FG_times);

    //添加数据OL_La_Single
    int instOLLaSingle(@Param("os_id") int os_id, @Param("laId") int laId);

    int getCount29(@Param("lp_Id") int lp_Id, @Param("laId") int laId);

    //删除表
    int delFristCheckItem(@Param("lp_Id") int lp_Id, @Param("os_id") int os_id);

    int delFristCheck(@Param("lp_Id") int lp_Id, @Param("os_id") int os_id);

    int delLAPartOpInfo(@Param("lp_Id") int lp_Id, @Param("laId") int laId);

    int delOLLaSingle(@Param("os_id") int os_id, @Param("laId") int laId);

    //laStatus
    String selLastatu(@Param("laId") int laId);

    //保存按钮
    int getCount30(@Param("lp_id") int lp_id, @Param("os_id") int os_id);

    //添加FristCheck
    int instFristCheck(@Param("lp_id") int lp_id,
                       @Param("os_id") int os_id,
                       @Param("userName") String userName,
                       @Param("fcs_Info") String fcs_Info,
                       @Param("fcs_Result") String fcs_Result,
                       @Param("fcs_status") String fcs_status,
                       @Param("fcs_symbol") String fcs_symbol);

    int getCount31(@Param("lp_id") int lp_id, @Param("os_id") int os_id);

    int instCheckResult(@Param("lp_id") int lp_id,
                        @Param("os_id") int os_id,
                        @Param("userName") String userName,
                        @Param("fcs_Info") String fcs_Info,
                        @Param("fcs_Result") String fcs_Result,
                        @Param("fcs_status") String fcs_status,
                        @Param("fcs_symbol") String fcs_symbol);

    int updaCheckResult(@Param("fcs_Info") String fcs_Info,
                        @Param("fcs_Result") String fcs_Result,
                        @Param("fcs_status") String fcs_status,
                        @Param("fcs_symbol") String fcs_symbol,
                        @Param("lp_id") int lp_id,
                        @Param("os_id") int os_id);

    int updatFristCheck(@Param("fcs_Info") String fcs_Info,
                        @Param("fcs_Result") String fcs_Result,
                        @Param("fcs_status") String fcs_status,
                        @Param("fcs_symbol") String fcs_symbol,
                        @Param("lp_id") int lp_id,
                        @Param("os_id") int os_id);

    //    int getCount32( @Param("os_id") int os_id,@Param("laId") int laId);
    int seOLLaSingle(@Param("os_id") int os_id, @Param("laId") int laId);

    int inOLLaSingle(@Param("os_id") int os_id, @Param("laId") int laId);

    //------------------------------------------------------------------------------------------------
    //读取结果表
    List<OLLaSingle> selOLLaSingle(@Param("laId") int laId, @Param("os_id") int os_id);

    int updaLavori(@Param("laId") int laId);

    int getCount01(@Param("laId") int laId, @Param("os_id") int os_id);

    int inserOLLaSingle(@Param("laId") int laId, @Param("os_id") int os_id);

    int updatOLLaSingle(@Param("laId") int laId, @Param("os_id") int os_id);

    //自检
    //查询FG_times
    int selFGtimes(@Param("laId") int laId, @Param("os_id") int os_id);

    //界面显示数据Sub_ministry_1_bg2_zj_select
    List<Map<String, Object>> selSubMinistry(@Param("os_id") int os_id, @Param("FG_times") int FG_times, @Param("laId") int laId);

    //自检添加按钮
    //添加CheckResult
    int inseCheckResult(@Param("lp_Id") int lp_Id,
                        @Param("os_id") int os_id,
                        @Param("userName") String userName,
                        @Param("checkResult") String checkResult,
                        @Param("resultStatus") String resultStatus,
                        @Param("FG_times") int FG_times);

    int sOL_La_Single(@Param("os_id") int os_id, @Param("laId") int laId, @Param("FG_times") int FG_times);

    //自检删除
    int deCheckResultItem(@Param("lp_Id") int lp_Id, @Param("os_id") int os_id);

    int deCheckResult(@Param("lp_Id") int lp_Id,
                      @Param("os_id") int os_id, @Param("FG_times") int FG_times);

    int deLAPartOpInfo(@Param("lp_Id") int lp_Id, @Param("laId") int laId);

    //自检保存
    int getCount33(@Param("lp_id") int lp_id, @Param("os_id") int os_id, @Param("FG_times") int FG_times);

    //添加CheckResult
    int insertCheckResult(@Param("lp_id") int lp_id,
                          @Param("os_id") int os_id,
                          @Param("cs_Info") String cs_Info,
                          @Param("cs_Result") String cs_Result,
                          @Param("cs_status") String cs_status,
                          @Param("userName") String userName,
                          @Param("cs_symbol") String cs_symbol,
                          @Param("FG_times") int FG_times);

    int updateCheckResult(@Param("cs_Info") String cs_Info,
                          @Param("cs_Result") String cs_Result,
                          @Param("cs_status") String cs_status,
                          @Param("cs_symbol") String cs_symbol,
                          @Param("lp_id") int lp_id,
                          @Param("os_id") int os_id,
                          @Param("FG_times") int FG_times);

    int selOLLaSingl(@Param("os_id") int os_id, @Param("laId") int laId);

    int insertOLLaSingle(@Param("os_id") int os_id, @Param("laId") int laId);

    int updateOLLaSingle(@Param("os_id") int os_id, @Param("laId") int laId);

    int upUnqualifiedList(@Param("laId") int laId, @Param("os_id") int os_id);

    //合并自检
    //查询哪些单件没有首检和自检-------------------------
    List<Integer> selOLSingle(@Param("ol_codice") String ol_codice, @Param("laId") int laId);

    //记录日志
    int insWriteOSID(@Param("laId") int laId, @Param("osid") String osid);

    //提交专检
    //查找os_id
    List<Map<String, Object>> selectosid(@Param("laId") int laId);
    int selectosidone(@Param("laId") int laId);
    //--判断该工序下所有工序和工步的单件是否自检完成
    int getCount34(@Param("laid") int laId, @Param("FG_times") int FG_times);

    //--民品划线工序不走专检
    //--单件是否合格
    int getCount35(@Param("laId") int laId);

    int getCount36(@Param("laId") int laId, @Param("FG_times") int FG_times, @Param("os_id") int os_id);

    //修改OL_La_Single
    int upOLLaSinglea(@Param("os_id") int os_id, @Param("laId") int laId);

    int upOLLaSingleb(@Param("os_id") int os_id, @Param("laId") int laId);

    int upLavoria(@Param("laId") int laId);

    int getCount37(@Param("laId") int laId);

    int upLavorib(@Param("laId") int laId);

    int upLavoric(@Param("laId") int laId);

    //存储过程S_GroupShift_end
    //查询ma_codice
    String seMacodice(@Param("laId") int laId);

    int getCount38(@Param("maCodice") String maCodice);

    //查询gf_id
    int seGfid(@Param("maCodice") String maCodice);

    int getCount39(@Param("gf_id") int gf_id);

    int insSGroupShiftLaa(@Param("gf_id") int gf_id);

    int upSGroupShiftLaa(@Param("gf_id") int gf_id);


    //存储过程transport_real_demandtime
    //--当前设备的下一道工序
    int seLaidshebeinext(@Param("maCodice") String maCodice);

    float seLaCodseq(@Param("laId") int laId);

    // --当前批次的下一道工序
    int seLaidpicinext(@Param("laId") int laId, @Param("la_codseq") float la_codseq);

    int upTimea(@Param("laIda") int laIda);

    int upTimeb(@Param("laIdb") int laIdb);


    //zm-判断是否已暂停过
    int getIsPaused(@Param("laid") String laId);

    //zm-添加暂停信息
    int insPause(@Param("laid") String laId, @Param("maco") String maco, @Param("lastatus") String lastatus,
                 @Param("reas") String reas, @Param("usernumber") String usernumber);

    //zm-更新任务信息Lavori
    void upLavoriStat(@Param("sta") String sta, @Param("laid") String laId);

    //zm-查询暂停是否合法
    int getIsInGroupShift(@Param("maco") String maco);

    //zm-查询设备在组里最大值
    int getMaxGroupShift(@Param("maco") String maco);

    //zm-查询分组Id的数量
    int getCnGroupShiftLa(@Param("gfid") String gfid);

    //zm-在分组表La中新增一记录
    int insGfLa(@Param("laid") int laId, @Param("gfid") int gfid);

    //zm-更新GfLa表
    int upGfLa(@Param("gfid") int gfid);

    //zm-获取恢复条件
    String getOpcodiecBylaId(@Param("laid") Integer laId);

    //zm-获取生产任务恢复前状态
    String getOldStaBylaId(@Param("laid") String laId);

    //zm-更新设备表的任务Id
    int upMacchineLaid(@Param("laid") String laId, @Param("maco") String maco);

    //zm-更新暂停表的恢复时间
    int upLaZThfsj(@Param("laid") String laId);

    //zm-查询是否有已报工记录
    int gettime2CNT(@Param("laId") Integer laId);

    //机加零件配送
    int getlaId(@Param("laId") Integer laId);
    int getrcId(@Param("laId") Integer laId);
    int getTotalPre(@Param("laid") Integer laid,@Param("rcid") Integer rcid);
    IPage<DispatchJjModel> getdispatchJjInfo(Page<DispatchJjModel> page, @Param("laid") Integer laid,@Param("rcid") Integer rcid);
    List<DispatchJjModel> getdispatchJjInfoPre(@Param("laid") Integer laid,@Param("rcid") Integer rcid,@Param("startNum") Integer startNum,
                                               @Param("endNum") Integer endNum);
    int countPsMain(@Param("laId") Integer laId,@Param("pstype") String pstype);
    int countPsItem(@Param("laId") Integer laId,@Param("pstype") String pstype);
    Integer selectPsMainId(@Param("psCode") String psCode);
    String selectPsMainpsCodeold(@Param("laId") Integer laId,@Param("pstype") String pstype);
    int countPsItemarUdm2(@Param("Id") Integer Id,@Param("arUdm2") String arUdm2,@Param("drawno") String drawno);
    Integer countPsItemarUdm2Qt(@Param("laId") Integer laId,@Param("arUdm2") String arUdm2,@Param("drawno") String drawno);
    int insPSListMain(@Param("laId") int laId,@Param("psCode") String psCode,
                      @Param("userName") String userName, @Param("pstype") String pstype);
    int insPSListItem(@Param("Id") int Id,@Param("dbQtanec") int dbQtanec,
                      @Param("userName") String userName,@Param("arUdm2") String arUdm2,
                      @Param("laId") int laId,@Param("arDesart") String arDesart,@Param("materialSpec") String materialSpec,
                      @Param("qtyPs") int qtyPs,@Param("drawno") String drawno,@Param("bomCLPH") String bomCLPH,
                      @Param("pstype") String pstype);
    int upPSListItemdate(@Param("qtyPs") int qtyPs,@Param("Id") Integer Id,@Param("arUdm2") String arUdm2,@Param("drawno") String drawno);
    String selectPsMainpsCode();
    int upPSItemps(@Param("laId") Integer laId);
    int upPsMainps(@Param("laId") Integer laId);
    int deletePSItemps(@Param("Id") int Id);

    //刀工具配送
    List<DispatchDgjModel> getdispatchDgjInfolaid(@Param("laId") Integer laId,@Param("startNum") Integer startNum,
                                                  @Param("endNum") Integer endNum);
    int getdispatchDgjInfolaidtotal(@Param("laId") Integer laId);
//    List<DispatchDgjModel> getdispatchDgjInfo(@Param("DgjSearchModel") DgjSearchModel dgjSearchModel);
//    int getdispatchDgjInfototal(@Param("DgjSearchModel") DgjSearchModel dgjSearchModel);
    List<DispatchDgjModel> getdispatchDgjInfoque(@Param("dgjSearchModel") DgjSearchModel dgjSearchModel);
    int getdispatchDgjInfoquetotal(@Param("dgjSearchModel") DgjSearchModel dgjSearchModel);
    int insLAFAFM(@Param("laId") Integer laId,@Param("arCodice") String arCodice,
                  @Param("Qtyps") int Qtyps,@Param("userName") String userName);
    List<DispatchJjModel> getdispatchDgjInfoPre(@Param("laId") Integer laId,@Param("startNum") Integer startNum,
                                                @Param("endNum") Integer endNum);
    int getDgjTotalPre(@Param("laId") Integer laId);

    //保存为模板
    String selectarCodice(@Param("laId") Integer laId);
    String selectcpFlag(@Param("laId") Integer laId);
    String selectlaCodseq(@Param("laId") Integer laId);
    String selectopCodice(@Param("laId") Integer laId);
    int selectCounttemp(@Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,
                         @Param("laCodseq") String laCodseq,@Param("opCodice") String opCodice);
    int delTemp(@Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,@Param("laCodseq") String laCodseq,
                 @Param("opCodice") String opCodice);
    int insTemp(@Param("JYInfo") String JYInfo,@Param("userName") String userName,@Param("cLaCodseq") String cLaCodseq,
                @Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,@Param("laCodseq") String laCodseq,
                @Param("opCodice") String opCodice,@Param("counta") String counta);
    int delOldInfo(@Param("laId") Integer laId);
    int delCheckResult(@Param("os_id") Integer os_id);
    int selectCounttemp1(@Param("laId") Integer laId);
    String selectJYInfo(@Param("arCodice") String arCodice,@Param("cpFlag") String cpFlag,
                        @Param("laCodseq") String laCodseq,@Param("opCodice") String opCodice,@Param("counta") String counta);
    int selectMaxnum(@Param("laId") Integer laId);
    int insLAPartOpInfonew(@Param("laId") Integer laId,@Param("JYInfo") String JYInfo,
                           @Param("num") Integer num,@Param("userName") String userName);
    int selectLAPartOpInid(@Param("laId") Integer laId,@Param("JYInfo") String JYInfo,
                           @Param("num") Integer num,@Param("userName") String userName);
    int insCheckResultnew(@Param("lpId") Integer lpId,@Param("os_id") Integer os_id,@Param("userName") String userName,
                           @Param("checkResult") String checkResult,@Param("FGtimes") Integer FGtimes);
    int insOLLaSinglenew(@Param("os_id") Integer os_id,@Param("laId") Integer laId,@Param("FGtimes") Integer FGtimes);


}
