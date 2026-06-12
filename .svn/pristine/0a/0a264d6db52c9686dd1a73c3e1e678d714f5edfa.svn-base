package com.example.demo.station.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.annotation.AceAuth;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.interfacea.EquiMissionService;
import com.example.demo.interfacea.EquiMissionService_Service;
import com.example.demo.station.entity.*;
import com.example.demo.station.model.*;
import com.example.demo.station.service.IOperatorProblemService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import lombok.extern.slf4j.Slf4j;
import oracle.sql.DATE;
import org.apache.ibatis.annotations.Param;
import org.dom4j.*;
import org.dom4j.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.*;

import com.example.demo.aiControl.service.getInterfaceService;

@RestController
@RequestMapping("/OperatorProblem")
@Slf4j
public class OperatorProblemController extends BaseController {
    @Autowired
    private IOperatorProblemService iOperatorProblemService;

    @Autowired
    private getInterfaceService getInterfaceService;

    //分页查询任务报工
    @RequestMapping(method = RequestMethod.GET)
    public R getAllInfoList(@RequestParam(value = "current", defaultValue = "1") Integer current,
                            @RequestParam(value = "size", defaultValue = "10") Integer size,
                            @RequestParam(value = "userId", defaultValue = "") String userId,
                            @RequestParam(value = "searchModel", defaultValue = "") String searchModel1) {
        int status;
        SearchModel searchModel = JSONObject.parseObject(searchModel1, SearchModel.class);
        searchModel.setUserId(userId);
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        searchModel.setStartNum(startNum);
        searchModel.setEndNum(endNum);
        int total = iOperatorProblemService.getTotal(searchModel);
        List<OperazioniTotalModel> allInfoList = iOperatorProblemService.getAllInfoList(searchModel);
        //领工
        int a = 0;
        for (OperazioniTotalModel o : allInfoList) {
            String maCodice = o.getMaCodice();
            Integer laId = o.getLaId();
            //当前工序序号
            int lac = iOperatorProblemService.getLac(laId);
            //获取当前工序设备名称
            Map<String, String> name = iOperatorProblemService.getName(laId);
            String olCodice = name.get("ol_codice");// olCodice String
            String opCodice = name.get("op_codice"); //opCodice String
            String maDesmac = name.get("ma_desmac"); //maDesmac String   ma_codice String
            //获取上一台设备任务编号
            int laIdOld = iOperatorProblemService.getLaIdOld(maCodice);  //  返回null
            //获取上一台设备任务物料编码
            String arUdm2 = iOperatorProblemService.getArUdm2(laIdOld);
            //获取新任务物料编码
            String arUdm3 = iOperatorProblemService.getArUdm3(laId);
            //查询数量
            int count1 = iOperatorProblemService.getCount1(olCodice, lac);
            int count2 = iOperatorProblemService.getCount2(laIdOld);
            //查询laidold的状态

            if (laIdOld == 0) {
                status = 1000;
            } else {
                status = iOperatorProblemService.getStatus(laIdOld);//la_status  int
            }
            //查询spc_mark
            int spcMark = iOperatorProblemService.getSpcMark(maCodice);
            String str = "01001,01014,07012,08010,08015,02001,08031,02006,07019,02009,07002,08022,08028";
            if (count1 == 0) {
                if (count2 > 0) {
                    if (str.contains(opCodice) || maDesmac.contains("钳工") || arUdm3.equals(arUdm2) || status == 23 || spcMark == 1) {
                        a = 1;
                    } else {
                        a = 0;
                    }
                } else {
                    a = 1;
                }
            } else {
                a = 0;
            }
            o.setA(a);
            //设置恢复标识
            int ishf = 0;
            if (str.contains(opCodice) || arUdm3.equals(arUdm2) || status == 23 || status == 45 || status == 50 || spcMark == 1) {
                ishf = 1;
            } else {
                ishf = 0;
            }
            o.setIshf(ishf);

        }
        Map<String, Object> map = new HashMap<>();
        map.put("allInfoList", allInfoList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    //获取单件齐套数据
    @GetMapping(value = "/allInfo")
    public R allInfo(@RequestParam(value = "laId", defaultValue = "") int laId,
                     @RequestParam(value = "olCodice", defaultValue = "") String olCodice,
                     @RequestParam(value = "userName", defaultValue = "") String userName) {
        //所有条码下的员工
        List<String> employee = iOperatorProblemService.getEmployee(laId); //laId int
        Object[] arrayEmployee = employee.toArray();

        //工艺备注
        String cp_attribute = iOperatorProblemService.artRemark(laId);
        //零件备注
        String partRemark = iOperatorProblemService.partRemark(laId);
        //工艺路线
        List<String> olCodiceList = iOperatorProblemService.artBus(olCodice);//olCodice String
        String olCodiceStr = StringUtils.join(olCodiceList, ";");
        //派工备注
        String delegateRemark = iOperatorProblemService.delegateRemark(laId);

        //显示界面
        Map<String, Object> map = new HashMap<>();
        map.put("arrayEmployee", arrayEmployee);
        map.put("cp_attribute", cp_attribute);
        map.put("partRemark", partRemark);
        map.put("olCodiceStr", olCodiceStr);
        map.put("delegateRemark", delegateRemark);
        //1,查询dbo.Reparti  re_codrep 部门
        //2,查询分类等级
        String department = getDepartment(userName);
        List<Map<String, String>> totalInfoList = iOperatorProblemService.totalInfo(department, laId);
        map.put("totalInfoList", totalInfoList);
        return R.ok().put("map", map);
    }

    //验证单件条码
    @GetMapping(value = "/getERP")
    public R getERP(@RequestParam(value = "ERP_Code", defaultValue = "") String ERP_Code) {
        ERPCode erp = iOperatorProblemService.getERP(ERP_Code);
        if (erp == null) {
            return R.ok().put("info", false);
        }
        return R.ok().put("info", true);
    }


    //判断批量条码是否正确2
    @GetMapping(value = "/barCodeIsTrueB2")
    public R barCodeIsTrueB2(@RequestParam(value = "ERP_CodeP", defaultValue = "") String ERP_CodeP) {
        String strings = iOperatorProblemService.barCodeIsTrueB2(ERP_CodeP);
        if ("".equals(strings)) {
            return R.ok().put("ERP_CodeP", false);
        }
        return R.ok().put("ERP_CodeP", strings);
    }

    //保存按钮
    @GetMapping(value = "/save")
    public R save(@RequestParam(value = "laId", defaultValue = "") int laId) {
        String ol_codice = iOperatorProblemService.getOlCodice(laId);
        Integer olCodiceCount = iOperatorProblemService.getOlCodiceCount(ol_codice);
        Integer readyCount = iOperatorProblemService.getReadyCount(laId, ol_codice);
        if (olCodiceCount == readyCount) {
            iOperatorProblemService.upSD(laId);
            iOperatorProblemService.upSQ(laId);
            return R.ok().put("save", 1);

        } else {
            iOperatorProblemService.upSD1(laId);
            iOperatorProblemService.upSQ1(laId);
            return R.ok().put("save", 0);
        }
    }

    //字段is_checkis_check == "否" 判断是否在库房：搜索有数据表示在库房
    @GetMapping(value = "/getWareLibKW")
    public R getWareLibKW(@RequestParam(value = "ERP_Code", defaultValue = "") String ERP_Code) {
        WareLibKW wareLibKW = iOperatorProblemService.getWareLibKW(ERP_Code);
        if (wareLibKW == null) {
            return R.ok().put(" info", false);
        }
        return R.ok().put(" info", true);
    }

    //4.在库房的则需要直接出库，一次把该单件所有的库存，所有的库位出库   ERP_Code=P266919&userName=53341&laId=30436&Man_Code=%27%27
    @GetMapping(value = "/outRepository")
    public R outRepository(@RequestParam(value = "ERP_Code", defaultValue = "") String ERP_Code,
                           @RequestParam(value = "userName", defaultValue = "") String userName,
                           @RequestParam(value = "laId", defaultValue = "") int laId,
                           @RequestParam(value = "Man_Code", defaultValue = "") String Man_Code) {
        //查询库位ps_name ，状态（出库/入库/申请退料/已退料）ws_status ，qty数量  01600-1622-B-0414020  1
        List<WareLibKW> psName = iOperatorProblemService.getPsName(ERP_Code);
        //查询上个表的数据总数,总共有多少个库位的数据要出库
        int i = psName.size();   //--总共有多少个库位的数据要出库
        int n = 0;  //--定义循环控制参数
        int m = 0;  //--定义循环控制参数
        String ps_name = "";// 库位
        while (n < i) {
            //  @m = qty      库位 qty   --库存表  数量
            float qty = psName.get(n).getQty();
            int qty1 = (int) qty;
            n++;
            while (m < qty1) {
                //1,  @st_codice   部门/Department 查询dbo.Reparti  re_codrep 部门
                //2,查询分类等级
                String department = getDepartment(userName);
                //----------------------------------------------------------------------------------------------------2

                //查询库位和状态库位
                // @ioStatus = ws_status ,   --状态（出库/入库/申请退料/已退料）
                // @stockId = ps_name       --库位
                WareStorage psNameAanS = iOperatorProblemService.getPsNameAanS(ERP_Code, department);
                if (psNameAanS == null) {
                    return R.ok().put("info", "任务物料不在库房内，请先入库!!!");
                }
                if (psNameAanS.getWsStatus() == 1) {
                    ps_name = psNameAanS.getPsName();
                } else if (psNameAanS.getWsStatus() == 2) {
                    return R.ok().put("info", "单件未入库，无法出库");
                } else {
                    return R.ok().put("info", "其他错误，无法出库");
                }
                //修改控制出库数量
                float qty2 = iOperatorProblemService.getQty(ERP_Code, department, ps_name);
                int qty21 = (int) qty2;
                if ((qty21 - 1) < 0) {
                    return R.ok().put(" info", "库存不足");
                }
                ERPCode erp = iOperatorProblemService.getERP(ERP_Code);
                String mNum = erp.getMNum();
                String mNo = erp.getMNo();
                String coCodice = erp.getCoCodice();
                String olCodice = erp.getOlCodice();
                String mName = erp.getMName();
                String jldw = erp.getJldw();
                int wareLibraryCount = iOperatorProblemService.getWareLibraryCount(mNum, department);
                if (wareLibraryCount > 0) {

                    //添加数据
                    iOperatorProblemService.inserWareStorage(mNum, userName, ps_name, ERP_Code, coCodice, olCodice, department);
                    //更新库存表数据
                    iOperatorProblemService.upWareLibrary(mNum, department);
                    iOperatorProblemService.upWareLibKW(mNum, ps_name, department, coCodice);
                    iOperatorProblemService.updaIs(mNum, ps_name, department, ERP_Code);
                    //-----------------------------------------------------------------------------------------------------3
                    //获得库位编码  @ps_name2
                    String ps_name2 = iOperatorProblemService.getPN(laId);
                    if ("".equals(ps_name2) || ps_name2 == null) {
                        return R.ok().put("info", "请将数据填写完整!");
                    }
                    //库位验证
                    int r = iOperatorProblemService.getR(ps_name2);
                    if (r < 0) {
                        return R.ok().put("info", "库位输入错误，请重新输入!");

                    }
                    //员工验证
                    int u = iOperatorProblemService.getU(userName);
                    if (u < 0) {
                        return R.ok().put("info", "人员不正确，请重新填写!");

                    }
                    //erp验证1
                    int e1 = iOperatorProblemService.getE1(ERP_Code);
                    if (e1 < 0) {
                        return R.ok().put("info", "非半成品条码，无法入半成品库!");

                    }
                    //erp验证2
                    int e2 = iOperatorProblemService.getE2(ERP_Code);
                    if (e2 < 0) {
                        return R.ok().put("info", "条码错误，请重新输入!");

                    }
                    //查询ERP_Code = @ERP_Code状态
                    int statusTotal = iOperatorProblemService.getStatusTotal(ERP_Code, department);

                    if (statusTotal > 1 || statusTotal < 0) {
                        R.ok().put("info", "多个入库库位");
                    }
                    //复查询状态
                    int status2 = iOperatorProblemService.getStatus2(ERP_Code, department);
                    if (status2 == 1) {
                        //------------------------------------------------------------------------------------------------------5
                        //复查库位
                        String pSname = iOperatorProblemService.getPSname1(ERP_Code);
                        //查询出库数量
                        int qty3 = (int) iOperatorProblemService.getQTY(ERP_Code, department, pSname);
                        if (qty3 - 1 < 0) {
                            return R.ok().put("info", "库存不足");
                        }

                        if ("".equals(pSname) || pSname == null) {
                            return R.ok().put("info", "库位为空!");
                        }
                        //查询Ware_Library的qty
                        int qty22 = (int) iOperatorProblemService.getQTY2(mNum, department);
                        if (qty22 > 0) {
                            //Ware_Storage添加数据
                            iOperatorProblemService.inserWareStorage(mNum, userName, pSname, ERP_Code, coCodice, olCodice, department);
                            //更新库存表数据
                            iOperatorProblemService.upWareLibrary(mNum, department);
                            iOperatorProblemService.upWareLibKW(mNum, pSname, department, coCodice);
                            iOperatorProblemService.updaIs(mNum, pSname, department, ERP_Code);
                        } else {
                            return R.ok().put("info", "库存不足");
                        }
                    }
                    //-----------------------------------------------------------------------------------------------5
                    //添加数据Ware_Storage
                    iOperatorProblemService.inserWareStorager(mNum, userName, ps_name2, ERP_Code, coCodice, department, olCodice);
                    int size = iOperatorProblemService.getSize(mNum, department);
                    if (size < 0) {
                        //添加数据
                        WareLibrary wareLibrary = new WareLibrary();
                        wareLibrary.setWhId(11);
                        wareLibrary.setArCodice(mNum);
                        wareLibrary.setQty(1f);
                        wareLibrary.setCreateDate(new Date());
                        wareLibrary.setLastModify(new Date());
                        wareLibrary.setNote(null);
                        wareLibrary.setDepartment(department);
                        iOperatorProblemService.insertWareLibrary(wareLibrary);
                    } else {
                        //修改表
                        WareLibrary wareLibrary = new WareLibrary();
                        wareLibrary.setArCodice(mNum);
                        wareLibrary.setDepartment(department);
                        iOperatorProblemService.upWareLibrary1(wareLibrary);
                    }
                    //查询总数
                    int wlKtotal = iOperatorProblemService.getWLKtotal(mNum, ps_name, coCodice, department);

                    if (wlKtotal == 0) {
                        WareLibKW wareLibKW = new WareLibKW();
                        wareLibKW.setWhId(11);
                        wareLibKW.setPsName(ps_name);
                        wareLibKW.setArCodice(mNum);
                        wareLibKW.setQty(1f);
                        wareLibKW.setCoCodice(coCodice);
                        wareLibKW.setCreateDate(new Date());
                        wareLibKW.setLastDate(new Date());
                        wareLibKW.setNote(null);
                        wareLibKW.setDepartment(department);
                        //添加数据
                        iOperatorProblemService.insertInfo1(wareLibKW);
                    } else {
                        WareLibKW wareLibKW = new WareLibKW();
                        wareLibKW.setArCodice(mNum);
                        wareLibKW.setPsName(ps_name);
                        wareLibKW.setWhId(11);
                        wareLibKW.setDepartment(department);
                        wareLibKW.setCoCodice(coCodice);
                        iOperatorProblemService.updateWLK(wareLibKW);
                    }
                    //查询Ware_Lib_KC
                    iOperatorProblemService.seleWareLibKC(mNum, ps_name2, department, ERP_Code);
                    //修改Ware_Lib_KC
                    iOperatorProblemService.updaWareLibKC(mNum, ps_name2, department, ERP_Code);
                    //添加Ware_Lib_KC
                    iOperatorProblemService.inseWareLibKC(department, ps_name2, mNum, mNo, mName, coCodice, olCodice, ERP_Code, jldw);

                    //----------------------------------------------------------------------------------------3
                    // @os_id = os_id ,序号
                    //  @ol_codice = ol_codice工作订单
                    OLSingle olSingle = iOperatorProblemService.getOLSingle(ERP_Code);
                    int osId = olSingle.getOsId();
                    Lavori lavori = iOperatorProblemService.getLavori(laId);
                    String olCodice1 = lavori.getOlCodice();
                    //-------------------------------------------------------------------------------------4
                    //查询表Sczb_Dj的count
                    int sdCount = iOperatorProblemService.getSDCount(laId, osId, ERP_Code);
                    if (sdCount == 0) {
                        //添加Sczb_Dj数据
                        SczbDj sczbDj = new SczbDj();
                        sczbDj.setOlCodice(olCodice1);
                        sczbDj.setLaId(laId);
                        sczbDj.setOsId(osId);
                        sczbDj.setSingleNo(ERP_Code);
                        sczbDj.setMoveMan(Man_Code);
                        sczbDj.setCreatetime(new Date());

                        iOperatorProblemService.insertSczbDj(sczbDj);
                    } else {
                        SczbDj sczbDj = new SczbDj();
                        sczbDj.setMoveMan(Man_Code);
                        sczbDj.setLaId(laId);
                        sczbDj.setOsId(osId);
                        sczbDj.setSingleNo(ERP_Code);
                        //修改Sczb_Dj
                        iOperatorProblemService.upSczbDj(sczbDj);
                    }
                    //------------------------------------------------------------------------------------------------4

                } else {
                    return R.ok().put("info", "库存不足");
                }
                m++;
            }
        }
        //所有需要零件齐套的数量
        int i1 = iOperatorProblemService.selectCount1(laId);
        int i2 = iOperatorProblemService.selectCount2(laId);
        if (i1 == i2) {
            //修改Lavori
            iOperatorProblemService.upLavori1(laId);
        } else {
            //修改Lavori
            iOperatorProblemService.upLavori2(laId);
        }
        return R.ok();
    }

    public String getDepartment(String userName) {
        String department = iOperatorProblemService.getdepartment(userName);
        int level = iOperatorProblemService.getLevel(userName);
        if (level == 5) {
            //3,查父部门
            String parentDeperment5 = iOperatorProblemService.getParentDeperment5(department);
            department = parentDeperment5;
        }
        if (level == 4) {
            //3,查父部门
            String parentDeperment4 = iOperatorProblemService.getParentDeperment4(department);
            department = parentDeperment4;
        }
        return department;
    }

    //验证电子跟道卡：工序卡
    @GetMapping(value = "/getPociAll")
    public R getPociAll(@RequestParam(value = "single_No", defaultValue = "") String single_No) {
        //电子跟道卡：

        String pici = iOperatorProblemService.getPici(single_No); //返回null
        if (pici == null) {
            pici = "";
        }
        Map<String, String> pociAll = iOperatorProblemService.getPociAll(pici, single_No);
        int size = pociAll.size();
        if (size == 0) {
            return R.error().put("info", "找不到该零件的信息");
        }
        Map<String, String> pociAll1 = iOperatorProblemService.getPociAll1(single_No);
        Map<String, Object> map = new HashMap<>();
        map.put("pociAll", pociAll);
        map.put("pociAll1", pociAll1);

        //工序卡
        //查询集合
        String CJGQTY = "";
        List<Map<String, Object>> list1 = iOperatorProblemService.getList1(single_No);
        for (Map<String, Object> i : list1) {
            i.put("single_No", single_No);
            String la_statuss = (String) i.get("la_statuss");
            int laId = (int) i.get("la_id");
            //查询@os_id
            int osId = iOperatorProblemService.getOsId(single_No);
            //查询@operator_2
            String Operator2 = iOperatorProblemService.getOperator2(laId);
            //查询countc_status
            int countState = iOperatorProblemService.getCountState(laId, osId);
            //查询c_status
            String cstatus = iOperatorProblemService.getCstatus(laId, osId);
            //查询数据是否存在
            int countZize1 = iOperatorProblemService.getCountZize1(laId, osId);
            if (countState == 1 && "合格".equals(cstatus)) {
                CJGQTY = "1";
            } else {
                if (countZize1 > 0) {
                    CJGQTY = "0";
                } else {
                    CJGQTY = "/";
                }
            }
            //查询@CJ_User
            String CJUser = iOperatorProblemService.getCJUser(laId, osId);
            //日期@CJ_date
            String CJdate = iOperatorProblemService.getDate(laId, osId);
            i.put("operator", Operator2);
            i.put("CJ_G_QTY", "合格" + CJGQTY + "件");
            i.put("CJ_User", CJUser + "/" + CJdate);
            //查询表
            List<Map<String, String>> map1 = iOperatorProblemService.getMap(laId, osId);
            if (map1.size() == 0 && "50".equals(la_statuss)) {
                //修改数据
                i.put("operator", "/");
                i.put("CJ_G_QTY", null);
                i.put("CJ_User", "/");
                i.put("CJ_date", null);
            }
            //查詢數量Out_factory
            int outCount = iOperatorProblemService.getOutCount(laId);
            String o = iOperatorProblemService.getO(laId);
            if (outCount > 0) {
                i.put("operator", o);
            }
            map.put("list1", list1);

        }
        return R.ok().put("info", map);
    }

    //检验结果
    @GetMapping(value = "/getReshlt")
    public R getReshlt(@RequestParam(value = "single_No", defaultValue = "") String single_No,
                       @RequestParam(value = "laId", defaultValue = "") int laId) {
        Map<String, Object> reshlt = iOperatorProblemService.getReshlt(laId, single_No);
        return R.ok().put("info", reshlt);
    }

    //领取
    //判断工号是否停工：
    @GetMapping(value = "/getObtain")
    public R getObtain(@RequestParam(value = "laId", defaultValue = "") Integer laId,
                       @RequestParam(value = "userId", defaultValue = "") String userId) {
        //1,判断工号是否停工：
        int count3 = iOperatorProblemService.getCount3(laId);
        if (count3 < 0) {
            return R.ok().put("info", false);
        }
        //2,判断【准备】按钮中的单件齐套工作是否完成：
        int count4 = iOperatorProblemService.getCount4(laId);
        if (count4 < 0) {
            return R.ok().put("info", "单件齐套未完成，无法领工!");
        }

        //3,判断任务是否绑定检验组：
        int count5 = iOperatorProblemService.getCount5(laId);
        if (count5 < 0) {
            return R.ok().put("info", "该任务未绑定检验组，不能领工!");
        }
        //4,判断工序生产配送是否完成：
        int count6 = iOperatorProblemService.getCount6(laId);
        if (count6 > 0) {
            return R.ok().put("info", "该工序配送任务未完成，无法领工!");
        }
        // 5.1 验证设备信息：
        int count7 = iOperatorProblemService.getCount7(laId);
        if (count7 > 0) {
            //5.2 更新任务信息：
            iOperatorProblemService.upLa1(userId, laId);
            iOperatorProblemService.upLa2(userId, laId);
            iOperatorProblemService.upLa3(laId, userId);
            int laStatus = iOperatorProblemService.getLaStatus(laId);
            //5.3调用接口代码
            if (laStatus == 20) {
                //调用mmc接口
                getiInterface(laStatus, laId);
            }
            // 5.4更新交接班信息：
            //查询ma_codice
            String maCodice = iOperatorProblemService.getMc(laId);
            //查询gf_id
            Integer gfId = iOperatorProblemService.getGf(maCodice);//  返回nill
            if (gfId != 0) {
                //查询数量
                int count8 = iOperatorProblemService.getCount8(gfId);
                if (count8 == 0) {
                    //添加数据
                    SGroupShiftLaLL s = new SGroupShiftLaLL();
                    s.setGfId(gfId);
                    s.setLaId(laId);
                    s.setTimeBeginLa(new Date());
                    s.setTimeEndLa(null);
                    s.setTimeBegin(new Date());
                    s.setTimeEnd(null);
                    s.setTimeDuration(null);
                    s.setAcquireHour(null);
                    s.setDiMatricoBegin(0);
                    iOperatorProblemService.insertInfo(s);
                }
            }


            //5.5生成工序单件信息：
            String olCodice = iOperatorProblemService.selectOlCodice(laId);
            int count9 = iOperatorProblemService.getCount9(laId);
            if (count9 == 0) {
                iOperatorProblemService.insertInfo2(laId, olCodice);
                int count10 = iOperatorProblemService.getCount10(laId);
                if (count10 > 0) {
                    iOperatorProblemService.insertInfo3(laId, olCodice);
                }
            }
            //5.6每领取一条往表中插入数据：
            iOperatorProblemService.deleteLaid();
            String maCodice1 = iOperatorProblemService.selectMaCodice(laId);
            int count11 = iOperatorProblemService.getCount11(laId, maCodice1);
            if (count11 == 0) {
                iOperatorProblemService.insertInfo4(laId, maCodice1);
            } else {
                iOperatorProblemService.updateMes(laId, maCodice1);
            }

        }
        return R.ok().put("info", "领取成功");
    }

    //拼接字符串
    public String getStr(int laStatus, int laId) {
        String returnValue = "";
        //设备任务状态信息
        List<Map<String, Object>> info = iOperatorProblemService.getInfo(laId);
        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<LIST>";
        for (Map<String, Object> map : info) {
            xmlstr += "<EquiMission>";
            Object Rc_Codice = map.get("Rc_Codice");
            Object La_Codseq = map.get("La_Codseq");
            Object Mission_State = laStatus;
            Object State_Time = map.get("State_Time");
            Object Get_Number = map.get("Get_Number");
            Object La_id = map.get("La_id");
            Object Ol_codice = map.get("Ol_codice");
            Object ma_codice = map.get("ma_codice");
            Object checkBef_startDate = map.get("checkBef_startDate");
            Object checkZJ_jyy_startDate = map.get("checkZJ_jyy_startDate");
            Object good_Qty = map.get("good_Qty");
            Object Check_Man = map.get("Check_Man");
            xmlstr += "<Rc_Codice>" + Rc_Codice + "</Rc_Codice>";
            xmlstr += "<La_Codseq>" + La_Codseq + "</La_Codseq>";
            xmlstr += "<Mission_State>" + Mission_State + "</Mission_State>";
            xmlstr += "<State_Time>" + State_Time + "</State_Time>";
            xmlstr += "<Get_Number>" + Get_Number + "</Get_Number>";
            xmlstr += "<La_id>" + La_id + "</La_id>";
            xmlstr += "<Ol_codice>" + Ol_codice + "</Ol_codice>";
            xmlstr += "<Ma_codice>" + ma_codice + "</Ma_codice>";
            xmlstr += "<CHECKBEF_STARTDATE>" + checkBef_startDate + "</CHECKBEF_STARTDATE>";
            xmlstr += "<CHECKZJ_JYY_STARTDATE>" + checkZJ_jyy_startDate + "</CHECKZJ_JYY_STARTDATE>";
            xmlstr += "<GOOD_QTY>" + good_Qty + "</GOOD_QTY>";
            xmlstr += "<CHECK_MAN>" + Check_Man + "</CHECK_MAN>";
            xmlstr += "</EquiMission>";
        }
        xmlstr += "</LIST>";
        returnValue = xmlstr;
        return returnValue;
    }

    //调用mmc接口
    public void getiInterface(int laStatus, int laId) {
        String str = getStr(laStatus, laId);
        String xml = WSSoapClient.SoapClientParam("http://192.168.81.106:8080/mmc/soa/ws/EquiMissionService",
                "EquiMission",
                "http://127.0.0.1:8080/webapp",
                "xml",
                str);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("发送设备任务领取状态信息接口调用", str, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("发送设备任务领取状态信息接口调用", str, "失败");
            } else {
                getInterfaceService.insMesLogs("发送设备任务领取状态信息接口调用", "调用MMC接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }

    //开工.判断工号是否停工：
    @GetMapping(value = "/kgHandle")
    public R kgHandle(@RequestParam(value = "laId", defaultValue = "") Integer laId,
                      @RequestParam(value = "laStatuss", defaultValue = "") int laStatus) {

        int i = iOperatorProblemService.getCount12(laId);
        if (i <= 0) {
            return R.ok().put("info", "该工号已停工！");
        }
        //.更新任务信息
        iOperatorProblemService.upLaStatus(laId);
        iOperatorProblemService.upOrdiniDiLavoro(laId);
        //调用mmc接口
        getiInterface(laStatus, laId);
        //5.2更新任务信息
        String maCodice = iOperatorProblemService.getMaCodice(laId);
        //查询数量
        int count13 = iOperatorProblemService.getCount13(maCodice);
        //查询gf_id
        if (count13 != 0) {
            int gfId = iOperatorProblemService.getGfId(maCodice);//主外键问题
            if (gfId != 0) {
                //查询数量
                int count14 = iOperatorProblemService.getCount14(gfId);
                if (count14 == 0) {
                    //添加S_GroupShift_La
                    iOperatorProblemService.insSGroupShiftLa(gfId, laId);
                } else {
                    //修改S_GroupShift_La
                    iOperatorProblemService.upSGroupShiftLa(gfId);
                    iOperatorProblemService.insSGroupShiftLa(gfId, laId);
                }
            }
        }

        //5.3 更新交接班信息：
        //修改S_GroupShift_La_LL
        iOperatorProblemService.upSGroupShiftLaLL(laId);
        //添加S_GroupShift_La
        iOperatorProblemService.insSGroupShiftLa1(laId);
        //修改S_GroupShift_La_LL
        iOperatorProblemService.upSGroupShiftLaLL1(laId);
        return R.ok().put("info", true);
    }


    //报工 报检
    @GetMapping(value = "/bgAllInfo")
    public R bgAllInfo(@RequestParam(value = "laId", defaultValue = "") Integer laId,
                       @RequestParam(value = "maCodice", defaultValue = "") String maCodice,
                       @RequestParam(value = "userName", defaultValue = "") String userName) {
        //查询数量
        int count15 = iOperatorProblemService.getCount15(laId);
        //查询时间，--已报时间@time2fb_time  --总时间@time3cp_ra_time  --定额时间@time1cp_ra_time
        float v1 = iOperatorProblemService.gettime1(laId);
        float v2 = 0;
        if (iOperatorProblemService.gettime2CNT(laId) == 0) {
            v2 = 0;
        } else {
            v2 = iOperatorProblemService.gettime2(laId);
        }
        float v3 = iOperatorProblemService.gettime3(laId);
        float v = v3 - v2;
        //查询FG_times
        int fgTimes = iOperatorProblemService.getFGTimes(laId);
        Map<String, Object> params = new HashMap<>();
        params.put("count15", count15);
        params.put("v", v);
        params.put("v1", v1);
        params.put("fgTimes", fgTimes);
        params.put("laId", laId);

        Map<String, Object> map = new HashMap<>();
        map.put("SY_time", v);
        //查询报工数据
        List<Map<String, Object>> maps = iOperatorProblemService.selBG(params);


        for (Map<String, Object> m : maps) {
            int fg_times = m.get("FG_times") == null ? 0 : Integer.parseInt(m.get("FG_times").toString());
            int os_id = m.get("os_id") == null ? 0 : Integer.parseInt(m.get("os_id").toString());
            //--获取该工序的检验数
            int count16 = iOperatorProblemService.getCount16(laId);
            //--获取该单件该工序的自检合格数
            int count17 = iOperatorProblemService.getCount17(fg_times, laId, os_id);
            //--获取该单件该工序的未自检数
            int count18 = iOperatorProblemService.getCount18(fg_times, laId, os_id);
            if (count16 == count17 && count17 != 0) {
                m.put("check", 0);
            } else if (count16 != count17 && count16 != 0 && count18 == 0) {
                m.put("check", 1);
            } else {
                m.put("check", 2);
            }

        }

        //报工工时
        List<Map<String, Object>> map1 = iOperatorProblemService.selGs(laId);
        map.put("maps", maps);
        map.put("map1", map1);
        //报工人
        List<Map<String, String>> men = iOperatorProblemService.getMen(maCodice);
        map.put("men", men);
        //库位
        String department = getDepartment(userName);
        List<Map<String, Object>> pSnameSel = iOperatorProblemService.getPSnameSel(department);
        map.put("pSnameSel", pSnameSel);

        //1.5.1获取跨月工时：（下文称为KY_Rtime）
        int KY_Rtime = iOperatorProblemService.getKY();
        //1.5.2获取工序总工时：总工时= la_qntprv* cp_ra_time（下文称为La_Time）
        int La_Time = iOperatorProblemService.selLaTime(laId);

        //1.5.3 判断是否提交了专检：
        int count19 = iOperatorProblemService.getCount19(laId);
        map.put("KY_Rtime", KY_Rtime);
        map.put("La_Time", La_Time);
        map.put("count19", count19);
        return R.ok().put("info", map);
    }

    //框2模糊搜索功能
    @GetMapping(value = "/getPSName")
    public R bgAllInfo(@RequestParam(value = "psN", defaultValue = "") String psN,
                       @RequestParam(value = "userName", defaultValue = "") String userName) {
        String department = getDepartment(userName);
        List<Map<String, Object>> pSnameSel1 = iOperatorProblemService.getPSnameSel1(department, psN);
        return R.ok().put("info", pSnameSel1);
    }

    //入库按钮
    @GetMapping(value = "/RKHandle")
    public R RKHandle(@RequestParam(value = "single_No", defaultValue = "") String single_No,
                      @RequestParam(value = "ps_name", defaultValue = "") String ps_name,
                      @RequestParam(value = "laId", defaultValue = "") int laId,
                      @RequestParam(value = "userName", defaultValue = "") String userName) {
        //判断库位是否正确
        int count20 = iOperatorProblemService.getCount20(ps_name);
        if (count20 == 0) {
            return R.error().put("info", "库位输入错误，请重新输入!");
        }
        //判断人员是否正确
        int count21 = iOperatorProblemService.getCount21(userName);
        if (count21 == 0) {
            return R.error().put("info", "人员不正确，请重新填写!");
        }
        String department = getDepartment(userName);
        List<String> singleNo = (List<String>) JSONArray.parse(single_No);
        int num = 0;
        for (int i = 0; i < singleNo.size(); i++) {
            String ERP_Code = singleNo.get(i);
            //判断半成品条码
            int count22 = iOperatorProblemService.getCount22(ERP_Code);
            if (count22 == 0) {
                iOperatorProblemService.insErrorLog(laId, userName, ERP_Code, "非半成品条码，无法入半成品库!");
                break;
            }
            //判断条码
            int count23 = iOperatorProblemService.getCount23(ERP_Code);
            if (count23 == 0) {
                iOperatorProblemService.insErrorLog(laId, userName, ERP_Code, "条码错误，请重新输入!");
                break;
            }
            ERPCode erp = iOperatorProblemService.getERP(ERP_Code);
            String mNum = erp.getMNum();
            String mNo = erp.getMNo();
            String coCodice = erp.getCoCodice();
            String olCodice = erp.getOlCodice();
            String mName = erp.getMName();
            String jldw = erp.getJldw();
            int sum = iOperatorProblemService.selSumW(ERP_Code, department);
            if (sum > 1 || sum < 0) {
                iOperatorProblemService.insErrorLog(laId, userName, ERP_Code, "条码错误，请重新输入!");
                break;
            }
            int wsStatus = iOperatorProblemService.selWsStatus(ERP_Code, department);
            if (wsStatus == 1) {
                //-------------------------------------------------------------------------------------------------------------------------
                //查询pa_name1
                String psName1 = iOperatorProblemService.selPsName1(ERP_Code);
                //查询出库数量qty
                int qty = iOperatorProblemService.selQty(ERP_Code, department, psName1);
                if (qty - 1 < 0) {
                    iOperatorProblemService.insErrorLog(laId, userName, ERP_Code, "库存不足!");
                    break;
                }
                if (psName1 == null || psName1 == "") {
                    iOperatorProblemService.insErrorLog(laId, userName, ERP_Code, "库位为空!!!");
                    break;
                }
                int numOut = iOperatorProblemService.selNumOut(mNum, department);// @num_out IS NOT NULL AND @num_out > 0
                if (numOut > 0) {
                    iOperatorProblemService.inserWareStorage(mNum, userName, psName1, ERP_Code, coCodice, olCodice, department);
                    //更新库存表数据
                    iOperatorProblemService.upWareLibrary(mNum, department);
                    iOperatorProblemService.upWareLibKW(mNum, psName1, department, coCodice);
                    iOperatorProblemService.updaIs(mNum, psName1, department, ERP_Code);
                } else {
                    iOperatorProblemService.insErrorLog(laId, userName, ERP_Code, "库存不足!!!");
                    break;
                }
            }
            //-----------------------------------------------------------------------------------------
            //添加数据Ware_Storage
            iOperatorProblemService.inserWareStorager(mNum, userName, ps_name, ERP_Code, coCodice, department, olCodice);
            int size = iOperatorProblemService.getSize(mNum, department);
            if (size < 0) {
                //添加数据
                WareLibrary wareLibrary = new WareLibrary();
                wareLibrary.setWhId(11);
                wareLibrary.setArCodice(mNum);
                wareLibrary.setQty(1f);
                wareLibrary.setCreateDate(new Date());
                wareLibrary.setLastModify(new Date());
                wareLibrary.setNote(null);
                wareLibrary.setDepartment(department);
                iOperatorProblemService.insertWareLibrary(wareLibrary);
            } else {
                //修改表
                WareLibrary wareLibrary = new WareLibrary();
                wareLibrary.setArCodice(mNum);
                wareLibrary.setDepartment(department);
                iOperatorProblemService.upWareLibrary1(wareLibrary);
            }
            //查询总数
            int wlKtotal = iOperatorProblemService.getWLKtotal(mNum, ps_name, coCodice, department);

            if (wlKtotal == 0) {
                WareLibKW wareLibKW = new WareLibKW();
                wareLibKW.setWhId(11);
                wareLibKW.setPsName(ps_name);
                wareLibKW.setArCodice(mNum);
                wareLibKW.setQty(1f);
                wareLibKW.setCoCodice(coCodice);
                wareLibKW.setCreateDate(new Date());
                wareLibKW.setLastDate(new Date());
                wareLibKW.setNote(null);
                wareLibKW.setDepartment(department);
                //添加数据
                iOperatorProblemService.insertInfo1(wareLibKW);
            } else {
                WareLibKW wareLibKW = new WareLibKW();
                wareLibKW.setArCodice(mNum);
                wareLibKW.setPsName(ps_name);
                wareLibKW.setWhId(11);
                wareLibKW.setDepartment(department);
                wareLibKW.setCoCodice(coCodice);
                iOperatorProblemService.updateWLK(wareLibKW);
            }
            //查询Ware_Lib_KC
            int i1 = iOperatorProblemService.seleWareLibKC(mNum, ps_name, department, ERP_Code);
            if (i1 > 0) {
                //修改Ware_Lib_KC
                iOperatorProblemService.updaWareLibKC(mNum, ps_name, department, ERP_Code);
            } else {
                //添加Ware_Lib_KC
                iOperatorProblemService.inseWareLibKC(department, ps_name, mNum, mNo, mName, coCodice, olCodice, ERP_Code, jldw);
            }
            num++;
        }

        return R.ok().put("info", num);
    }


    //报工按钮
    @GetMapping(value = "/BGHandle")
    public R BGHandle(@RequestParam(value = "laId", defaultValue = "") int laId,
                      @RequestParam(value = "osId", defaultValue = "") String osId,
                      @RequestParam(value = "sl", defaultValue = "") String sl,
                      @RequestParam(value = "gs", defaultValue = "") String gs,
                      @RequestParam(value = "bgMen", defaultValue = "") String bgMen,
                      @RequestParam(value = "strBJSingle_No", defaultValue = "") String strBJSingle_No,
                      @RequestParam(value = "userName", defaultValue = "") String userName) {


//        添加数据FeedBack
        iOperatorProblemService.insFeedBack(laId, sl, gs, bgMen, strBJSingle_No, userName);
        //查询fd_Id
        String fdId = iOperatorProblemService.selFdId(laId);
        List<Integer> parse = (List<Integer>) JSON.parse(osId);
        for (Integer os_id : parse) {
            int i = iOperatorProblemService.selOLLaSingles(os_id, laId);
            if (i == 0) {
                //添加数据
                iOperatorProblemService.insOLLaSingle(os_id, laId, fdId);

            } else {
                //修改数据
                iOperatorProblemService.update(fdId, os_id, laId);
            }
        }

        return R.ok().put("info", "报工完成");
    }

    //跨月报工按钮
    @GetMapping(value = "/KYBGHandle")
    public R KYBGHandle(@RequestParam(value = "laId", defaultValue = "") int laId,
                        @RequestParam(value = "osId", defaultValue = "") String osId,
                        @RequestParam(value = "sl", defaultValue = "") String sl,
                        @RequestParam(value = "gs", defaultValue = "") String gs,
                        @RequestParam(value = "bgMen", defaultValue = "") String bgMen,
                        @RequestParam(value = "strBJSingle_No", defaultValue = "") String strBJSingle_No,
                        @RequestParam(value = "userName", defaultValue = "") String userName) {

        //判断任务是否暂停
        int count24 = iOperatorProblemService.getCount24(laId);
        if (count24 < 0) {
            return R.ok().put("info", "该任务已暂停，无法报工!");
        }
//        添加数据FeedBack
        iOperatorProblemService.insKYFeedBack(laId, sl, gs, bgMen, strBJSingle_No, userName);
        //查询fd_Id
        String fdId = iOperatorProblemService.selFdId(laId);
        List<Integer> parse = (List<Integer>) JSON.parse(osId);
        for (Integer os_id : parse) {
            int i = iOperatorProblemService.selOLLaSingles(os_id, laId);
            if (i == 0) {
                //添加数据
                iOperatorProblemService.insOLLaSingle(os_id, laId, fdId);

            } else {
                //修改数据
                iOperatorProblemService.update(fdId, os_id, laId);
            }
        }
        return R.ok().put("info", "跨月报工完成");
    }

    //撤销报工按钮
    @GetMapping(value = "/CXBGHandle")
    public R CXBGHandle(@RequestParam(value = "fdId", defaultValue = "") String fdId,
                        @RequestParam(value = "userName", defaultValue = "") String userName) {
        List<Integer> fdId1 = (List<Integer>) JSONArray.parse(fdId);
        for (Integer fdId2 : fdId1) {
            //判断任务是否满足撤销条件
            Map<String, Object> stringObjectMap = iOperatorProblemService.selFeedBack(fdId2, userName);
            if (stringObjectMap == null) {
                return R.ok().put("info", "当前用户不是该数据创建者，无法撤销");
            } else {
                if ((int) stringObjectMap.get("Is_KY") == 1) {
                    return R.ok().put("info", "当前数据为跨月工时汇报，无法删除！");
                } else {
                    iOperatorProblemService.deleFeedBack(fdId2, userName);
                }
            }
        }
        return R.ok().put("info", "撤销完成！！！");
    }

    @GetMapping(value = "/dialogTable")
    public R dialogTable(@RequestParam(value = "laId", defaultValue = "") String laId) {
        List<Map<String, Object>> stringObjectMap = iOperatorProblemService.selLJ(laId);
        return R.ok().put("info", stringObjectMap);
    }

    @GetMapping(value = "/keyupEn")
    public R keyupEn(@RequestParam(value = "laId", defaultValue = "") String laId,
                     @RequestParam(value = "userName", defaultValue = "") String userName,
                     @RequestParam(value = "ERP_Code", defaultValue = "") String ERP_Code) {
        //查询BD_MeaJD_CheckConfig
        int count25 = iOperatorProblemService.getCount25(ERP_Code);
        if (count25 > 0) {
            //查询CheckMachine_List
            int count26 = iOperatorProblemService.getCount26(laId, ERP_Code);
            if (count26 == 0) {
                //查询BD_MeaJD_CheckConfig
                Map<String, Object> map = iOperatorProblemService.selBDMeaJDCheckConfig(ERP_Code);
                Date lastCheckDate = (Date) map.get("LASTCHECKDATE");
                Date nextCheckDate = (Date) map.get("NEXTCHECKDATE");
                String checkperiod = (String) map.get("CHECKPERIOD");
                //添加数据CheckMachine_List
                int i = iOperatorProblemService.insCheckMachineList(laId, userName, ERP_Code, lastCheckDate, nextCheckDate, checkperiod);

            } else {
                //修改CheckMachine_List
                iOperatorProblemService.upCheckMachineList(laId, ERP_Code);
            }
        } else {
            return R.ok().put("info", "条码不存在！！！");
        }
        return R.ok().put("info", "操作成功");
    }


    @GetMapping(value = "/deleteCM")
    public R deleteCM(@RequestParam(value = "id", defaultValue = "") String id) {
        iOperatorProblemService.deleteCheckMachineList(id);
        return R.ok().put("info", "删除成功！！！");
    }

    //首检界面
    @GetMapping(value = "/seleSJ")
    public R seleSJ(@RequestParam(value = "laId", defaultValue = "") int laId,
                    @RequestParam(value = "os_id", defaultValue = "") int os_id) {
        Map<String, Object> map = new HashMap<>();
        //修改首检时间Checkfirst
        iOperatorProblemService.upCheckfirst(laId);
        List<Map<String, Object>> maps = iOperatorProblemService.seleSJ(laId, os_id);
        map.put("maps", maps);

        //炉批号pici
        String pici = iOperatorProblemService.selecpici(laId);
        map.put("pici", pici);

        //下拉框可选值的SQL
        List<Map<String, Object>> sql = iOperatorProblemService.selSql();
        map.put("sql", sql);
        //查状态做判断用
        int laStatus = iOperatorProblemService.getLaStatus(laId);
        map.put("laStatus", laStatus);
        return R.ok().put("info", map);
    }


    //首检添加按钮
    @GetMapping(value = "/checkTJ")
    public R checkTJ(@RequestParam(value = "laId", defaultValue = "") int laId,
                     @RequestParam(value = "os_id", defaultValue = "") int os_id,
                     @RequestParam(value = "userName", defaultValue = "") String userName,
                     @RequestParam(value = "JY_Info", defaultValue = "") String JY_Info,
                     @RequestParam(value = "checkResult", defaultValue = "") String checkResult,
                     @RequestParam(value = "resultStatus", defaultValue = "") String resultStatus) {
        int num = 1;
        //查询数量
        int count27 = iOperatorProblemService.getCount27(laId);
        if (count27 > 0) {
            //查询最大值@num
            num = iOperatorProblemService.getNum(laId);
            num = num + 1;
        }
        iOperatorProblemService.insLAPartOpInfo(laId, JY_Info, num);
        int lp_Id = iOperatorProblemService.selLpid();
        //添加FristCheck
        iOperatorProblemService.insFristCheck(lp_Id, os_id, userName, checkResult, resultStatus);

        int count28 = iOperatorProblemService.getCount28(os_id, laId);
        if (count28 == 0) {
            iOperatorProblemService.instOLLaSingle(os_id, laId);
        }
        return R.ok().put("info", "添加成功");
    }

    //首检删除按钮
    @GetMapping(value = "/checkSC")
    public R checkSC(@RequestParam(value = "lpId", defaultValue = "") String lpId,
                     @RequestParam(value = "laId", defaultValue = "") int laId,
                     @RequestParam(value = "os_id", defaultValue = "") int os_id) {
        List<Integer> lpid = (List<Integer>) JSONArray.parse(lpId);
        //int lp_Id = Integer.valueOf(lpId.substring(1, lpId.length() - 1));
        for (int lp_Id : lpid) {
            int count29 = iOperatorProblemService.getCount29(lp_Id, laId);
            if (count29 > 0) {
                //删除表
                iOperatorProblemService.delFristCheckItem(lp_Id, os_id);
                iOperatorProblemService.delFristCheck(lp_Id, os_id);
                iOperatorProblemService.delLAPartOpInfo(lp_Id, laId);
                iOperatorProblemService.delOLLaSingle(os_id, laId);
            } else {
                return R.ok().put("info", "数据为原基础维护数据，无法删除！");
            }
        }
        return R.ok().put("info", "删除成功！！！");
    }

    //laStatus
    @GetMapping(value = "/laStatus")
    public R laStatus(@RequestParam(value = "laId", defaultValue = "") int laId) {
        String s = iOperatorProblemService.selLastatu(laId);
        return R.ok().put("info", s);
    }

    @GetMapping(value = "/saveInfo")
    public R saveInfo(@RequestParam(value = "laId", defaultValue = "") int laId,
                      @RequestParam(value = "os_id", defaultValue = "") int os_id,
                      @RequestParam(value = "userName", defaultValue = "") String userName,
                      @RequestParam(value = "paramss", defaultValue = "") String paramss) {

        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        for (Map<String, Object> map : parse) {
            int lp_id = (int) map.get("lp_Id");
            String fcs_Info = (String) map.get("fcs_Info");
            String fcs_Result = (String) map.get("fcs_Result");
            String fcs_status = (String) map.get("fcs_status");
            String fcs_symbol = (String) map.get("fcs_symbol");

            int count30 = iOperatorProblemService.getCount30(lp_id, os_id);
            if (count30 == 0) {
                //添加数据
                int i = iOperatorProblemService.instFristCheck(lp_id, os_id, userName, fcs_Info, fcs_Result, fcs_status, fcs_symbol);
                int count31 = iOperatorProblemService.getCount31(lp_id, os_id);
                if (count31 == 0) {
                    int a = iOperatorProblemService.instCheckResult(lp_id, os_id, userName, fcs_Info, fcs_Result, fcs_status, fcs_symbol);
                } else {
                    int s = iOperatorProblemService.updaCheckResult(fcs_Info, fcs_Result, fcs_status, fcs_symbol, lp_id, os_id);
                }
            } else {
                int c = iOperatorProblemService.updatFristCheck(fcs_Info, fcs_Result, fcs_status, fcs_symbol, lp_id, os_id);
                int f = iOperatorProblemService.updaCheckResult(fcs_Info, fcs_Result, fcs_status, fcs_symbol, lp_id, os_id);
                int count31 = iOperatorProblemService.getCount31(lp_id, os_id);
                if (count31 == 0) {
                    int e = iOperatorProblemService.instCheckResult(lp_id, os_id, userName, fcs_Info, fcs_Result, fcs_status, fcs_symbol);
                } else {
                    int v = iOperatorProblemService.updaCheckResult(fcs_Info, fcs_Result, fcs_status, fcs_symbol, lp_id, os_id);
                }
            }
            int count32 = iOperatorProblemService.seOLLaSingle(os_id, laId);
            if (count32 == 0) {
                int l = iOperatorProblemService.inOLLaSingle(os_id, laId);
            }
        }
        return R.ok().put("info", "首检保存成功！");
    }

    //----------------------------------------------------------------
    //提交首检
    @GetMapping(value = "/lastCheck")
    public R lastCheck(@RequestParam(value = "laId", defaultValue = "") int laId,
                       @RequestParam(value = "os_id", defaultValue = "") int os_id) {
        List<OLLaSingle> olLaSingle = iOperatorProblemService.selOLLaSingle(laId, os_id);
        if (olLaSingle == null) {
            return R.ok().put("info", "请先保存再提交!");
        }
        iOperatorProblemService.updaLavori(laId);
        iOperatorProblemService.getCount01(laId, os_id);
        iOperatorProblemService.inserOLLaSingle(laId, os_id);
        iOperatorProblemService.updatOLLaSingle(laId, os_id);
        int laid = Integer.valueOf(laId);
        getiInterface(30, laid);
        return R.ok().put("info", "首检提交成功!");
    }

    //自检数据
    @GetMapping(value = "/oneselfCjeck")
    public R oneselfCjeck(@RequestParam(value = "laId", defaultValue = "") int laId,
                          @RequestParam(value = "os_id", defaultValue = "") int os_id) {
        Map<String, Object> map = new HashMap<>();
        //查询FG_times
        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
        //界面显示数据Sub_ministry_1_bg2_zj_select
        List<Map<String, Object>> maps = iOperatorProblemService.selSubMinistry(os_id, FG_times, laId);
        map.put("maps", maps);
        //炉批号pici
        String pici = iOperatorProblemService.selecpici(laId);
        map.put("pici", pici);
        //下拉框可选值的SQL
        List<Map<String, Object>> sql = iOperatorProblemService.selSql();
        map.put("sql", sql);
        //查状态做判断用
        int laStatus = iOperatorProblemService.getLaStatus(laId);
        map.put("laStatus", laStatus);
        return R.ok().put("info", map);
    }

    //自检添加
    @GetMapping(value = "/checkTJZJ")
    public R checkTJZJ(@RequestParam(value = "laId", defaultValue = "") int laId,
                       @RequestParam(value = "os_id", defaultValue = "") int os_id,
                       @RequestParam(value = "userName", defaultValue = "") String userName,
                       @RequestParam(value = "JY_Info", defaultValue = "") String JY_Info,
                       @RequestParam(value = "checkResult", defaultValue = "") String checkResult,
                       @RequestParam(value = "resultStatus", defaultValue = "") String resultStatus) {

        //查询FG_times
        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
        //查询数量
        int num = 1;
        int count27 = iOperatorProblemService.getCount27(laId);
        if (count27 > 0) {
            //查询最大值@num
            num = iOperatorProblemService.getNum(laId);
            num = num + 1;
        }
        int i = iOperatorProblemService.insLAPartOpInfo(laId, JY_Info, num);
        int lp_Id = iOperatorProblemService.selLpid();
        int i1 = iOperatorProblemService.iCheckResul(lp_Id, os_id, userName, checkResult, resultStatus, FG_times);
        int count28 = iOperatorProblemService.getCount28(os_id, laId);
        if (count28 == 0) {
            int i2 = iOperatorProblemService.sOL_La_Single(os_id, laId, FG_times);
        }
        return R.ok().put("info", "添加成功");
    }

    //自检删除
    @GetMapping(value = "/checkTJSC")
    public R checkTJSC(@RequestParam(value = "lpId", defaultValue = "") String lpId,
                       @RequestParam(value = "laId", defaultValue = "") int laId,
                       @RequestParam(value = "os_id", defaultValue = "") int os_id) {
        List<Integer> lpid = (List<Integer>) JSONArray.parse(lpId);
        //查询FG_times
        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
        for (int lp_Id : lpid) {
            int count29 = iOperatorProblemService.getCount29(lp_Id, laId);
            if (count29 > 0) {
                //自检删除
                int i = iOperatorProblemService.deCheckResultItem(lp_Id, os_id);
                int i1 = iOperatorProblemService.deCheckResult(lp_Id, os_id, FG_times);
                int i2 = iOperatorProblemService.deLAPartOpInfo(lp_Id, laId);
            } else {
                return R.ok().put("info", "数据为原基础维护数据，无法删除!");
            }
        }
        return R.ok().put("info", "删除成功！");
    }

    //自检保存
    @GetMapping(value = "/ZJsaveInfo")
    public R ZJsaveInfo(@RequestParam(value = "laId", defaultValue = "") int laId,
                        @RequestParam(value = "os_id", defaultValue = "") int os_id,
                        @RequestParam(value = "userName", defaultValue = "") String userName,
                        @RequestParam(value = "paramss", defaultValue = "") String paramss) {

        //查询FG_times
        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        for (Map<String, Object> map : parse) {
            int lp_id = (int) map.get("lp_Id");
            String cs_Info = (String) map.get("cs_Info");
            String cs_Result = (String) map.get("cs_Result");
            String cs_status = (String) map.get("cs_status");
            String cs_symbol = (String) map.get("cs_symbol");
            //自检保存
            int count33 = iOperatorProblemService.getCount33(lp_id, os_id, FG_times);
            if (count33 == 0) {
                int i = iOperatorProblemService.insertCheckResult(lp_id, os_id, cs_Info, cs_Result, cs_status, userName, cs_symbol, FG_times);
            } else {
                int i = iOperatorProblemService.updateCheckResult(cs_Info, cs_Result, cs_status, cs_symbol, lp_id, os_id, FG_times);
            }
            int count30 = iOperatorProblemService.selOLLaSingl(os_id, laId);
            if (count30 == 0) {
                int i = iOperatorProblemService.insertOLLaSingle(os_id, laId);
            } else {
                int i = iOperatorProblemService.updateOLLaSingle(os_id, laId);
                int i1 = iOperatorProblemService.upUnqualifiedList(laId, os_id);
            }
        }
        return R.ok().put("info", "自检保存成功！");
    }

    //合并保存
    @GetMapping(value = "/mergeSave")
    public R mergeSave(@RequestParam(value = "laId", defaultValue = "") int laId,
                       @RequestParam(value = "os_id", defaultValue = "") int os_id,
                       @RequestParam(value = "ol_codice", defaultValue = "") String ol_codice,
                       @RequestParam(value = "userName", defaultValue = "") String userName,
                       @RequestParam(value = "paramss", defaultValue = "") String paramss) {


        //查询FG_times
        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
        //界面显示数据Sub_ministry_1_bg2_zj_select
        List<Map<String, Object>> maps = iOperatorProblemService.selSubMinistry(os_id, FG_times, laId);
        for (Map<String, Object> map : maps) {
            if (map.get("cs_status") == "" || map.get("cs_status") == null) {
                return R.ok().put("info", "数据未填写完整，无法合并保存!");
            }
        }
        //查询哪些单件没有首检和自检-------------------------
        List<Integer> list = iOperatorProblemService.selOLSingle(ol_codice, laId);
        if (list.size() > 0) {
            for (Integer osid : list) {
                //记录日志
                String s = osid + "";
                iOperatorProblemService.insWriteOSID(laId, s);
                List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
                for (Map<String, Object> map : parse) {
                    int lp_id = (int) map.get("lp_Id");
                    String cs_Info = (String) map.get("cs_Info");
                    String cs_Result = (String) map.get("cs_Result");
                    String cs_status = (String) map.get("cs_status");
                    String cs_symbol = (String) map.get("cs_symbol");
                    //自检保存
                    int count33 = iOperatorProblemService.getCount33(lp_id, osid, FG_times);
                    if (count33 == 0) {
                        int i = iOperatorProblemService.insertCheckResult(lp_id, osid, cs_Info, cs_Result, cs_status, userName, cs_symbol, FG_times);
                    } else {
                        int i = iOperatorProblemService.updateCheckResult(cs_Info, cs_Result, cs_status, cs_symbol, lp_id, osid, FG_times);
                    }
                    int count30 = iOperatorProblemService.selOLLaSingl(lp_id, osid);
                    if (count30 == 0) {
                        int i = iOperatorProblemService.insertOLLaSingle(osid, laId);
                    } else {
                        int i = iOperatorProblemService.updateOLLaSingle(osid, laId);
                        int i1 = iOperatorProblemService.upUnqualifiedList(laId, osid);
                    }
                }
            }
        }
        return R.ok().put("info", "合并保存成功！");
    }

    //提交专检新
    @GetMapping(value = "/subCheck")
    public R subCheck(@RequestParam(value = "laId", defaultValue = "") int laId) {
        //查找一个os_id
        int os_id = iOperatorProblemService.selectosidone(laId);
//        List<Map<String, Object>> maposid = iOperatorProblemService.selectosid(laId);
//        for (Map<String, Object> m : maposid) {
//            int os_id = Integer.parseInt(m.get("os_id").toString());
////            System.out.println("os_id = " + os_id);
//        }
        //查询FG_times
        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
        //提交专检
        //--判断该工序下所有工序和工步的单件是否自检完成
        int count34 = iOperatorProblemService.getCount34(laId, FG_times);
        if (count34 == 0) {
            //--民品划线工序不走专检
            //--单件是否合格
            int count35 = iOperatorProblemService.getCount35(laId);
            if (count35 > 0) {
                //工序下所有单件都完成自检，循环单件os_id是否合格
                List<Map<String, Object>> maposid = iOperatorProblemService.selectosid(laId);
                for (Map<String, Object> m : maposid) {
                    os_id = Integer.parseInt(m.get("os_id").toString());
                    // System.out.println("os_id = " + os_id);
                    //查询FG_times
                    FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
                    int count36 = iOperatorProblemService.getCount36(laId, FG_times, os_id);
                    if (count36 > 0) {
                        //修改OL_La_Single
                        int i = iOperatorProblemService.upOLLaSinglea(os_id, laId);
                    } else {
                        int i = iOperatorProblemService.upOLLaSingleb(os_id, laId);
                        int i1 = iOperatorProblemService.upLavoria(laId);
                    }
                }
            } else {
                int count37 = iOperatorProblemService.getCount37(laId);
                if (count37 == 0) {
                    return R.ok().put("info", "没有自检信息，需新增自检信息！");
                }
                int i = iOperatorProblemService.upLavorib(laId);
                int i1 = iOperatorProblemService.upLavoric(laId);
                //存储过程S_GroupShift_end
                String maCodice = iOperatorProblemService.seMacodice(laId);
                int count38 = iOperatorProblemService.getCount38(maCodice);
                if (count38 == 0) {
                    return R.ok().put("info", "设备信息为空！！！");
                } else {
                    //查询gf_id
                    int gf_id = iOperatorProblemService.seGfid(maCodice);
                    int count39 = iOperatorProblemService.getCount39(gf_id);
                    if (count39 == 0) {
                        int i2 = iOperatorProblemService.insSGroupShiftLaa(gf_id);
                    } else {
                        int i2 = iOperatorProblemService.upSGroupShiftLaa(gf_id);
                        int i3 = iOperatorProblemService.insSGroupShiftLaa(gf_id);
                    }
                }
                //存储过程transport_real_demandtime
                //--当前设备的下一道工序
                int laIda = iOperatorProblemService.seLaidshebeinext(maCodice);

                float la_codseq = iOperatorProblemService.seLaCodseq(laId);
                // --当前批次的下一道工序
                int laIdb = iOperatorProblemService.seLaidpicinext(laId, la_codseq);
                int i2 = iOperatorProblemService.upTimea(laIda);
                int i3 = iOperatorProblemService.upTimeb(laIdb);
            }
        } else {
            return R.ok().put("info", "自检未全部完成!");
        }
        // ----------
        int la_status = 45;
        Integer la = Integer.valueOf(laId);
        getiInterface(la_status, la);
        return R.ok().put("info", "提交专检完成！");
    }

//    //提交专检(未改位置前，在自检里提交专检)
//    @GetMapping(value = "/subCheck")
//    public R subCheck(@RequestParam(value = "laId", defaultValue = "") int laId,
//                      @RequestParam(value = "os_id", defaultValue = "") int os_id) {
//        //查询FG_times
//        int FG_times = iOperatorProblemService.selFGtimes(laId, os_id);
//        //提交专检
//        //--判断该工序下所有工序和工步的单件是否自检完成
//        int count34 = iOperatorProblemService.getCount34(laId, FG_times);
//        if (count34 == 0) {
//            //--民品划线工序不走专检
//            //--单件是否合格
//            int count35 = iOperatorProblemService.getCount35(laId);
//            if (count35 > 0) {
//                int count36 = iOperatorProblemService.getCount36(laId, FG_times, os_id);
//                if (count36 > 0) {
//                    //修改OL_La_Single
//                    int i = iOperatorProblemService.upOLLaSinglea(os_id, laId);
//                } else {
//                    int i = iOperatorProblemService.upOLLaSingleb(os_id, laId);
//                    int i1 = iOperatorProblemService.upLavoria(laId);
//                }
//            } else {
//                int count37 = iOperatorProblemService.getCount37(laId);
//                if (count37 == 0) {
//                    return R.ok().put("info", "没有自检信息，需新增自检信息！");
//                }
//                int i = iOperatorProblemService.upLavorib(laId);
//                int i1 = iOperatorProblemService.upLavoric(laId);
//                //存储过程S_GroupShift_end---------------------------------------
//                String maCodice = iOperatorProblemService.seMacodice(laId);
//                int count38 = iOperatorProblemService.getCount38(maCodice);
//                if (count38 == 0) {
//                    return R.ok().put("info", "设备信息为空！！！");
//                } else {
//                    //查询gf_id
//                    int gf_id = iOperatorProblemService.seGfid(maCodice);
//                    int count39 = iOperatorProblemService.getCount39(gf_id);
//                    if (count39 == 0) {
//                        int i2 = iOperatorProblemService.insSGroupShiftLaa(gf_id);
//                    } else {
//                        int i2 = iOperatorProblemService.upSGroupShiftLaa(gf_id);
//                        int i3 = iOperatorProblemService.insSGroupShiftLaa(gf_id);
//                    }
//                }
//                //存储过程transport_real_demandtime
//                //--当前设备的下一道工序
//                int laIda = iOperatorProblemService.seLaidshebeinext(maCodice);
//
//                float la_codseq = iOperatorProblemService.seLaCodseq(laId);
//                // --当前批次的下一道工序
//                int laIdb = iOperatorProblemService.seLaidpicinext(laId, la_codseq);
//                int i2 = iOperatorProblemService.upTimea(laIda);
//                int i3 = iOperatorProblemService.upTimeb(laIdb);
//            }
//        } else {
//            return R.ok().put("info", "自检未全部完成!");
//        }
//        int la_status = 45;
//        Integer la = Integer.valueOf(laId);
//        getiInterface(la_status, la);
//        return R.ok().put("info", "提交专检完成！");
//    }

    //测试用
    @GetMapping(value = "/a")
    public R a() {
        return R.error();
    }

    //暂停
    /*
     * laId 报工单号
     * userId 用户ID
     */
    @AceAuth("报工-暂停")
    @RequestMapping(value = "/pauseReport", method = RequestMethod.GET)
    public R PauseReport(@RequestParam("laId") String laId,
                         @RequestParam("userId") String userId,
                         @RequestParam("reas") String reas,
                         @RequestParam("maco") String maco,
                         @RequestParam("stat") String stat) {
        int flg = iOperatorProblemService.getIsPaused(laId);
        if (flg > 0) {
            return R.error().put("stat", "暂停过，表La_zanting有重复记录.");
        } else {
            int i = iOperatorProblemService.insPause(laId, maco, stat, reas, userId);
            //数据写入成功
            if (i > 0) {
                //更新任务状态为23
                iOperatorProblemService.upLavoriStat("23", laId);

                int res = setLaStatus(laId, maco);
                if (res == 0) {
                    //调用mmc接口
                    getiInterface(23, Integer.parseInt(laId));
                    return R.ok().put("stat", "S_GroupShift_La新增成功.");
                } else if (res == 1) {
                    return R.error().put("stat", "S_GroupShift_La新增失败.");
                } else {
                    return R.error().put("stat", "S_GroupShift_Fm" + maco + "无信息。");
                }
            } else {
                return R.error().put("stat", "S_GroupShift_Fm" + maco + "无信息。");
            }
        }
    }

    //恢复
    /*
     * laId 报工单号
     * userId 用户ID
     */
    @AceAuth("报工-恢复")
    @RequestMapping(value = "/recoveryReport", method = RequestMethod.GET)
    public R RecoveryReport(@RequestParam("laId") String laId,
                            @RequestParam("maco") String maco) {
        //查询暂停前状态
        String old_sta = iOperatorProblemService.getOldStaBylaId(laId);
        //用暂停前状态更新任务状态
        iOperatorProblemService.upLavoriStat(old_sta, laId);
        //根据设备Id更新设备表的任务Id
        iOperatorProblemService.upMacchineLaid(laId, maco);
        //更新暂停表的恢复时间
        iOperatorProblemService.upLaZThfsj(laId);

        int res = setLaStatus(laId, maco);
        if (res == 0) {
            //调用mmc接口
            getiInterface(Integer.parseInt(old_sta), Integer.parseInt(laId));
            return R.ok().put("stat", "S_GroupShift_La新增成功");
        } else if (res == 1) {
            return R.error().put("stat", "S_GroupShift_La新增失败");
        } else {
            return R.error().put("stat", "S_GroupShift_Fm" + maco + "信息。");
        }
    }

    public int setLaStatus(String Laid, String macodice) {

        int j = iOperatorProblemService.getIsInGroupShift(macodice);
        //合法写入
        if (j > 0) {
            //查询设备在分组中分组Id最大值
            int maxGfId = iOperatorProblemService.getMaxGroupShift(macodice);

            //查询该分组Id在La表的数量
            int gfidCn = iOperatorProblemService.getCnGroupShiftLa(String.valueOf(maxGfId));
            //没有，则插入一条记录 否则更新该记录
            if (gfidCn == 0) {
                int k = iOperatorProblemService.insGfLa(Integer.parseInt(Laid), maxGfId);
                if (k == 1) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                iOperatorProblemService.upGfLa(maxGfId);
                int m = iOperatorProblemService.insGfLa(Integer.parseInt(Laid), maxGfId);
                if (m == 1) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    //机加零件配送
    //    @AceAuth("获取信息列表并分页")
    @RequestMapping(value = "dispatchJjInfo", method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "laId") int laId) {
        int laid = iOperatorProblemService.getlaId(laId);
        int rcid = iOperatorProblemService.getrcId(laId);
        //laid = 338449;//测试用
        //rcid = 60729;//测试用

        Page<DispatchJjModel> page = new Page<>(current, size);
        IPage<DispatchJjModel> pageList = iOperatorProblemService.getdispatchJjInfo(page, laid, rcid);
        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "dispatchJjInfopre", method = RequestMethod.GET)
    public R dispatchJjInfopre(@RequestParam(value = "current1", defaultValue = "1") Integer current1,
                               @RequestParam(value = "size1", defaultValue = "10") Integer size1,
                               @RequestParam(value = "laId") int laId) {
        int laid = iOperatorProblemService.getlaId(laId);
        int rcid = iOperatorProblemService.getrcId(laId);
        Integer startNum = (current1 - 1) * size1 + 1;
        Integer endNum = current1 * size1;
        int buttonFlag = 1;
        //laid = 592224;//测试用
        //rcid = 111142;//测试用
        int total1 = iOperatorProblemService.getTotalPre(laid, rcid);
        List<DispatchJjModel> pageList1 = iOperatorProblemService.getdispatchJjInfoPre(laid, rcid, startNum, endNum);
        if (pageList1 == null || pageList1.isEmpty())
            buttonFlag = 0;
        Map<String, Object> map = new HashMap<>();
        map.put("pageList1", pageList1);
        map.put("total1", total1);
        map.put("buttonFlag", buttonFlag);
        return R.ok().put("map", map);

//        Integer startNum = (current1 - 1) * size1 + 1;
//        Integer endNum = current1 * size1;
//        return R.ok().put("page", pageList);
    }

    @RequestMapping(value = "JJPreview", method = RequestMethod.GET)
    public R JJPreview(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                       @RequestParam(value = "laId") int laId,
                       @RequestParam(value = "userName", defaultValue = "") String userName) {
        int rcid = iOperatorProblemService.getrcId(laId);
        Date date = new Date();
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        String pstype = "ZPLJ";
        //配送主表是否存在该项(laid在、未配送)
        int countPsMain = iOperatorProblemService.countPsMain(laId, pstype);
        if (countPsMain == 0) {
            String count = "0000";
            SimpleDateFormat format = new SimpleDateFormat("yyyyMMDD");
            String psCode = "PS" + format.format(date) + count;
            //判断主表中PS_Code是否从0000开始
            String psCodeN = iOperatorProblemService.selectPsMainpsCode();
            if (psCodeN != null && psCodeN.length() != 0) {
                int pc = Integer.parseInt(psCodeN.substring(psCodeN.length() - 4)) + 1;
                psCode = psCodeN.substring(0, (psCodeN.length() - Integer.toString(pc).length())) + pc;
            }
            //添加配送主表
            iOperatorProblemService.insPSListMain(laId, psCode, userName, pstype);
        }
        String psCode = iOperatorProblemService.selectPsMainpsCodeold(laId, pstype);
        int Id = iOperatorProblemService.selectPsMainId(psCode);
        //配送子表中该任务下是否有配送
        int countPsItem = iOperatorProblemService.countPsItem(laId, pstype);
        if (countPsItem == 0) {
            //添加配送子表
            for (Map<String, Object> map : parse) {
                // int Id = (int) map.get("ID");
                String arUdm2 = (String) map.get("arUdm2"); //物料编码
                String arDesart = (String) map.get("arDesart"); //物料名称
                String drawno = (String) map.get("drawno"); //零件图号
                String materialSpec = (String) map.get("materialSpec"); //规格型号
                String bomCLPH = (String) map.get("bomCLPH"); //材料牌号
                int dbQtanec = (int) map.get("dbQtanec"); //数量
                int qtyPs = (int) map.get("qtyPs"); //配送数量
                iOperatorProblemService.insPSListItem(Id, dbQtanec, userName, arUdm2, laId, arDesart, materialSpec, qtyPs, drawno, bomCLPH, pstype);
            }
        } else {
            for (Map<String, Object> map : parse) {
                //int Id = (int) map.get("ID");
                String arUdm2 = (String) map.get("arUdm2"); //物料编码
                String drawno = (String) map.get("drawno"); //零件图号
                int dbQtanec = (int) map.get("dbQtanec"); //数量
                String arDesart = (String) map.get("arDesart"); //物料名称
                //配送子表是否存在该物料
                int cpuntarDesart = iOperatorProblemService.countPsItemarUdm2(Id, arUdm2, drawno);
                Integer qty = iOperatorProblemService.countPsItemarUdm2Qt(laId, arUdm2, drawno);
                int qtyPs = (int) map.get("qtyPs"); //物料在其他任务的配送数量
                qty = qty != null ? qty : 0;
                if (cpuntarDesart == 0 && dbQtanec >= (qty + qtyPs)) {
                    String materialSpec = (String) map.get("materialSpec"); //规格型号
                    String bomCLPH = (String) map.get("bomCLPH"); //材料牌号
                    iOperatorProblemService.insPSListItem(Id, dbQtanec, userName, arUdm2, laId, arDesart, materialSpec, qtyPs, drawno, bomCLPH, pstype);
                } else if (cpuntarDesart != 0 && dbQtanec >= (qty + qtyPs)) {
                    iOperatorProblemService.upPSListItemdate(qtyPs, Id, arUdm2, drawno);
                } else {
                    return R.ok().put("info", "物料" + arDesart + "超出配送数量或已配送过!");
                }
            }
        }
        return R.ok().put("info", "预览成功！");
    }

    @RequestMapping(value = "JJPreviewPs", method = RequestMethod.GET)
    public R JJPreviewPs(@RequestParam(value = "laId") int laId) {
        //任务下预览的全部配送
        int n = iOperatorProblemService.upPSItemps(laId);
        n = n + iOperatorProblemService.upPsMainps(laId);
        if (n == 0) {
            return R.ok().put("info", "提交配送失败！");
        }
        return R.ok().put("info", "提交配送成功！");
    }

    @RequestMapping(value = "JJPreviewdel", method = RequestMethod.GET)
    public R JJPreviewdel(@RequestParam(value = "paramss1", defaultValue = "") String paramss1) {
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss1);
        int n = 0;
        for (Map<String, Object> map : parse) {
            int Id = (int) map.get("id");
            int b = iOperatorProblemService.deletePSItemps(Id);
            n += b;
        }
        if (n > 0)
            return R.ok().put("info", "删除成功！");
        return R.ok().put("info", "删除失败！");
    }

    //刀工具配送
    //    @AceAuth("获取信息列表并分页")
    @RequestMapping(value = "dispatchDgjInfo", method = RequestMethod.GET)
    public R dispatchDgjInfo(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "10") Integer size,
                             @RequestParam(value = "laId") int laId) {
        //laId = 165434;//测试用
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        int total = iOperatorProblemService.getdispatchDgjInfolaidtotal(laId);
        List<DispatchDgjModel> pageList = iOperatorProblemService.getdispatchDgjInfolaid(laId, startNum, endNum);

        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        map.put("total", total);
        return R.ok().put("map", map);
    }

    @RequestMapping(value = "dispatchDgjInfopre", method = RequestMethod.GET)
    public R dispatchDgjInfopre(@RequestParam(value = "current1", defaultValue = "1") Integer current1,
                                @RequestParam(value = "size1", defaultValue = "10") Integer size1,
                                @RequestParam(value = "laId") int laId) {

        Integer startNum = (current1 - 1) * size1 + 1;
        Integer endNum = current1 * size1;
        int buttonFlag = 1;
        int total1 = iOperatorProblemService.getDgjTotalPre(laId);
        List<DispatchJjModel> pageList1 = iOperatorProblemService.getdispatchDgjInfoPre(laId, startNum, endNum);
        if (pageList1 == null || pageList1.isEmpty())
            buttonFlag = 0;
        Map<String, Object> map = new HashMap<>();
        map.put("pageList1", pageList1);
        map.put("total1", total1);
        map.put("buttonFlag", buttonFlag);
        return R.ok().put("map", map);

    }

    //刀具新增查询
    @RequestMapping(value = "dispatchDgjInfoque", method = RequestMethod.GET)
    public R dispatchDgjInfoque(@RequestParam(value = "current", defaultValue = "1") Integer current,
                                @RequestParam(value = "size", defaultValue = "10") Integer size,
                                @RequestParam(value = "dgjSearchModel", defaultValue = "") String dgjSearchModel1,
                                //@RequestParam(value = "laId") Integer laId,
                                @RequestParam(value = "userName", defaultValue = "") String userName) {

        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        DgjSearchModel dgjSearchModel = JSONObject.parseObject(dgjSearchModel1, DgjSearchModel.class);
        String depart = getDepartment(userName);
        depart = "01600";
        dgjSearchModel.setStartNum(startNum);
        dgjSearchModel.setEndNum(endNum);
        dgjSearchModel.setDepartment(depart);
        List<DispatchDgjModel> pageList = iOperatorProblemService.getdispatchDgjInfoque(dgjSearchModel);
        int total = iOperatorProblemService.getdispatchDgjInfoquetotal(dgjSearchModel);
        Map<String, Object> map = new HashMap<>();
        map.put("pageList", pageList);
        map.put("total", total);

        return R.ok().put("map", map);
    }

    @RequestMapping(value = "dispatchDgjInfoAdd", method = RequestMethod.GET)
    public R dispatchDgjInfoAdd(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                                @RequestParam(value = "laId") int laId,
                                @RequestParam(value = "userName", defaultValue = "") String userName) {
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        int a = 0;
        //laId = 165434; //测试用
        for (Map<String, Object> map : parse) {
            int Qtyps = (int) map.get("qtyps");
            String arCodice = (String) map.get("arCodice");
            int b = iOperatorProblemService.insLAFAFM(laId, arCodice, Qtyps, userName);
            a += b;
        }
        if (a > 0)
            return R.ok().put("info", "添加刀工具成功！");
        return R.ok().put("info", "添加刀工具失败！");
    }

    @RequestMapping(value = "DgjPreview", method = RequestMethod.GET)
    public R DgjPreview(@RequestParam(value = "paramss", defaultValue = "") String paramss,
                        @RequestParam(value = "laId") int laId,
                        @RequestParam(value = "userName", defaultValue = "") String userName) {
        Date date = new Date();
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        String pstype = "ZPDGJ";
        //配送主表是否存在该项(laid在、未配送)
        int countPsMain = iOperatorProblemService.countPsMain(laId, pstype);
        if (countPsMain == 0) {
            SimpleDateFormat format = new SimpleDateFormat("yyyyMMDD");
            String count = "0000";
            String psCode = "PS" + format.format(date) + count;
            //判断主表中PS_Code是否从0000开始
            String psCodeN = iOperatorProblemService.selectPsMainpsCode();
            if (psCodeN != null && psCodeN.length() != 0) {
                int pc = Integer.parseInt(psCodeN.substring(psCodeN.length() - 4)) + 1;
                psCode = psCodeN.substring(0, (psCodeN.length() - Integer.toString(pc).length())) + pc;
            }
            //添加配送主表
            iOperatorProblemService.insPSListMain(laId, psCode, userName, pstype);
        }
        String psCode = iOperatorProblemService.selectPsMainpsCodeold(laId, pstype);
        int Id = iOperatorProblemService.selectPsMainId(psCode);
        //配送子表中该任务下是否有配送
        int countPsItem = iOperatorProblemService.countPsItem(laId, pstype);
        if (countPsItem == 0) {
            //添加配送子表
            for (Map<String, Object> map : parse) {
                int dbQtanec = (int) map.get("qty"); //数量
                int qtyPs = (int) map.get("qtyps");//配送数量
                String arUdm2 = (String) map.get("maCodice");//刀工具编码
                String arDesart = (String) map.get("maDesmac"); //刀工具名称
                String materialSpec = (String) map.get("wlToolGg"); //规格型号
                String drawno = (String) map.get("drawno"); //零件图号
                String bomCLPH = (String) map.get("wlToolDept"); //品牌

                iOperatorProblemService.insPSListItem(Id, dbQtanec, userName, arUdm2, laId, arDesart, materialSpec, qtyPs, drawno, bomCLPH, pstype);
            }
        } else {
            for (Map<String, Object> map : parse) {
                String arUdm2 = (String) map.get("maCodice"); //编码
                String drawno = (String) map.get("drawno"); //零件图号
                int dbQtanec = (int) map.get("qty"); //数量
                String arDesart = (String) map.get("maDesmac"); //名称
                //配送子表是否存在该物料
                int cpuntarDesart = iOperatorProblemService.countPsItemarUdm2(Id, arUdm2, drawno);
                Integer qty = iOperatorProblemService.countPsItemarUdm2Qt(laId, arUdm2, drawno);//物料在其他任务的配送数量
                int qtyPs = (int) map.get("qtyps");
                qty = qty != null ? qty : 0;
                if (cpuntarDesart == 0 && dbQtanec >= (qty + qtyPs)) {
                    String materialSpec = (String) map.get("wlToolGg"); //规格型号
                    String bomCLPH = (String) map.get("wlToolDept"); //品牌
                    iOperatorProblemService.insPSListItem(Id, dbQtanec, userName, arUdm2, laId, arDesart, materialSpec, qtyPs, drawno, bomCLPH, pstype);
                } else if (cpuntarDesart != 0 && dbQtanec >= (qty + qtyPs)) {
                    iOperatorProblemService.upPSListItemdate(qtyPs, Id, arUdm2, drawno);
                } else {
                    return R.ok().put("info", "刀工具" + arDesart + "超出配送数量或已配送过!");
                }
            }
        }
        return R.ok().put("info", "预览成功！");
    }

    //保存为模板
    @GetMapping(value = "/saveTemp")
    public R saveTemp(@RequestParam(value = "laId", defaultValue = "") int laId,
                      @RequestParam(value = "userName", defaultValue = "") String userName,
                      @RequestParam(value = "paramss", defaultValue = "") String paramss) {
        int count = 0;
        String arCodice = iOperatorProblemService.selectarCodice(laId);
        String cpFlag = iOperatorProblemService.selectcpFlag(laId);
        String laCodseq = iOperatorProblemService.selectlaCodseq(laId);
        String opCodice = iOperatorProblemService.selectopCodice(laId);
        String cLaCodseq = cpFlag + ":" + laCodseq;
        iOperatorProblemService.delTemp(arCodice, cpFlag, laCodseq, opCodice);
        List<Map<String, Object>> parse = (List<Map<String, Object>>) JSON.parse(paramss);
        for (Map<String, Object> map : parse) {
            String JYInfo = (String) map.get("JY_Info");
            String counta = Integer.toString((count + 1));
            iOperatorProblemService.insTemp(JYInfo, userName, cLaCodseq, arCodice, cpFlag, laCodseq, opCodice, counta);
            count++;
        }
        return R.ok().put("info", "保存为模板成功！");
    }

    //加载模板
    @GetMapping(value = "/loadTemp")
    public R loadTemp(@RequestParam(value = "laId", defaultValue = "") int laId,
                      @RequestParam(value = "os_id", defaultValue = "") int os_id,
                      @RequestParam(value = "userName", defaultValue = "") String userName,
                      @RequestParam(value = "checkResult", defaultValue = "") String checkResult) {
        //删除旧模板
        iOperatorProblemService.delOldInfo(laId);
        iOperatorProblemService.delCheckResult(os_id);
        //判断模板表是否有此模板！！！！！！！！！！！！！！
        int FGtimes = iOperatorProblemService.selFGtimes(laId, os_id);
        int count = iOperatorProblemService.selectCounttemp1(laId);
        if (count == 0) {
            return R.ok().put("info", "无相关模板！");
        } else { //添加模板
            String arCodice = iOperatorProblemService.selectarCodice(laId);
            String cpFlag = iOperatorProblemService.selectcpFlag(laId);
            String laCodseq = iOperatorProblemService.selectlaCodseq(laId);
            String opCodice = iOperatorProblemService.selectopCodice(laId);
            for (int i = 1; i <= count; i++) {
                String counta = Integer.toString(i);
                int num = 1;
                String JYInfo = iOperatorProblemService.selectJYInfo(arCodice, cpFlag, laCodseq, opCodice, counta);
                int count27 = iOperatorProblemService.getCount27(laId);
                if (count27 > 0)
                    num = iOperatorProblemService.selectMaxnum(laId) + 1;
                iOperatorProblemService.insLAPartOpInfonew(laId, JYInfo, num, userName);
                int lpId = iOperatorProblemService.selectLAPartOpInid(laId, JYInfo, num, userName);
                iOperatorProblemService.insCheckResultnew(lpId, os_id, userName, checkResult, FGtimes);
                int count28 = iOperatorProblemService.getCount28(os_id, laId);
                if (count28 == 0)
                    iOperatorProblemService.insOLLaSinglenew(os_id, laId, FGtimes);
            }
            return R.ok().put("info", "添加模板成功！");
        }
    }


}
