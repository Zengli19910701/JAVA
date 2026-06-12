package com.example.demo.basic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.aiControl.service.getInterfaceService;
import com.example.demo.basic.entity.BasKniftools;
import com.example.demo.basic.entity.BasKniftoolsType;
import com.example.demo.basic.model.BasKniftoolsModel;
import com.example.demo.basic.service.BasKniftoolsService;
import com.example.demo.basic.service.BasKniftoolsTypeService;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.service.ImaterialInService;
import com.example.demo.storage.service.MMaintenanceService;
import com.example.demo.storage.service.MaterialQCodeService;
import com.example.demo.technology.util.XmlUtils;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import org.dom4j.DocumentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/basKniftools")
public class BasKniftoolsController {
    //物料分类信息（包含工装工具、零部件分类）
    @Autowired
    private BasKniftoolsTypeService basKniftoolsTypeService;
    //工装工具信息
    @Autowired
    private BasKniftoolsService basKniftoolsService;

    //物料条码信息
    @Autowired
    private MaterialQCodeService materialQCodeService;

    @Autowired
    private MMaintenanceService mmaintenanceService;
    @Autowired
    private ImaterialInService materialInService;

    //调用接口
    @Autowired
    private getInterfaceService getInterfaceService;

    //    @AceAuth("获取刀工具信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        Page<BasKniftoolsModel> page = new Page<>(current, size);
        IPage<BasKniftoolsModel> pageList = basKniftoolsService.queryKniftoolList(page, search);
        return R.ok().put("page", pageList);
    }

    //        @AceAuth("获取单个")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
//        BasKniftools basKniftools = basKniftoolsService.getById(id);
        BasKniftoolsModel basKniftools = basKniftoolsService.queryToolById(id);
        return R.ok().put("instance", basKniftools);
    }


    //    @AceAuth("根据分类名称获取刀工具列表并分页")
    @RequestMapping(value = "/getKniftools",method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "firstDataId") String firstDataId,//物料分类名称
                  @RequestParam(value = "search", required = false) String search) {
        BasKniftoolsType basKniftoolsType = basKniftoolsTypeService.getOne(new QueryWrapper<BasKniftoolsType>().eq("mt_name", firstDataId));
        String flid=basKniftoolsType.getMtCodice();//物料分类编码

        Page<BasKniftools> page = new Page<>(current, size);
        //工装工具信息
        IPage<BasKniftools> pageList = basKniftoolsService.page(page,
                new QueryWrapper<BasKniftools>()
                        .likeRight("NUM4_TYPE", flid)
                        .and(i->i.like("MATERIAL_NUMBER",search).or().like("MA_NUMBER",search)));
        System.out.println(pageList);
        return R.ok().put("page", pageList);
    }

    //获取显示数据
    @RequestMapping(value = "getcode", method = RequestMethod.GET)
    public R getcode(@RequestParam(value = "isdgj") String isdgj) {
        //ERP条码
        String erpcode = geterpcode(isdgj);
        //物料编码
        String macodice = getmacodice(isdgj);
        //工号选项
        List<Map<String, Object>> codescomlist = mmaintenanceService.getCODESCOM();
        //工作中心
        List<Map<String, Object>> workcenterList = basKniftoolsService.getworkcenter();
        Map<String, Object> map = new HashMap<>();
        map.put("erpcode", erpcode);
        map.put("macodice", macodice);
        map.put("codescomlist", codescomlist);
        map.put("workcenterList", workcenterList);
        return R.ok().put("map", map);
    }

    public String geterpcode(String isdgj) {
        //生成条码
        String type = "GJ";
        if (isdgj.equals("0"))
            type = "XH";
        String count = "0001";
        String nowno = materialInService.getnow2();
        String erpcode = type + nowno + count;
        //判断OrderWms是否从0000开始
        String erpcodeN = mmaintenanceService.selecterpcode(nowno);
        if (erpcodeN != null && erpcodeN.length() != 0) {
            int pc = Integer.parseInt(erpcodeN.substring(erpcodeN.length() - 4)) + 1;
            erpcode = erpcodeN.substring(0, (erpcodeN.length() - Integer.toString(pc).length())) + pc;
            return erpcode;
        }
        return erpcode;
    }

    public String getmacodice(String isdgj) {
        //生成物料编码
        String type = "0701", type2 = "GJ";
        if (isdgj.equals("0")) {
            type = "0701";
            type2 = "GJ";
        }
        String count = "001";
        String nowno = materialInService.getnow2();
        String macodice = type + nowno + count + type2;
        //判断OrderWms是否从0000开始
        String macodiceN = mmaintenanceService.selectmacodice(nowno);
        if (macodiceN != null && macodiceN.length() != 0) {
            int num = Integer.parseInt(macodiceN.substring(12, 15));
            if (num == 999)
                return "99999";
            num += 1;
            macodice = type + nowno + num + type2;
            return macodice;
        }
        return macodice;
    }


    //    @AceAuth("新增对象")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody BasKniftoolsModel instance) {
        List<Object> basKniftools = basKniftoolsService.listObjs(new QueryWrapper<BasKniftools>().eq("ma_number", instance.getMaNumber()));
        if (basKniftools.size() > 0) {
            return R.error("工装名称已存在 不可重复使用");
        } else {
            //刀工具
            BasKniftools dgj = new BasKniftools();
            dgj.setMaterialNumber(instance.getMaterialNumber());
            dgj.setMaNumber(instance.getMaNumber());
            dgj.setWcname(instance.getWcname());
            dgj.setMaStato(instance.getMaStato());
            dgj.setMaDescription(instance.getMaDescription());
            dgj.setWeigh(instance.getWeigh());
            dgj.setDrawno(instance.getDrawno());
            dgj.setIsused(instance.getIsused());
            dgj.setNum1Type(instance.getNum1Type());
            dgj.setNum2Type(instance.getNum2Type());
            dgj.setNum3Type(instance.getNum3Type());
            dgj.setNum4Type(instance.getNum4Type());
            dgj.setParam1(instance.getParam1());
            dgj.setParam2(instance.getParam2());
            dgj.setParam3(instance.getParam3());
            dgj.setWlToolSl(instance.getWlToolSl());
            dgj.setWlToolDw(instance.getWlToolDw());
            dgj.setWlToolLjth(instance.getWlToolLjth());
            dgj.setWlToolXh(instance.getWlToolXh());
            dgj.setWlToolCl(instance.getWlToolCl());
            dgj.setWlToolGg(instance.getWlToolGg());
            dgj.setWlToolDept(instance.getWlToolDept());
            dgj.setFsupplier(instance.getFsupplier());
            dgj.setPsName(instance.getPsName());
            dgj.setCreatime(instance.getCreatime());

            //    ST_MATERIALQCODE(物料条码信息)
            MaterialQCode materialQCode = new MaterialQCode();
            materialQCode.setMNo(instance.getMaterialNumber());
            materialQCode.setMNum(instance.getMaterialNumber());
            materialQCode.setMName(instance.getMaNumber());
            materialQCode.setArCodice(instance.getWlToolLjth());
            materialQCode.setGgxh(instance.getWlToolGg());
            materialQCode.setClph(instance.getWlToolCl());
            materialQCode.setQty(instance.getWlToolSl());
            materialQCode.setJldw(instance.getWlToolDw());
            materialQCode.setCreateDate(instance.getCreatime());
            //ERP条码
            materialQCode.setErpCode(instance.getErpCode());
            //工号
            materialQCode.setCoDescom(instance.getCoDescom());
            //创建人
            materialQCode.setCreateman(instance.getCreateman());
            materialQCodeService.save(materialQCode);
            if (basKniftoolsService.save(dgj)) {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }

    //    @AceAuth("修改校验")
    @RequestMapping(value = "xgjy", method = RequestMethod.GET)
    public R xgjy(@RequestParam(value = "id") String id, @RequestParam(value = "userName") String userName) {
        BasKniftools basKniftools = basKniftoolsService.getById(id);
        MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("m_num", basKniftools.getMaterialNumber()));
        if (materialQCode==null){
            return R.error("不是新增的工具，不能修改");
        }
        if (materialQCode.getCreateman().equals(userName)) {
            List<Object> materialIn = materialInService.listObjs(new QueryWrapper<materialIn>()
                    .eq("AR_CODICE", basKniftools.getMaterialNumber())
                    .eq("erp_code", materialQCode.getErpCode()).eq("CO_CODICE", materialQCode.getCoCodice()).eq("PROJECTNUMBER", materialQCode.getArCodice()));
            if (materialIn.size() == 0) {
                return R.ok("可以修改");
            } else {
                return R.error("该刀工具已入库，不能修改");
            }
        } else {
            return R.error("不是本人新增的工具，不能修改");
        }
    }


    //    @AceAuth("修改对象")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody BasKniftoolsModel instance) {
        //刀工具
        BasKniftools dgj = basKniftoolsService.getOne(new QueryWrapper<BasKniftools>().eq("material_number", instance.getMaterialNumber()));
        dgj.setMaterialNumber(instance.getMaterialNumber());
        dgj.setMaNumber(instance.getMaNumber());
        dgj.setWcname(instance.getWcname());
        dgj.setMaStato(instance.getMaStato());
        dgj.setMaDescription(instance.getMaDescription());
        dgj.setWeigh(instance.getWeigh());
        dgj.setDrawno(instance.getDrawno());
        dgj.setIsused(instance.getIsused());
        dgj.setNum1Type(instance.getNum1Type());
        dgj.setNum2Type(instance.getNum2Type());
        dgj.setNum3Type(instance.getNum3Type());
        dgj.setNum4Type(instance.getNum4Type());
        dgj.setParam1(instance.getParam1());
        dgj.setParam2(instance.getParam2());
        dgj.setParam3(instance.getParam3());
        dgj.setWlToolSl(instance.getWlToolSl());
        dgj.setWlToolDw(instance.getWlToolDw());
        dgj.setWlToolLjth(instance.getWlToolLjth());
        dgj.setWlToolXh(instance.getWlToolXh());
        dgj.setWlToolCl(instance.getWlToolCl());
        dgj.setWlToolGg(instance.getWlToolGg());
        dgj.setWlToolDept(instance.getWlToolDept());
        dgj.setFsupplier(instance.getFsupplier());
        dgj.setPsName(instance.getPsName());
        dgj.setCreatime(instance.getCreatime());

        MaterialQCode materialQCode = materialQCodeService.getOne(new QueryWrapper<MaterialQCode>().eq("m_num", instance.getMaterialNumber()));
        materialQCode.setMNum(instance.getMaterialNumber());
        materialQCode.setMName(instance.getMaNumber());
        materialQCode.setArCodice(instance.getWlToolLjth());
        materialQCode.setGgxh(instance.getWlToolGg());
        materialQCode.setClph(instance.getWlToolCl());
        materialQCode.setQty(instance.getWlToolSl());
        materialQCode.setJldw(instance.getWlToolDw());
        materialQCode.setCreateDate(instance.getCreatime());
        //ERP条码
        materialQCode.setErpCode(instance.getErpCode());
        //工号
        materialQCode.setCoDescom(instance.getCoDescom());
        //创建人
        materialQCode.setCreateman(instance.getCreateman());
        materialQCodeService.updateById(materialQCode);

        if (basKniftoolsService.updateById(dgj)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除对象")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<BasKniftools> wrapper = new QueryWrapper<>();
        wrapper.in("id", idList);
        basKniftoolsService.remove(wrapper);
        if (basKniftoolsService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }


    //定时导入工装工具实物库信息
    //拼接字符串
    public String getStr(String Id) {
        String returnValue = "";
        //设备信息
        QueryWrapper<BasKniftools> wrapper = new QueryWrapper<>();
        wrapper.in("deviceid", Id);
        BasKniftools basKniftools = basKniftoolsService.getOne(wrapper);

        String xmlstr = "";
        xmlstr = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
        xmlstr += "<ROOT>";
        xmlstr += "<GALLOP_GZGJSWK>";
//        xmlstr += "<FCODE>" + basKniftools.getMaterialNumber() + "</FCODE>";
        xmlstr += "<FCODE>" + basKniftools.getMaterialNumber()+"MES" + "</FCODE>";
        xmlstr += "<FDEPARTMENT>" + basKniftools.getDept() + "</FDEPARTMENT>";
        xmlstr += "<FNUMBER>" + basKniftools.getWlToolSl() + "</FNUMBER>";
        xmlstr += "<FWAREHOUSE>" + basKniftools.getWcname() + "</FWAREHOUSE>";
        xmlstr += "<PARAM1>" + basKniftools.getNum1Type() + "</PARAM1>";
        xmlstr += "<PARAM2>" + basKniftools.getNum2Type() + "</PARAM2>";
        xmlstr += "<PARAM3>" + basKniftools.getNum3Type() + "</PARAM3>";
        xmlstr += "<WL_TOOL_DEPT>" + basKniftools.getWlToolDept() + "</WL_TOOL_DEPT>";
        xmlstr += "<XHGG>" + basKniftools.getWlToolGg() + "</XHGG>";
        xmlstr += "</GALLOP_GZGJSWK>";
        xmlstr += "</ROOT>";
        returnValue = xmlstr;
        return returnValue;
    }

    //调用PDM接口
    public void getiInterface(String Id) {
        String str = getStr(Id);
        String xml = WSSoapClient.SoapClientParam("http://192.168.81.53:8081/cxf/GetMDMBaseInfos",
                "ImportFrockAndToolsStock",
                "http://127.0.0.1:8080/webapp",//未修改
                "xml",
                str);
        try {
            Map<String, Object> parse = XmlUtils.parse(xml);
            if ("0".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("定时导入工装工具实物库信息接口调用", str, "成功");
            } else if ("1".equals(parse.get("ERRCODE"))) {
                //写日志
                getInterfaceService.insMesLogs("定时导入工装工具实物库信息接口调用", str, "失败");
            } else {
                getInterfaceService.insMesLogs("定时导入工装工具实物库信息接口调用", "调用PDM接口失败！", "失败");
            }
        } catch (DocumentException e1) {
            e1.printStackTrace();
        }
    }
}
