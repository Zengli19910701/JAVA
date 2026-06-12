package com.example.demo.webservice.icxf.icxfimpl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csicit.ace.common.pojo.domain.OrgDepartmentDO;
import com.csicit.ace.common.pojo.domain.SysUserDO;
import com.csicit.ace.interfaces.service.ISecurity;
import com.csicit.ace.interfaces.service.IUser;
import com.example.demo.storage.entity.ElectornicLabelQueue;
import com.example.demo.storage.entity.MaterialQCode;
import com.example.demo.storage.entity.materialIn;
import com.example.demo.storage.service.ElectornicLabelQueueService;
import com.example.demo.storage.service.MaterialQCodeService;
import com.example.demo.storage.service.materialOutService;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.ANDONService;
import com.example.demo.webservice.webservicecilent.WSSoapClient;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.*;

@WebService
@Service
@AutoPublishWS(publishPath = "GetANDONLightOut")
@Slf4j
public class ANDONServiceImpl implements ANDONService {
    @Autowired
    private IUser iUser;
    @Autowired
    public ISecurity iSecurity;

    //库存明细 materialIn
    @Autowired
    private materialOutService materialoutservice;
    //安灯队列表 ElectornicLabelQueue
    @Autowired
    private ElectornicLabelQueueService electornicLabelQueueService;
    //物料条码 MaterialQCode
    @Autowired
    private MaterialQCodeService materialQCodeService;

    //获取库房安灯
    @Override
    public String andonLightsOut(@WebParam(name = "vals", targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/") String vals) {
        String rus = "[200] All Done.";
        String nowdate = materialoutservice.getnow();
        if (vals == "" || vals == null) {
            log.info("Andon_LightsOut [error],接口被调用，但没有提供返回值," + nowdate);
            rus = errorXML("1", "error: no call back value.");
        }

        try {
            JSONObject js_infos = JSONObject.parseObject(vals);
            String ReturnAddress = "", ReturnStatus = "", ReturnData = "", ReturnRFID = "", IPAddress = "", Value = "", Msg = "";
            int ControllerID = 0, Port = 0, MsgType = 0, Key = 0;
            if (js_infos.size() > 0) {
                ReturnAddress = js_infos.getString("ReturnAddress");
                ReturnStatus = js_infos.getString("ReturnStatus");
                ReturnData = js_infos.getString("ReturnData");
                ReturnRFID = js_infos.getString("ReturnRFID");
                ControllerID = Integer.parseInt(js_infos.getString("ControllerID"));
                IPAddress = js_infos.getString("IPAddress");
                Port = Integer.parseInt(js_infos.getString("Port"));
                MsgType = Integer.parseInt(js_infos.getString("MsgType"));
                Key = Integer.parseInt(js_infos.getString("Key"));
                Value = js_infos.getString("Value");
                Msg = js_infos.getString("Msg");
            } else {
                throw new Exception("Andon_LightsOut [error],接口被调用，但返回值为空");
            }

            //防止僵尸数据造成重复出库
            materialoutservice.upAndonCheck1(nowdate);

            long sequence = 0;
            Float stockQty;
            String kw_id_real;
            String remove_andon_signal_address = "";
            //找到被拍灯的唯一sequence值，实际库存值，信号塔address
            ElectornicLabelQueue electornicLabelQueue = electornicLabelQueueService.getOne(
                    new QueryWrapper<ElectornicLabelQueue>()
                            .eq("ADDRESS", ReturnAddress)
                            .eq("controller_id", String.valueOf(ControllerID))
                            .inSql("PS_NAME", "SELECT PS_NAME FROM (select t1.PS_NAME from ST_ELECTRONICLABELQUEUE t1 LEFT JOIN ST_LOSTOCKTOTALS t2 ON t2.PS_NAME = t1.PS_NAME  ORDER BY SEQUENCE DESC) WHERE ROWNUM =1"));
            if (electornicLabelQueue == null) {
//                log.info("Andon_LightsOut [error]", "未找到被拍灯[" + ad.ReturnAddress + "]的唯一sequence值", nowdate);
                throw new Exception("error: 未找到被拍灯[" + ReturnAddress + "]的唯一sequence值 ×");
            } else {
                sequence = electornicLabelQueue.getSequence();//序列
                stockQty = electornicLabelQueue.getStockQty();//库存数量
                kw_id_real = electornicLabelQueue.getKcId();//库房编码
                remove_andon_signal_address = electornicLabelQueue.getAddress();

                int edit_qty = 0;
                //判断电子标签回传值的合法性，如果存在的话
                if (ReturnData != null && !ReturnData.equals("")) {
                    //修改了电子标签数值
                    String str = ReturnData;
                    edit_qty = Integer.valueOf(ReturnData.substring(str.length() - 4, 4));
                    if (edit_qty > stockQty) {
                        log.info("Andon_LightsOut [error]", "手动修改的出库数量" + edit_qty + "大于实际库存数量" + stockQty, nowdate);
                        throw new Exception("error: 手动修改的出库数量" + edit_qty + "大于实际库存数量" + stockQty + " ×");
                    } else {
                        electornicLabelQueue.setQty((float) edit_qty);
                    }
                }

                //减去库存 & 写入出入库记录
                //修改库存数
                int a = 0, n = 0;
                String wllb = "6";//库房编号
                //根据人员编号获取用户信息
                SysUserDO userDO = iUser.getUserByStaffNo(electornicLabelQueue.getLingliaoren());
                //根据用户id获取部门信息
                List<OrgDepartmentDO> departmentDO = iSecurity.getDeptsByUserId(userDO.getId());
                String department = departmentDO.get(0).getCode();//部门
                String psName = electornicLabelQueue.getPsName();//库位编码
                String COCODICE = electornicLabelQueue.getCoCodice();//工号
                String erpCode = electornicLabelQueue.getErpCode();//ERP条码
                String qty = String.valueOf(electornicLabelQueue.getQty());//数量
                String ARCODICE = electornicLabelQueue.getArCodice();//物料编码
                String arDesart2 = "";//物料名称
                String olCodice = "";//批次号
                String PROJECTNUMBER = "";//零件图号
                MaterialQCode materialQCode = materialQCodeService.getOne(
                        new QueryWrapper<MaterialQCode>()
                                .eq("ERP_CODE", erpCode)
                                .eq("M_NUM", ARCODICE)
                );
                if (materialQCode != null) {
                    arDesart2 = materialQCode.getMName();
                    olCodice = materialQCode.getOlCodice();
                    PROJECTNUMBER = materialQCode.getArCodice();
                } else {
                    throw new Exception("条码为 " + erpCode + " 的物料名称未找到");
                }
                if (olCodice == null)
                    olCodice = "无";
                if (olCodice.equals(""))
                    olCodice = "无";
                //2.库位库存
                int counta = materialoutservice.counta(wllb, department, psName, COCODICE, erpCode, qty, olCodice);
                if (counta == 0) {
                    throw new Exception("条码为 " + erpCode + " 的物料 " + arDesart2 + " 库位库存不足,提交失败！");
                } else {
                    a = materialoutservice.upLOSTOCKTOTALS(qty, nowdate, wllb, department, psName, COCODICE, erpCode, olCodice);
                    if (a == 0) {
                        throw new Exception("条码为 " + erpCode + " 的物料 " + arDesart2 + " 更新库位库存失败,提交失败！");
                    }
                }
                //3.总库存
                int countb = materialoutservice.countb(ARCODICE, department, kw_id_real, qty);
                if (countb == 0) {
                    throw new Exception("条码为 " + erpCode + " 的物料 " + arDesart2 + " 总库存不足,提交失败！");
                } else {
                    a = a + materialoutservice.upSTOCKTOTALS(qty, nowdate, ARCODICE, department, kw_id_real);
                }
                if (a == 2) {
                    //4.库存明细
                    materialIn materialIn = new materialIn();
                    materialIn.setArCodice(electornicLabelQueue.getArCodice());
                    materialIn.setFsUser(electornicLabelQueue.getLingliaoren());
                    materialIn.setCreateDate(new Date());
                    materialIn.setQty(electornicLabelQueue.getQty());
                    materialIn.setCreateUser(electornicLabelQueue.getKuguanyuan());
                    materialIn.setWsStatus(2);
                    materialIn.setWhId("6");
                    materialIn.setPsName(electornicLabelQueue.getPsName());
                    materialIn.setErpCode(electornicLabelQueue.getErpCode());
                    materialIn.setPickingNo(null);
                    materialIn.setCoCodice(electornicLabelQueue.getCoCodice());
                    materialIn.setProjectnumber(PROJECTNUMBER);
                    materialIn.setOlCodice(olCodice);
                    materialIn.setNote(null);
                    materialIn.setIsvalue(1);
                    materialIn.setDepartment(department);
                    materialIn.setIspreview(2);
                    if (materialoutservice.save(materialIn)) {
                        log.info("条码为 " + erpCode + " 的物料 " + arDesart2 + " 提交成功！");
                    } else {
                        throw new Exception("条码为 " + erpCode + " 的物料 " + arDesart2 + " 提交失败！");
                    }
                } else {
                    //失败减库位库存
                    int update = materialoutservice.upLOSTOCKTOTALS2(qty, nowdate, wllb, department, psName, COCODICE, erpCode, olCodice);
                    if (update > 0) {
                        throw new Exception("条码为 " + erpCode + " 的物料 " + arDesart2 + " 更新总库存失败,提交失败！");
                    }
                }
            }

            //拍灭的电子标签出队列
            electornicLabelQueueService.removeById(electornicLabelQueue.getId());
            //是否当前address亮灯队列非空
            ElectornicLabelQueue ele = electornicLabelQueueService.getOne(
                    new QueryWrapper<ElectornicLabelQueue>()
                            .eq("ADDRESS", ReturnAddress)
                            .eq("controller_id", String.valueOf(ControllerID))
                            .orderByAsc("sequence")
            );
            if (ele == null) {//当前address没有后续待点亮的电子标签
                //判断信号灯覆盖货架的电子标签是否全部熄灭
                ElectornicLabelQueue dt_JUDGE = electornicLabelQueueService.getOne(
                        new QueryWrapper<ElectornicLabelQueue>()
                                .eq("signal_address", remove_andon_signal_address)
                );
                if (dt_JUDGE == null) {//信号灯覆盖货架的电子标签全部熄灭
                    // 熄灭信号灯塔
                    String str = "{\"Addresses\":[\"" + remove_andon_signal_address.substring(0, 4) + "\"],\"ControllerID\":" + ControllerID + ",\"Asyn\":true}";
                    Integer result = WSSoapClient.doPost("http://192.168.7.7:8086/LightstepPlusAPI/v1/SendModuleOFF", str);
                    if (!result.equals(200)) {
                        throw new Exception("调用安灯接口失败，请重置安灯！");
                    }
                } else {
                } //信号灯覆盖货架的电子标签不全灭
            } else {//亮灯
                //SendLighting功能
                String display = ele.getDisplay();

                String str = "{\"Light\":[{\"AddrAndMsgList\":[{\"Address\":\"" + ReturnAddress + "\",\"Message\":\"" + display + "\"}],\"LMDigitNumber\":6,\"M1ModeInfo\":{\"LightModuleBuzzer\":2,\"LightModuleBuzzerTime\":2,\"ConfirmColor\":2,\"ConfirmStyle\":2,\"DisplayStyle\":2},\"M2ModeInfo\":{\"ConfirmColor\":1,\"ConfirmStyle\":1,\"DisplayStyle\":1},\"M3ModeInfo\":{\"ConfirmColor\":1,\"ConfirmStyle\":2,\"DisplayStyle\":2}}],\"ControllerID\": " + ControllerID + ",\"Asyn\":true}";
                Integer result = WSSoapClient.doPost("http://192.168.7.7:8086/LightstepPlusAPI/v1/SendLighting", str);
                if (!result.equals(200)) {
                    throw new Exception("调用安灯接口失败，请重置安灯！");
                }
            }

            rus = errorXML("0", "传输成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }


    public String errorXML(String ERRCODE, String ERRTEXT) {
        return "<LIST><ERRCODE>" + ERRCODE + "</ERRCODE><ERRTEXT>" + ERRTEXT + "</ERRTEXT></LIST>";
    }
}

