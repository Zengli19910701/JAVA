package com.example.demo.station.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.station.entity.WsDevChange;
import com.example.demo.station.entity.WsWorkChange;
import com.example.demo.station.entity.WsWorkChangeFG;
import com.example.demo.station.entity.WsWorkChangeRY;
import com.example.demo.station.model.ShiftsRecordsModel;
import com.example.demo.station.service.*;
import com.sun.org.apache.bcel.internal.generic.NEW;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.ast.NullLiteral;
import org.springframework.remoting.httpinvoker.SimpleHttpInvokerRequestExecutor;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.service.ApiListing;

import javax.persistence.Convert;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/ShiftsRecords")
@Slf4j

public class ShiftsRecordsController extends BaseController {

    @Autowired
    private IShiftsRecordsService shiftsRecordsService;
    @Autowired
    private WsDevChangeService wsDevChangeService;
    @Autowired
    private WsWorkChangeRYService workChangeRYService;
    @Autowired
    private IAceCode iAceCode;
    @Autowired
    public WsWorkChangeFGService workChangeFGService;
    @Autowired
    private WsWorkChangeService wwcSvr;

    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "userName", defaultValue = "") String userName,
                            @RequestParam(value = "pageIndex", defaultValue = "0") Integer pageIndex) {
        String banzu = "";
        // List<Map<String, Object>> aa= wsDevChangeService.listMaps(new QueryWrapper<WsDevChange>().isNotNull(""))
        List<Map<String, Object>> aa = shiftsRecordsService.getaa();
        List<String> tplidt = new ArrayList<>();
        if (aa.size() == 0)
            tplidt.add("无");
        else {
            for (Map<String, Object> map : aa) {
                String grid = map.get("GRID").toString();
                tplidt.add(grid);
            }
        }
        //shiftsRecordsService.intoAA();
        //shiftsRecordsService.intoAB();
        List<ShiftsRecordsModel> allInfoList = shiftsRecordsService.selectAll(userName, tplidt);
        List<ShiftsRecordsModel> allInfoList2 = shiftsRecordsService.selectAll2(userName);
        //班次
        for (ShiftsRecordsModel sModel : allInfoList) {
            if (sModel.getBanzu() == null)
                banzu = "白";
            if (banzu.equals("中"))
                sModel.setRadio(1);
            else if (banzu.equals("夜"))
                sModel.setRadio(2);
            else
                sModel.setRadio(0);
        }
        // shiftsRecordsService.dropAA();
        // shiftsRecordsService.dropAB();

        Map<String, Object> map = new HashMap<>();
        map.put("allInfoList", allInfoList);
        map.put("allInfoList2", allInfoList2);
        return R.ok().put("map", map);
    }

    @GetMapping(value = "/timeBegin")
    public R timeBegin(@RequestParam(value = "userName", defaultValue = "") String userName,
                       @RequestParam(value = "maCodice", defaultValue = "") String maCodice,
                       @RequestParam(value = "radio") Integer radio) {
        String banzu = "白", user = "", gfIdF = "";
        if (radio.equals(1))
            banzu = "中";
        else if (radio.equals(2))
            banzu = "晚";
        int b = 0;
        // int diMatricoBegin = shiftsRecordsService.selectdiMatricoBegin(userName);
        WsDevChange devChange = wsDevChangeService.getOne(new QueryWrapper<WsDevChange>().eq("ma_codice", maCodice).isNull("time_end").isNotNull("time_begin"));
        if (devChange != null) {
            user = devChange.getDiMatricoBegin();
            gfIdF = devChange.getGfId();
        }
        // Map<String, Object> userAndGfid = shiftsRecordsService.selectUserAndGfid(maCodice);
        if (shiftsRecordsService.count1(maCodice) != 0) {
            b += shiftsRecordsService.upsf(userName, maCodice);
            b += shiftsRecordsService.upsr(userName, user);
            b += shiftsRecordsService.upsl(gfIdF);
            b += shiftsRecordsService.upsll(gfIdF);
        }
        WsWorkChangeRY workChangeRY = new WsWorkChangeRY();
        String grid = iAceCode.getNextNum("znzz-szf-a", "grid");
        workChangeRY.setGrId(grid);
        workChangeRY.setGroupType(banzu);
        workChangeRY.setDiMatricoBegin(userName);
        workChangeRY.setTimeBegin(new Date());
        if (workChangeRYService.save(workChangeRY))
            b++;
        // b += shiftsRecordsService.inssr(banzu, diMatricoBegin);
        String grId = shiftsRecordsService.selectindentity(banzu, userName);
        b += shiftsRecordsService.inssf(grId, maCodice, banzu, userName, userName);
        String laId = shiftsRecordsService.selectLaid(maCodice);
        String gfId = shiftsRecordsService.getGfid(grId);
        WsWorkChange workChange = new WsWorkChange();
        workChange.setGfId(gfId);
        workChange.setLaId(laId);
        workChange.setTimeBeginLa(new Date());
        workChange.setTimeBegin(new Date());
        workChange.setDiMatricoBegin("0");
        if (wwcSvr.save(workChange))
            b++;
//        b += shiftsRecordsService.inssl(gfId, laId);
        b += shiftsRecordsService.inssll(gfId, maCodice);
        if (b == 0)
            return R.ok().put("info", "交接上班失败！");
        return R.ok().put("info", "交接上班成功！");

    }

    @GetMapping(value = "/timeEnd")
    public R timeEnd(@RequestParam(value = "gfId") String gfId,
                     @RequestParam(value = "userName", defaultValue = "") String userName) {
        int b = 0;
//        String groupEndTime = shiftsRecordsService.getdate();
//        int userLogin = shiftsRecordsService.selectuserLogin(userName);
        Map<String, String> gd = shiftsRecordsService.selectGD(gfId);
        String diMatricoJoin = gd.get("DI_MATRICO_JOIN");
        int grId = Integer.parseInt(gd.get("GR_ID"));
        Map<String, Object> ugm = shiftsRecordsService.selesctUGM(gfId);
        String user = ugm.get("DI_MATRICO_BEGIN").toString();
        String gfIdF = ugm.get("GF_ID").toString();
        String maCodice = ugm.get("MA_CODICE").toString();
        if (shiftsRecordsService.count2(maCodice) != 0 && user.equals(userName)) {
            b += shiftsRecordsService.upsfe(userName, maCodice);
            b += shiftsRecordsService.upsre(userName, user);
            b += shiftsRecordsService.upsle(gfIdF);
            b += shiftsRecordsService.upslle(gfIdF);
        }
        String name[] = diMatricoJoin.split(",");
        for (String str : name) {
            WsWorkChangeFG workChangeFG = new WsWorkChangeFG();
            workChangeFG.setGfId(gfId);
            workChangeFG.setDiMatricoJoin(str);
            workChangeFG.setTimeCreate(new Date());
            if (workChangeFGService.save(workChangeFG))
                b++;
            //b += shiftsRecordsService.inssfe(gfId, diMatricoJoin);
        }
        if (b == 0)
            return R.ok().put("info", "交接下班失败！");
        return R.ok().put("info", "交接下班成功！");
    }

    @GetMapping(value = "/getaddShifts")
    public R getaddShifts(@RequestParam(value = "userName", defaultValue = "") String userName,
                          @RequestParam(value = "maCodice", defaultValue = "") String maCodice) throws ParseException {
        Map<String, Object> map = new HashMap<>();
        boolean shebei = false, tinbao = false;
        String gfId = "0";
        List<Map<String, String>> macodic = null;
        List<Map<String, String>> userlist = null;
        List<Map<String, String>> userlist1 = null;
        List<Map<String, Object>> aa = shiftsRecordsService.getaa();
        List<String> tplidt = new ArrayList<>();
        if (aa.size() == 0)
            tplidt.add("无");
        else {
            for (Map<String, Object> gridp : aa) {
                String grid = gridp.get("GRID").toString();
                tplidt.add(grid);
            }
        }
        if (maCodice.length() != 0) {
            gfId = shiftsRecordsService.getgfid(userName, maCodice, tplidt);
            if (gfId == null)
                gfId = "0";
            shebei = true; //禁用
            userlist = shiftsRecordsService.selectuserlist(maCodice);//人员下拉框
            userlist1 = shiftsRecordsService.selectuserlist1(maCodice, userName);
            if (gfId.equals("0"))
                macodic = shiftsRecordsService.macodic1(userName, maCodice);
            else
                macodic = shiftsRecordsService.macodic2(gfId, maCodice);
        } else
            macodic = shiftsRecordsService.macodic1(userName, maCodice);
        if (!gfId.equals("0")) {
            //  Map<String, Object> selectone = shiftsRecordsService.selectone(gfId);
            WsDevChange selectone = wsDevChangeService.getOne(new QueryWrapper<WsDevChange>().eq("gf_id", gfId));
            String macodicid = selectone.getMaCodice();
            String banzu = selectone.getGroupType();
            Integer radio = 0;
            banzu = banzu != null ? banzu : "白";
            if (banzu.equals("中"))
                radio = 1;
            else if (banzu.equals("夜"))
                radio = 2;
            else
                radio = 0;
            String useridbz = selectone.getDiMatricoMain();
            String useridxz = selectone.getDiMatricoZhue();
            //type
            String type = null;
            int prepared_process = selectone.getPreparedProcess();
            int prepared_tech = selectone.getPreparedTech();
            int half_process = selectone.getHalfProcess();
            int n = prepared_process + prepared_tech + half_process;
            if (n == 0)
                type = "[]";
            else if (n == 1) {
                if (prepared_process == 1) type = "[0]";
                else if (prepared_tech == 1) type = "[1]";
                else type = "[2]";
            } else if (n == 2) {
                if (prepared_process == 1) {
                    if (prepared_tech == 1)
                        type = "[0,1]";
                    else
                        type = "[0,2]";
                } else
                    type = "[1,2]";
            } else type = "[0,1,2]";
            int issbzc = selectone.getFmIsNormal();
            int isgvhl = selectone.getLaIsRational();
            int isqq = selectone.getPreparedCard();
            int isfhyq = selectone.getConformDedicatedtool();
            int isgyqy = selectone.getPreparedCppdocu();
            int isrjfhyq = selectone.getConformUniversaltool();
            int iszblqqq = selectone.getPreparedDedicatedtool();
            int issfhg = selectone.getLastlaIspass();
            int isdjqq = selectone.getPreparedUniversal();
            int issfjz = selectone.getZhuangjiaAdjust();
            String finiLaContent = selectone.getFinishedLacontent();
            String procMeasure = selectone.getProcessingpartMeasure();
            String ckSitu = selectone.getCheckSituation();
            String diDisQU = selectone.getDescriDisqualification();
            String dAbnor = selectone.getDescriAbnormal();
            String dNo = selectone.getDescriConfirmno();
            String dOther = selectone.getDescriOther();
            Date time_begins = selectone.getTimeBegin();
            String time_end = "";
            int cotendtime = shiftsRecordsService.getendtime(gfId);
            if (cotendtime != 0)
                time_end = selectone.getTimeEnd().toString();
            //时间+3天
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date now = simpleDateFormat.parse(simpleDateFormat.format(new Date()));
            //Date time_beginy = simpleDateFormat.parse(time_begins);
            Date time_beginy = simpleDateFormat.parse(simpleDateFormat.format(time_begins));
            ;
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(time_beginy);
            calendar.add(Calendar.DATE, 3);
            Date time_beginx = calendar.getTime();
            String time_begin = simpleDateFormat.format(time_beginx);
            time_beginx = simpleDateFormat.parse(time_begin);
            if (time_end != "" || time_beginx.before(now))
                tinbao = true;

            map.put("macodicid", macodicid);
            map.put("radio", radio);
            map.put("useridbz", useridbz);
            map.put("useridxz", useridxz);
            map.put("type", type);
            map.put("issbzc", issbzc);
            map.put("isgvhl", isgvhl);
            map.put("isqq", isqq);
            map.put("isfhyq", isfhyq);
            map.put("isgyqy", isgyqy);
            map.put("isrjfhyq", isrjfhyq);
            map.put("iszblqqq", iszblqqq);
            map.put("issfhg", issfhg);
            map.put("isdjqq", isdjqq);
            map.put("issfjz", issfjz);
            map.put("finiLaContent", finiLaContent);
            map.put("procMeasure", procMeasure);
            map.put("ckSitu", ckSitu);
            map.put("diDisQU", diDisQU);
            map.put("dAbnor", dAbnor);
            map.put("dNo", dNo);
            map.put("dOther", dOther);
        }
        map.put("macodic", macodic);
        map.put("shebei", shebei);
        map.put("userlist", userlist);
        map.put("userlist1", userlist1);
        map.put("gfId", gfId);
        map.put("tinbao", tinbao);
        return R.ok().put("map", map);
    }


    @GetMapping(value = "/getuserlist")
    public R getuserlist(@RequestParam(value = "userName", defaultValue = "") String userName,
                         @RequestParam(value = "maCodice", defaultValue = "") String maCodice) {

        List<Map<String, String>> userlist = shiftsRecordsService.selectuserlist(maCodice);
        List<Map<String, String>> userlist1 = shiftsRecordsService.selectuserlist1(maCodice, userName);

        Map<String, Object> map = new HashMap<>();
        map.put("userlist", userlist);
        map.put("userlist1", userlist1);

        return R.ok().put("map", map);
    }

    @GetMapping(value = "/addsave")
    public R addsave(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                     @RequestParam(value = "userName", defaultValue = "") String userName,
                     @RequestParam(value = "maCodice", defaultValue = "") String maCodice,
                     @RequestParam(value = "radio") Integer radio,
                     @RequestParam(value = "bzhu", defaultValue = "") String bzhu,
                     @RequestParam(value = "bfu", defaultValue = "") String bfu,
                     @RequestParam(value = "xzhu", defaultValue = "") String xzhu,
                     @RequestParam(value = "xfu", defaultValue = "") String xfu,
                     @RequestParam(value = "hidGfid", defaultValue = "0") String hidGfid) {
        //int diMatricoBegin = shiftsRecordsService.selectdiMatricoBegin(userName);
        String banzu = "白";
        if (radio == 1)
            banzu = "中";
        else if (radio == 2)
            banzu = "晚";
        //复选框
        int prepared_process = 0, prepared_tech = 0, half_process = 0;
        Map<String, Object> parse = (Map<String, Object>) JSON.parse(paramss);
        String type = (String) parse.get("type").toString();
        type = type.replaceAll("[^\\d,]", "").trim();
        List<String> typelist = Arrays.asList(type.split(","));
        for (String type1 : typelist) {
            if (type1.equals("0"))
                prepared_process = 1;
            if (type1.equals("1"))
                prepared_tech = 1;
            if (type1.equals("2"))
                half_process = 1;
        }
        int fm_is_normal = (int) parse.get("issbzc");
        int la_is_rational = (int) parse.get("isgvhl");
        int prepared_card = (int) parse.get("isqq");
        int conform_dedicatedTool = (int) parse.get("isfhyq");
        int prepared_cppDocu = (int) parse.get("isgyqy");
        int conform_universalTool = (int) parse.get("isrjfhyq");
        int prepared_dedicatedTool = (int) parse.get("iszblqqq");
        int lastla_is_pass = (int) parse.get("issfhg");
        int prepared_universal = (int) parse.get("isdjqq");
        int zhuangjiaadjust = (int) parse.get("issfjz");
        String finished_La_Content = parse.getOrDefault("finiLaContent", "").toString();
        String processingPart_measure = parse.getOrDefault("procMeasure", "").toString();
        String check_situation = parse.getOrDefault("ckSitu", "").toString();
        String descri_disqualification = parse.getOrDefault("diDisQU", "").toString();
        String descri_abnormal = parse.getOrDefault("dAbnor", "").toString();
        String descri_confirmNo = parse.getOrDefault("dNo", "").toString();
        String descri_other = parse.getOrDefault("dOther", "").toString();
        maCodice = parse.getOrDefault("MACODICID", "").toString();
        String di_matrico_zhuE = parse.getOrDefault("useridxz", "").toString();
        String di_matrico_main = parse.getOrDefault("useridbz", "").toString();
        String di_matrico_fuE = parse.getOrDefault("useridxf", "").toString();
        String di_matrico_join = parse.getOrDefault("useridbf", "").toString();

        if (hidGfid.equals("0")) {
            //添加
            WsWorkChangeRY workChangeRY = new WsWorkChangeRY();
            String grid = iAceCode.getNextNum("znzz-szf-a", "grid");
            workChangeRY.setGrId(grid);
            workChangeRY.setGroupType(banzu);
            workChangeRY.setDiMatricoBegin(userName);
            workChangeRY.setTimeBegin(new Date());
            workChangeRYService.save(workChangeRY);
            //shiftsRecordsService.inssr(banzu, diMatricoBegin);
            String grId = shiftsRecordsService.selectindentity(banzu, userName);
            shiftsRecordsService.inssfs(grId, maCodice, banzu, userName, prepared_process, prepared_tech, half_process,
                    fm_is_normal, la_is_rational, prepared_card, conform_dedicatedTool, prepared_cppDocu, conform_universalTool,
                    prepared_dedicatedTool, lastla_is_pass, prepared_universal, zhuangjiaadjust, finished_La_Content, processingPart_measure,
                    check_situation, descri_disqualification, descri_abnormal, descri_confirmNo, descri_other, di_matrico_zhuE, di_matrico_fuE,
                    di_matrico_main, di_matrico_join);

            String laId = shiftsRecordsService.selectLaid(maCodice);
            String gfId = shiftsRecordsService.getGfid(grId);
            WsWorkChange workChange = new WsWorkChange();
            workChange.setGfId(gfId);
            workChange.setLaId(laId);
            workChange.setTimeBeginLa(new Date());
            workChange.setTimeBegin(new Date());
            workChange.setDiMatricoBegin("0");
            wwcSvr.save(workChange);
//            shiftsRecordsService.inssl(gfId, laId);
            shiftsRecordsService.inssll(gfId, maCodice);
        } else {
            //更新
            shiftsRecordsService.addupsr(banzu, hidGfid);
            shiftsRecordsService.addupsf(maCodice, banzu, prepared_process, prepared_tech, half_process, fm_is_normal,
                    la_is_rational, prepared_card, conform_dedicatedTool, prepared_cppDocu, conform_universalTool,
                    prepared_dedicatedTool, lastla_is_pass, prepared_universal, zhuangjiaadjust, finished_La_Content,
                    processingPart_measure, check_situation, descri_disqualification, descri_abnormal, descri_confirmNo,
                    descri_other, di_matrico_zhuE, di_matrico_fuE, di_matrico_main, di_matrico_join, hidGfid);
        }
        return R.ok().put("info", "填报成功！");
    }


}
