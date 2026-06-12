package com.example.demo.check.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.check.entity.CheckConfig;
import com.example.demo.check.entity.CheckMachineList;
import com.example.demo.check.model.CheckInfoModel;
import com.example.demo.check.model.SearchParamsModel;
import com.example.demo.check.model.SearchParamsModell;
import com.example.demo.check.service.CheckConfigService;
import com.example.demo.check.service.CheckInfoService;
import com.example.demo.check.service.CheckMachineListService;
import com.example.demo.production.entity.ManuOrder;
import com.example.demo.production.entity.ManuProcess;
import com.example.demo.production.service.ManuOrderService;
import com.example.demo.production.service.ManuProcessService;
import com.example.demo.station.controller.OperatorProblemController;
import com.example.demo.station.entity.WsFirstCheck;
import com.example.demo.station.entity.WsProCheck;
import com.example.demo.station.entity.WsProSingle;
import com.example.demo.station.service.WsFirstCheckService;
import com.example.demo.station.service.WsProCheckService;
import com.example.demo.station.service.WsProSingleService;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/checkInfo")
public class CheckInfoController {

    @Autowired
    private CheckInfoService checkInfoService;

    @Autowired
    private WsFirstCheckService wsFirstCheckService;

    @Autowired
    private ManuProcessService manuProcessService;

    @Autowired
    private ManuOrderService manuOrderService;

    @Autowired
    private WsProSingleService wsProSingleService;

    @Autowired
    private OperatorProblemController operatorProblemController;

    @Autowired
    private WsProCheckService wsProCheckService;

    @Autowired
    private CheckConfigService checkConfigService;

    @Autowired
    private CheckMachineListService checkMachineListService;

    //工具方法
    private String getString(Map<String,Object> obj,String key){
        return obj.get(key) != null? obj.get(key).toString():"";
    }


    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                            @RequestParam(value = "size", defaultValue = "10") Integer size,
                            @RequestParam(value = "userId", defaultValue = "") String userId,
                            @RequestParam(value = "searchModel", defaultValue = "") String searchModel) {
        //解析传递查询参数
        SearchParamsModel spm=JSONObject.parseObject(searchModel, SearchParamsModel.class);
        //设置查询默认值
        spm.setUserId(userId);
        Page<CheckInfoModel> page = new Page<>(current, size);
        IPage<CheckInfoModel> checkInfoModelIPage = checkInfoService.queryCheckInfoList(page, spm);
        return R.ok().put("page", checkInfoModelIPage);
    }

    //首件检验数据
    @GetMapping(value = "/queryFirstCheckInfo")
    public R queryFirstCheckInfo(@RequestParam(value = "laId", defaultValue = "") String laId,
                                 @RequestParam(value = "osId", defaultValue = "") String osId,
                                 @RequestParam(value = "userId", defaultValue = "") String userId) {
        Map<String,Object> map= new HashMap<>();
        List<Map<String, Object>> maps = checkInfoService.queryFirstCheckInfo(laId, osId, userId);
        map.put("maps",maps);
//        String pici = checkInfoService.selecpici(laId);
//        map.put("pici",pici);
        //获取检验符号标识可选值
        List<Map<String, Object>> lable = checkInfoService.selLable();
        map.put("lable",lable);
        return R.ok().put("page", map);
    }
    //保存按钮
    @GetMapping(value = "/firstSave")
    public R firstSave(@RequestParam(value = "laId", defaultValue = "") String  laId,
                       @RequestParam(value = "osId", defaultValue = "") String osId,
                       @RequestParam(value = "userName", defaultValue = "") String userName,
                       @RequestParam(value = "dataList", defaultValue = "") String dataList) {
        List<Map<String, Object>> datas = (List<Map<String, Object>>) JSON.parse(dataList);
        //修改任务表中首检验完成时间
        ManuProcess manuProcess = manuProcessService.getById(laId);
        manuProcess.setCheckfirstJyyEnddate(new Date());
        manuProcessService.updateById(manuProcess);
        for (Map<String, Object> map : datas) {
            String val = getString(map,"val");
            String result = getString(map,"result");
            String status = getString(map,"status");
            String symbol = getString(map,"symbol");
            String checkId = getString(map,"checkId");
            //更新WS_FIRSTCHECK表
            if(checkId.length()>0){
                WsFirstCheck wsFirstCheck = wsFirstCheckService.getById(checkId);
                wsFirstCheck.setVal(Double.parseDouble(val));
                wsFirstCheck.setResult(result);
                wsFirstCheck.setStatus(status);
                wsFirstCheck.setSymbol(symbol);
                wsFirstCheck.setChecker(userName);
                wsFirstCheck.setChecktime(new Date());
                wsFirstCheckService.updateById(wsFirstCheck);
            }
        }

        return R.ok().put("info","保存成功 !!");
    }

    //首检不通过
    @GetMapping(value = "/nogo")
    public R nogo(@RequestParam(value = "laId", defaultValue = "") String laId,
                  @RequestParam(value = "psId", defaultValue = "") String psId,
                  @RequestParam(value = "osId", defaultValue = "") String osId,
                  @RequestParam(value = "userName", defaultValue = "") String userName) {

       //修改工序单件表WS_PROCESSSINGLE
        WsProSingle wsProSingle = new WsProSingle();
        wsProSingle.setId(psId);
        wsProSingle.setOlsStatus("10");
        wsProSingle.setChecker(userName);
        wsProSingle.setOlsResult("不合格");
        wsProSingleService.save(wsProSingle);
        //修改任务表WS_ORDERJOBS
        ManuProcess manuProcess = new ManuProcess();
        manuProcess.setLaId(laId);
        manuProcess.setLaStatus("35");
        manuProcessService.updateById(manuProcess);
        return R.ok().put("info","操作成功 !!");
    }

    //专检显示界面
    @GetMapping(value = "/professional")
    public R professional(@RequestParam(value = "current", defaultValue = "1") Integer current,
                          @RequestParam(value = "size", defaultValue = "10") Integer size,
                          @RequestParam(value = "userId", defaultValue = "") String userId,
                          @RequestParam(value = "searchModel", defaultValue = "") String searchModel) {

        //解析传递查询参数
        SearchParamsModell spm = JSONObject.parseObject(searchModel, SearchParamsModell.class);
        //设置查询默认值
        spm.setUserId(userId);
        Page<CheckInfoModel> page = new Page<>(current, size);
        IPage<CheckInfoModel> proCheckInfo = checkInfoService.getProCheckInfo(page, spm);
        return R.ok().put("page",proCheckInfo);
    }

    //外协批量专检
    @GetMapping(value = "/batchCheck")
    public R batchCheck(@RequestParam(value = "laId", defaultValue = "") String laIds,
                        @RequestParam(value = "userId", defaultValue = "") String userId){
        CopyOnWriteArrayList<Map<String,String>> list = new CopyOnWriteArrayList<>();
        List<String> parse = (List<String>) JSONArray.parse(laIds);
        for(String laId : parse){
           List<String> os_Ids = checkInfoService.selOsId(laId);
           for(String osId : os_Ids){
               Map<String,String>  map = new HashMap<>();
               map.put("laId",laId);
               map.put("osId",osId);
               list.add(map);
           }
       }
       list.stream().forEach( a -> {
           //(FG_times暂时未作为过滤条件)
//           int FG_times= checkInfoService.selFGtimes(a.get("laId"),a.get("osId"));
//           a.put("FG_times",String.valueOf(FG_times));
//           List<Map<String, Object>> maps = checkInfoService.selList(a);
           List<Map<String, Object>> maps = checkInfoService.sellistInfo(a.get("laId"), a.get("laId"));
           for(Map<String, Object> map:maps){
               String val = getString(map,"val");
               String result = getString(map,"result");
               String status = getString(map,"status");
               String symbol = getString(map,"symbol");
               String olCodice = getString(map,"olCodice");
               String fgTimes = getString(map,"fgTimes");
               String osId = getString(map,"osId");
               String laId = getString(map,"laId");
               String lpId = getString(map,"lpId");
               String checkId = getString(map,"checkId");
               //更新WS_FIRSTCHECK表
               if(checkId.length()>0){
                   WsFirstCheck wsFirstCheck = wsFirstCheckService.getById(checkId);
                   wsFirstCheck.setVal(Double.parseDouble(val));
                   wsFirstCheck.setResult(result);
                   wsFirstCheck.setStatus(status);
                   wsFirstCheck.setSymbol(symbol);
                   wsFirstCheck.setChecker(userId);
                   wsFirstCheck.setChecktime(new Date());
                   wsFirstCheckService.updateById(wsFirstCheck);
               }
               //查询 Check_Man
               String checkMan = checkInfoService.selCheckMan(laId);
               if("".equals(checkMan) || checkMan== null){
                   //更新任务表数据
                   ManuProcess manuProcess = manuProcessService.getById(laId);
                   manuProcess.setChecker(userId);
                   manuProcess.setCheckdate(new Date());
                   manuProcess.setLaStatus("48");
                   manuProcessService.updateById(manuProcess);
                   //更新批次表数据
                   List<ManuOrder> processList = manuOrderService.list(new QueryWrapper<ManuOrder>().select("OL_ID").eq("OL_CODICE", olCodice));
                   if(processList.size()>0){
                       ManuOrder manuOrder = manuOrderService.getById(processList.get(0).getOlId());
                       manuOrder.setOlStatus("20");
                       manuOrderService.updateById(manuOrder);
                   }
               }
               //更新工序单件表
               int selectCount = checkInfoService.selectCount(laId, fgTimes, osId);
               if(selectCount>0){
                   //获取当前不合格次数
                   List<WsProSingle> listWsProSingle = wsProSingleService.list(new QueryWrapper<WsProSingle>()
                           .eq("OS_ID", osId)
                           .eq("LA_ID", laId));
                   if(listWsProSingle.size()>0){
                       WsProSingle wsProSingle = wsProSingleService.getById(listWsProSingle.get(0).getId());
                       wsProSingle.setOlsStatus("20");
                       wsProSingle.setChecker(userId);
                       wsProSingle.setOlsResult("不合格");
                       wsProSingle.setBhTimes(listWsProSingle.get(0).getBhTimes()+1);
                       wsProSingleService.updateById(wsProSingle);
                   }
               }else{
                   List<WsProSingle> listWsProSingle = wsProSingleService.list(new QueryWrapper<WsProSingle>()
                           .eq("OS_ID", osId)
                           .eq("LA_ID", laId));
                   if(listWsProSingle.size()>0){
                       WsProSingle wsProSingle = wsProSingleService.getById(listWsProSingle.get(0).getId());
                       wsProSingle.setOlsStatus("20");
                       wsProSingle.setChecker(userId);
                       wsProSingle.setOlsResult("合格");
                       wsProSingleService.updateById(wsProSingle);
                   }
               }
               //更新任务表合格数量，不合格数量
               checkInfoService.updatGoodAndUnlessNum(laId);
               // --当工序下所有的检验项检查完时，更新la表上ZJ_Finish_Status，区分是否检验全部完成 0：未完成，1：已完成
               int isFinishCheck = checkInfoService.selCstatus(laId, fgTimes);
               if(isFinishCheck > 0){
                   //未检测完成
                   ManuProcess manuProcess = manuProcessService.getById(laId);
                   manuProcess.setZjFinishStatus(0);
                   manuProcessService.updateById(manuProcess);
               }else{
                   ManuProcess manuProcess = manuProcessService.getById(laId);
                   manuProcess.setZjFinishStatus(1);
                   manuProcess.setCheckzjJyyEnddate(new Date());
                   manuProcessService.updateById(manuProcess);
               }
               // --当工序下所有的检验项检查完并合格时，更新工序状态
               int isFinishAndGood = checkInfoService.selCstatus1(laId, fgTimes);
               if(isFinishAndGood == 0){
                   //更新任务状态、实际结束时间
                   ManuProcess manuProcess = manuProcessService.getById(laId);
                   manuProcess.setLaStatus("50");
                   manuProcess.setChecker(userId);
                   manuProcess.setFactEnd(new Date());
                   manuProcessService.updateById(manuProcess);
                   //存储过程（暂时屏蔽，逻辑未知）
//                    int di_m = checkInfoService.selecFdsimpl(userId);
//                    int i5 = checkInfoService.upSLaAbnormalRecord(di_m, laId);
//                    int i4 = checkInfoService.updLavori(laId);
//                    int i6 = checkInfoService.insMachineTaskFinishNew(laId);
               }
               //所有工序完成后，更新单件表
               List<ManuProcess> listdjb = manuProcessService.list(new QueryWrapper<ManuProcess>()
                       .eq("OL_CODICE", olCodice)
                       .eq("CP_FLAG", "工序")
                       .ne("LA_STATUS", "50"));
               if(listdjb.size() == 0){
                   //更新合格单件
                   checkInfoService.uOLSingle(olCodice);
                   //更新不合格单件
                   checkInfoService.uOLSingle1(olCodice);
                   //更新批次表合格、不合格数量
                   checkInfoService.upOrdiniDiLavoro(olCodice);
               }
           }
       });
        list.clear();
        return R.ok().put("info","外协批量专检执行成功!");
    }

    //专检界面信息
    @GetMapping(value = "/zjInfo")
    public R zjInfo(@RequestParam(value = "laId", defaultValue = "") String laId){
        Map<String,Object> map =new HashMap<>();
        List<Map<String, Object>> maps = checkInfoService.seleInfo(laId);
        if(maps.size()==0){
            return R.error().put("info","检索信息为空!");
        }
        map.put("maps",maps);
        return R.ok().put("info",map);
    }

    //保存按钮
    @GetMapping(value = "/saveInfo")
    public R saveInfo(@RequestParam(value = "checkFeed", defaultValue = "") Float checkFeed,
                      @RequestParam(value = "CheckFeedUnit", defaultValue = "") String CheckFeedUnit,
                      @RequestParam(value = "bz", defaultValue = "") String bz,
                      @RequestParam(value = "laId", defaultValue = "") String laId){
        ManuProcess manuProcess = manuProcessService.getById(laId);
        manuProcess.setCheckFeedUnit(CheckFeedUnit);
        manuProcess.setCheckFeed(checkFeed);
        manuProcess.setBz(bz);
        manuProcessService.updateById(manuProcess);
        return R.ok().put("info","保存成功 !");
    }

    //专检按钮界面
    @GetMapping(value = "/pcheck")
    public R pcheck(@RequestParam(value = "laId", defaultValue = "") String laId,
                    @RequestParam(value = "osId", defaultValue = "") String osId){

        Map<String,Object>  map = new HashMap<>();

        List<Map<String, Object>> maps = checkInfoService.sellistInfo(laId, osId);
        map.put("maps",maps);
//        //炉批号pici
//        String pici = checkInfoService.selecpici(laId);
//        map.put("pici", pici);
//        //下拉框可选值的SQL
        List<Map<String, Object>> lable = checkInfoService.selLable();
        map.put("lable", lable);
        return R.ok().put("info",map);
    }

    //电子跟道卡中获取工序检验信息
    @GetMapping(value = "/getProcessCheckInfo")
    public R getProcessCheckInfo(@RequestParam(value = "laId", defaultValue = "") String laId,
                    @RequestParam(value = "singleNo", defaultValue = "") String singleNo){

        Map<String,Object>  map = new HashMap<>();
        List<Map<String, Object>> maps = checkInfoService.getProcessCheckInfo(laId, singleNo);
        map.put("maps",maps);
        return R.ok().put("info",map);
    }


    //自检添加
    @GetMapping(value = "/checkTJ")
    public R checkTJZJ(@RequestParam(value = "laId", defaultValue = "") String laId,
                       @RequestParam(value = "osId", defaultValue = "") String osId,
                       @RequestParam(value = "userName", defaultValue = "") String userName,
                       @RequestParam(value = "requires", defaultValue = "") String requires,
                       @RequestParam(value = "checkResult", defaultValue = "") String checkResult,
                       @RequestParam(value = "resultStatus", defaultValue = "") String resultStatus) {
        //查询工序单件表fgTimes
        int fgTimes = checkInfoService.selFGtimes(laId, osId);
        //查询工序检验表数据
        int num=1;
        List<WsProCheck> wsProCheckList = wsProCheckService.list(new QueryWrapper<WsProCheck>()
                .eq("LA_ID", laId));
        if (wsProCheckList.size() > 0) {
            //查询最大值seq
            num = checkInfoService.selMax(laId);
            num = num + 1;
        }
        //新增工序检验表
        UUID uuid = UUID.randomUUID();
        WsProCheck wsProCheck = new WsProCheck();
        wsProCheck.setId(uuid.toString());
        wsProCheck.setLaId(laId);
        wsProCheck.setSeq(num);
        wsProCheck.setRequires(requires);
        wsProCheck.setTy(0);
        wsProCheck.setLx("1");
        wsProCheckService.save(wsProCheck);
        //新增检验记录表
        WsFirstCheck wsFirstCheck = new WsFirstCheck();
        wsFirstCheck.setPcId(uuid.toString());
        wsFirstCheck.setOsId(osId);
        wsFirstCheck.setChecker(userName);
        wsFirstCheck.setChecktime(new Date());
        wsFirstCheck.setResult(checkResult);
        wsFirstCheck.setStatus(resultStatus);
        wsFirstCheck.setFgcs(fgTimes);
        wsFirstCheckService.save(wsFirstCheck);
        return R.ok().put("info", "添加成功");
    }


    //专检删除
    @GetMapping(value = "/checkSC")
    public R checkSC(@RequestParam(value = "paramss", defaultValue = "") String paramss){

        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        parse.stream().forEach(a->{
            String laId = getString(a,"laId");
            String lpId = getString(a,"lpId");
            String osId = getString(a,"osId");
            String checkId = getString(a,"checkId");
            //查询fgTimes
            int fgTimes = checkInfoService.selFGtimes(laId, osId);
            List<WsProCheck> wsProCheckList = wsProCheckService.list(new QueryWrapper<WsProCheck>()
                    .eq("LA_ID", laId).eq("ID",lpId).eq("LX","1"));
            if(wsProCheckList.size()>0){
                //删除检验记录表
                wsFirstCheckService.removeById(checkId);
                //删除工序检验表
                wsProCheckService.removeById(lpId);
            }
        });
        return R.ok().put("info","删除成功 !!");
    }

    //专检
    @GetMapping(value = "/saveInfozj")
    public R saveInfozj(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                      @RequestParam(value = "userId", defaultValue = "") String userId){
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        Map<String, Object> map = parse.get(0);
        String laId = map.get("laId").toString();
        String osId = map.get("osId").toString();
        int count5 = 0;
        if(count5>0){
            List<Map<String, Integer>> maps = checkInfoService.selListls(laId);
            if(maps.size()>0){
                maps.stream().forEach(a->{
                    int i = checkInfoService.insertW(a);
                });
            }
            //执行存储过程圈圈
            parse.stream().forEach(a->{
                String val = getString(a,"val");
                String result = getString(a,"result");
                String status = getString(a,"status");
                String symbol = getString(a,"symbol");
                String olCodice = getString(a,"olCodice");
                String fgTimes = getString(a,"fgTimes");
                String os_id = getString(a,"osId");
                String lp_Id = getString(a,"lpId");
                String checkId = getString(a,"checkId");
                //更新WS_FIRSTCHECK表
                if(checkId.length()>0){
                    WsFirstCheck wsFirstCheck = wsFirstCheckService.getById(checkId);
                    wsFirstCheck.setVal(Double.parseDouble(val));
                    wsFirstCheck.setResult(result);
                    wsFirstCheck.setStatus(status);
                    wsFirstCheck.setSymbol(symbol);
                    wsFirstCheck.setChecker(userId);
                    wsFirstCheck.setChecktime(new Date());
                    wsFirstCheckService.updateById(wsFirstCheck);
                }
                //查询 Check_Man
                String checkMan = checkInfoService.selCheckMan(laId);
                if("".equals(checkMan) || checkMan== null){
                    //更新任务表数据
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setChecker(userId);
                    manuProcess.setCheckdate(new Date());
                    manuProcess.setLaStatus("48");
                    manuProcessService.updateById(manuProcess);
                    //更新批次表数据
                    List<ManuOrder> processList = manuOrderService.list(new QueryWrapper<ManuOrder>().select("OL_ID").eq("OL_CODICE", olCodice));
                    if(processList.size()>0){
                        ManuOrder manuOrder = manuOrderService.getById(processList.get(0).getOlId());
                        manuOrder.setOlStatus("20");
                        manuOrderService.updateById(manuOrder);
                    }
                }
                //更新工序单件表
                int selectCount = checkInfoService.selectCount(laId, fgTimes, os_id);
                if(selectCount>0){
                    //获取当前不合格次数
                    List<WsProSingle> list = wsProSingleService.list(new QueryWrapper<WsProSingle>()
                            .eq("OS_ID", osId)
                            .eq("LA_ID", laId));
                    if(list.size()>0){
                        WsProSingle wsProSingle = wsProSingleService.getById(list.get(0).getId());
                        wsProSingle.setOlsStatus("20");
                        wsProSingle.setChecker(userId);
                        wsProSingle.setOlsResult("不合格");
                        wsProSingle.setBhTimes(list.get(0).getBhTimes()+1);
                        wsProSingleService.updateById(wsProSingle);
                    }
                }else{
                    List<WsProSingle> list = wsProSingleService.list(new QueryWrapper<WsProSingle>()
                            .eq("OS_ID", osId)
                            .eq("LA_ID", laId));
                    if(list.size()>0){
                        WsProSingle wsProSingle = wsProSingleService.getById(list.get(0).getId());
                        wsProSingle.setOlsStatus("20");
                        wsProSingle.setChecker(userId);
                        wsProSingle.setOlsResult("合格");
                        wsProSingleService.updateById(wsProSingle);
                    }
                }
                //更新任务表合格数量，不合格数量
                checkInfoService.updatGoodAndUnlessNum(laId);
                // --当工序下所有的检验项检查完时，更新la表上ZJ_Finish_Status，区分是否检验全部完成 0：未完成，1：已完成
                int isFinishCheck = checkInfoService.selCstatus(laId, fgTimes);
                if(isFinishCheck > 0){
                    //未检测完成
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setZjFinishStatus(0);
                    manuProcessService.updateById(manuProcess);
                }else{
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setZjFinishStatus(1);
                    manuProcess.setCheckzjJyyEnddate(new Date());
                    manuProcessService.updateById(manuProcess);
                }
                // --当工序下所有的检验项检查完并合格时，更新工序状态
                int isFinishAndGood = checkInfoService.selCstatus1(laId, fgTimes);
                if(isFinishAndGood == 0){
                    //更新任务状态、实际结束时间
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setLaId(laId);
                    manuProcess.setLaStatus("50");
                    manuProcess.setChecker(userId);
                    manuProcess.setFactEnd(new Date());
                    manuProcessService.updateById(manuProcess);
                    //存储过程（暂时屏蔽，逻辑未知）
//                    int di_m = checkInfoService.selecFdsimpl(userId);
//                    int i5 = checkInfoService.upSLaAbnormalRecord(di_m, laId);
//                    int i4 = checkInfoService.updLavori(laId);
//                    int i6 = checkInfoService.insMachineTaskFinishNew(laId);
                }
                //所有工序完成后，更新单件表
                List<ManuProcess> list = manuProcessService.list(new QueryWrapper<ManuProcess>()
                        .eq("OL_CODICE", olCodice)
                        .eq("CP_FLAG", "工序")
                        .ne("LA_STATUS", "50"));
                if(list.size() == 0){
                    //更新合格单件
                    checkInfoService.uOLSingle(olCodice);
                    //更新不合格单件
                    checkInfoService.uOLSingle1(olCodice);
                    //更新批次表合格、不合格数量
                    checkInfoService.upOrdiniDiLavoro(olCodice);
                }
            });
        }else{
            //执行存储过程三角形
            parse.stream().forEach(a->{
                String val = getString(a,"val");
                String result = getString(a,"result");
                String status = getString(a,"status");
                String symbol = getString(a,"symbol");
                String olCodice = getString(a,"olCodice");
                String fgTimes = getString(a,"fgTimes");
                String os_id = getString(a,"osId");
                String lp_Id = getString(a,"lpId");
                String checkId = getString(a,"checkId");
                //更新WS_FIRSTCHECK表
                if(checkId.length()>0){
                    WsFirstCheck wsFirstCheck = wsFirstCheckService.getById(checkId);
                    wsFirstCheck.setVal(Double.parseDouble(val));
                    wsFirstCheck.setResult(result);
                    wsFirstCheck.setStatus(status);
                    wsFirstCheck.setSymbol(symbol);
                    wsFirstCheck.setChecker(userId);
                    wsFirstCheck.setChecktime(new Date());
                    wsFirstCheckService.updateById(wsFirstCheck);
                }
                //查询 Check_Man
                String checkMan = checkInfoService.selCheckMan(laId);
                if("".equals(checkMan) || checkMan == null){
                    //更新任务表数据
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setChecker(userId);
                    manuProcess.setCheckdate(new Date());
                    manuProcess.setLaStatus("48");
                    manuProcessService.updateById(manuProcess);
                    //更新批次表数据
                    List<ManuOrder> processList = manuOrderService.list(new QueryWrapper<ManuOrder>().select("OL_ID").eq("OL_CODICE", olCodice));
                    if(processList.size()>0){
                        ManuOrder manuOrder = manuOrderService.getById(processList.get(0).getOlId());
                        manuOrder.setOlStatus("20");
                        manuOrderService.updateById(manuOrder);
                    }
                }
                //更新工序单件表
                int selectCount = checkInfoService.selectCount(laId, fgTimes, os_id);
                if(selectCount>0){
                    //获取当前不合格次数
                    List<WsProSingle> list = wsProSingleService.list(new QueryWrapper<WsProSingle>()
                            .eq("OS_ID", osId)
                            .eq("LA_ID", laId));
                    if(list.size()>0){
                        WsProSingle wsProSingle = wsProSingleService.getById(list.get(0).getId());
                        wsProSingle.setOlsStatus("20");
                        wsProSingle.setChecker(userId);
                        wsProSingle.setOlsResult("不合格");
                        wsProSingle.setBhTimes(list.get(0).getBhTimes()+1);
                        wsProSingleService.updateById(wsProSingle);
                    }
                }else{
                    List<WsProSingle> list = wsProSingleService.list(new QueryWrapper<WsProSingle>()
                            .eq("OS_ID", osId)
                            .eq("LA_ID", laId));
                    if(list.size()>0){
                        WsProSingle wsProSingle = wsProSingleService.getById(list.get(0).getId());
                        wsProSingle.setOlsStatus("20");
                        wsProSingle.setChecker(userId);
                        wsProSingle.setOlsResult("合格");
                        wsProSingleService.updateById(wsProSingle);
                    }
                }
                //更新任务表合格数量，不合格数量
                checkInfoService.updatGoodAndUnlessNum(laId);
                // --当工序下所有的检验项检查完时，更新la表上ZJ_Finish_Status，区分是否检验全部完成 0：未完成，1：已完成
                int isFinishCheck = checkInfoService.selCstatus(laId, fgTimes);
                if(isFinishCheck > 0){
                    //未检测完成
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setZjFinishStatus(0);
                    manuProcessService.updateById(manuProcess);
                }else{
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setZjFinishStatus(1);
                    manuProcess.setCheckzjJyyEnddate(new Date());
                    manuProcessService.updateById(manuProcess);
                }
                // --当工序下所有的检验项检查完并合格时，更新工序状态
                int isFinishAndGood = checkInfoService.selCstatus1(laId, fgTimes);
                if(isFinishAndGood == 0){
                    //更新任务状态、实际结束时间
                    ManuProcess manuProcess = manuProcessService.getById(laId);
                    manuProcess.setLaStatus("50");
                    manuProcess.setChecker(userId);
                    manuProcess.setFactEnd(new Date());
                    manuProcessService.updateById(manuProcess);
                    //存储过程（暂时屏蔽，逻辑未知）
//                    int di_m = checkInfoService.selecFdsimpl(userId);
//                    int i5 = checkInfoService.upSLaAbnormalRecord(di_m, laId);
//                    int i4 = checkInfoService.updLavori(laId);
//                    int i6 = checkInfoService.insMachineTaskFinishNew(laId);
                }
                //所有工序完成后，更新单件表
                List<ManuProcess> list = manuProcessService.list(new QueryWrapper<ManuProcess>()
                        .eq("OL_CODICE", olCodice)
                        .eq("CP_FLAG", "工序")
                        .ne("LA_STATUS", "50"));
                if(list.size() == 0){
                    //更新合格单件
                    checkInfoService.uOLSingle(olCodice);
                    //更新不合格单件
                    checkInfoService.uOLSingle1(olCodice);
                    //更新批次表合格、不合格数量
                    checkInfoService.upOrdiniDiLavoro(olCodice);
                }
            });
        }
        //暂时取消调用
//        operatorProblemController.getiInterface(40,Integer.parseInt(laId));
        return R.ok().put("info","保存成功 !!");
    }

    //调用接口方法
    //通过
    @GetMapping(value = "/interface")
    public R getinterface(@RequestParam(value = "osId", defaultValue = "") String osId,
                          @RequestParam(value = "psId", defaultValue = "") String psId,
                          @RequestParam(value = "laId", defaultValue = "") String laId,
                          @RequestParam(value = "userName", defaultValue = "") String userName) {

        //修改工序单件表WS_PROCESSSINGLE
        WsProSingle wsProSingle = wsProSingleService.getById(psId);
        wsProSingle.setOlsStatus("5");
        wsProSingle.setOlsResult("合格");
        wsProSingle.setChecker(userName);
        wsProSingleService.updateById(wsProSingle);
        //修改任务表WS_ORDERJOBS
        ManuProcess manuProcess = manuProcessService.getById(laId);
        manuProcess.setLaStatus("40");
        manuProcessService.updateById(manuProcess);
//        operatorProblemController.getiInterface(40, Integer.parseInt(laId));
        return R.ok().put("info","操作成功！！！");
    }

    @GetMapping(value = "/getCheckMachineList")
    public R getCheckMachineList(@RequestParam(value = "laId", defaultValue = "") String laId,
                                 @RequestParam(value = "osId", defaultValue = "") String osId) {
        List<Map<String, Object>> stringObjectMap = checkInfoService.getCheckMachineList(laId,osId);
        return R.ok().put("info", stringObjectMap);
    }

    @GetMapping(value = "/saveCheckMachine")
    public R keyupEn(@RequestParam(value = "laId", defaultValue = "") String laId,
                     @RequestParam(value = "osId", defaultValue = "") String osId,
                     @RequestParam(value = "userName", defaultValue = "") String userName,
                     @RequestParam(value = "ErpCode", defaultValue = "") String ErpCode) {
        //查询BD_MeaJD_CheckConfig
        List<CheckConfig> checkConfigList = checkConfigService.list(new QueryWrapper<CheckConfig>()
                .eq("BARCODE",ErpCode));
        if (checkConfigList.size() > 0) {
            //查询CheckMachine_List
            List<CheckMachineList> checkMachineList = checkMachineListService.list(new QueryWrapper<CheckMachineList>()
                    .eq("LAID",laId).eq("CHECKMCODE",ErpCode));
            if (checkMachineList.size() == 0) {
                //新增量具至检验记录表
                CheckMachineList checkMachine = new CheckMachineList();
                checkMachine.setLaid(laId);
                checkMachine.setOsid(osId);
                checkMachine.setCreatedBy(userName);
                checkMachine.setCreatedTime(new Date());
                checkMachine.setCheckmcode(checkConfigList.get(0).getBarcode());
                checkMachine.setLastcheckdate(checkConfigList.get(0).getLastcheckdate());
                checkMachine.setNextcheckdate(checkConfigList.get(0).getNextcheckdate());
                checkMachine.setCheckperiod(checkConfigList.get(0).getCheckperiod());
                //添加数据CheckMachine_List
                checkMachineListService.save(checkMachine);
            } else {
                //修改CheckMachine_List
                CheckMachineList checkMachine = new CheckMachineList();
                checkMachine.setId(checkMachineList.get(0).getId());
                checkMachine.setCreatedTime(new Date());
                checkMachineListService.updateById(checkMachine);
            }
        } else {
            return R.ok().put("info", "条码不存在！！！");
        }
        return R.ok().put("info", "操作成功");
    }

    @GetMapping(value = "/deleteCM")
    public R deleteCM(@RequestParam(value = "id", defaultValue = "") String id) {
        checkMachineListService.removeById(id);
        return R.ok().put("info", "删除成功!");
    }

}
