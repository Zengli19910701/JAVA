package com.example.demo.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.check.model.CheckInfoModel;
import com.example.demo.check.model.SearchParamsModel;
import com.example.demo.check.model.SearchParamsModell;
import com.example.demo.station.entity.WsFirstCheck;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface CheckInfoMapper extends BaseMapper<WsFirstCheck> {

    //查询检验员首检和专检信息
    IPage<CheckInfoModel> queryCheckInfoList(Page<CheckInfoModel> page,@Param("SearchParamsModel") SearchParamsModel spm);

    //首件检验数据
    List<Map<String,Object>> queryFirstCheckInfo(@Param("laId") String laId,@Param("osId") String osId,@Param("userId") String userId);

    //炉批号pici
    String selecpici(@Param("laId") String laId);

    //查询下拉框可选值符号
    List<Map<String,Object>> selLable();

    //查询Check_group_ID
    String selCheckgroupID(@Param("userId") String userId);

    //专检显示界面
    IPage<CheckInfoModel> getProCheckInfo(Page<CheckInfoModel> page,@Param("SearchParamsModell") SearchParamsModell spm);

    //查询single_no
    String selS(@Param("laId") String laId);

    //外协批量专检
    List<String> selOsId(@Param("laId") String laId);

    //查询修改次数
    int selFGtimes(@Param("laId") String laId,@Param("osId") String osId);

    //查询结果集dt
    List<Map<String,Object>> selList(@Param("map") Map<String,String> map);

    //--更新工步检验结果
    int updateCheckResult(@Param("c_Info") String c_Info,
                          @Param("c_Result") String c_Result,
                          @Param("c_status") String c_status,
                          @Param("userId") String userId,
                          @Param("c_symbol") String c_symbol,
                          @Param("lp_Id") String lp_Id,
                          @Param("os_id") String os_id,
                          @Param("FG_times") int FG_times);

    //查询检验员Check_Man
    String selCheckMan(@Param("laId") String laId);

    //--修改工序和批次的状态
    int updateS(@Param("userId") String userId,@Param("laId") String laId);

    int updateS1(@Param("ol_codice") String ol_codice);

    //--更改单件的状态：专检中
    int upOLLaSingle(@Param("os_id") String os_id,@Param("laId") String laId);

    //--修改工序单件状态
    //查询count
    int selectCount(@Param("laId") String laId,@Param("FG_times") String FG_times,@Param("osId") String os_id);

    //修改状态
    int upOlsResult(@Param("os_id") String os_id,@Param("laId") String laId);
    int upOlsResult1(@Param("os_id") String os_id,@Param("laId") String laId);

    //--更新工序合格不合格数量
    int updatGoodAndUnlessNum(@Param("laId") String laId);

    // --当工序下所有的检验项检查完时，更新la表上ZJ_Finish_Status，区分是否检验全部完成 0：未完成，1：已完成
    int selCstatus(@Param("laId") String laId,@Param("FG_times") String FG_times);

    //--当工序下所有的检验项检查完并合格时，更新工序状态
    int selCstatus1(@Param("laId") String laId,@Param("FG_times") String FG_times);

    //存储过程
    int  selecFdsimpl(@Param("userId") String userId);
    int upSLaAbnormalRecord(@Param("di_m") int di_m,@Param("laId") String laId);
    int updLavori(@Param("laId") String laId);

    // --向设备任务完成表插入数据
    int insMachineTaskFinishNew(@Param("laId") String laId);
    //--更新批次单件的状态
    int uOLSingle(@Param("ol_codice") String ol_codice);
    int uOLSingle1(@Param("ol_codice") String ol_codice);

    //--修正批次状态和合格和不合格数量
    int upOrdiniDiLavoro(@Param("ol_codice") String ol_codice);


    //专检界面信息
    List<Map<String,Object>> seleInfo(@Param("laId") String laId);

    //界面显示
    List<Map<String,Object>> sellistInfo(@Param("laId") String laId,@Param("osId") String osId);

    //界面显示
    List<Map<String,Object>> getProcessCheckInfo(@Param("laId") String laId,@Param("singleNo") String singleNo);

    //添加
    int selCount3(@Param("laId") String laId);
    int selMax(@Param("laId") String laId);


    //保存按钮
    //查询勾选的单件是否属于合并-----------------------------
    int selCount5(@Param("laId") String laId,@Param("osId") String osId);

    //合并数据做数据处理
    List<Map<String,Integer>> selListls(@Param("laId") String laId);
    int insertW(@Param("map") Map<String,Integer> map);

    //获取检验量具
    List<Map<String, Object>> getCheckMachineList(@Param("laId") String laId,@Param("osId") String osId);

}
