package com.example.demo.equipmentmanage.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.equipmentmanage.entity.main;
import com.example.demo.equipmentmanage.model.mainModel;
import com.example.demo.equipmentmanage.service.mainService;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/equipmentmanage/maintain")
public class mainController extends BaseController {
    @Autowired
    private mainService mainService;

    //    @AceAuth("获取项目信息列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "10") Integer size,
                  @RequestParam(value = "search") String search) {
        mainModel searchModel = JSONObject.parseObject(search,mainModel.class);

        Page<mainModel> page = new Page<>(current, size);
        IPage<mainModel> pageList = mainService.querymainList(page, searchModel);
        return R.ok().put("page", pageList);
    }

    //    @AceAuth("批量导出，导出按条件搜索的所有数据")
    @RequestMapping(value = "/getAlltoExcel", method = RequestMethod.GET)
    public R getAlltoExcel(@RequestParam(value = "search",required = false) String search) throws IOException {
        mainModel searchModel = JSONObject.parseObject(search,mainModel.class);

        List<mainModel> pageList = mainService.getAlltoExcel(searchModel);
        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\sbby";
//        String filePath = "D:\\nginx-1.22.1\\html\\uploadFiles\\cs.xlsx";
        Date dt = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String filename = "设备保养信息表" + formatter.format(dt)+".xlsx";
        //创建文件夹
        File dir = new File(filePath);
        if (!dir.exists()) {
            dir.mkdir();
        }
        //创建文件
        File file = new File(filePath, filename);
        try {
            if (file.createNewFile()) {
                System.out.println("文件创建成功");
            } else {
                System.out.println("文件已存在");
            }
        } catch (IOException e) {
            System.out.println("文件创建失败：" + e.getMessage());
            return R.error("文件创建失败：" + e.getMessage());
        }
        // 创建工作簿
        Workbook workbook = new SXSSFWorkbook();
        // 创建工作表
        Sheet sheet = workbook.createSheet("Sheet1");
        // 创建表头行
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = createHeaderCellStyle(workbook);
        String[] headers = {
                "部门名称", "固定资产编号", "固定资产名称", "资产一级分类", "设备类别",
                "保养类型" , "保养开始时间" , "保养情况"
        };
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        // 填充数据
        CellStyle dataStyle = createDataCellStyle(workbook);
        int rowCount = 1;
        for (mainModel data : pageList) {
            Row dataRow = sheet.createRow(rowCount++);
            Cell cell0 = dataRow.createCell(0);
            cell0.setCellValue(data.getDeptName());
            cell0.setCellStyle(dataStyle);

            Cell cell1 = dataRow.createCell(1);
            cell1.setCellValue(data.getAssetNumber());
            cell1.setCellStyle(dataStyle);

            Cell cell2 = dataRow.createCell(2);
            cell2.setCellValue(data.getAssetName());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = dataRow.createCell(3);
            cell3.setCellValue(data.getAssetClass());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = dataRow.createCell(4);
            cell4.setCellValue(getAssettypeText(data.getAssettype()));
            cell4.setCellStyle(dataStyle);

            Cell cell5 = dataRow.createCell(5);
            cell5.setCellValue(getMaintainTypeText(data.getMaintainType()));
            cell5.setCellStyle(dataStyle);

            Cell cell6 = dataRow.createCell(6);
            SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String strValue = formatter1.format(data.getPlanBeginDate());
            cell6.setCellValue(strValue);
            cell6.setCellStyle(dataStyle);

            Cell cell7 = dataRow.createCell(7);
            cell7.setCellValue(getStatusText(data.getTaskStatus()));
            cell7.setCellStyle(dataStyle);
        }
        // 导出 Excel 文件
        FileOutputStream fileOut = null;
        try {
            fileOut = new FileOutputStream(filePath+"\\"+filename);
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (fileOut != null) {
                    fileOut.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            workbook.close();
        }
//        return R.ok().put("page", pageList);
//        return R.ok().put("page", "http://47.98.242.158/uploadFiles/cs.xlsx");
        return R.ok().put("page", "http://47.98.242.158/uploadFiles/sbby/"+filename);
    }
    private static CellStyle createHeaderCellStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        return style;
    }
    private static CellStyle createDataCellStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        DataFormat format = workbook.createDataFormat();
        style.setDataFormat(format.getFormat("@")); // 文本格式
        return style;
    }
    //设备类别文字
    public String getAssettypeText(String assettype) {
        if (assettype == null) {
            return "未知设备类别";
        }
        switch (assettype) {
            case "METALCUTTING":
                return "金切";
            case "WELDCUTTING":
                return "焊接与切割设备";
            case "VEHICLE":
                return "厂内机动车辆";
            case "SHEARING":
                return "冲剪亚";
            case "FURNACE":
                return "工业炉窑";
            case "BOILER":
                return "锅炉与辅机";
            case "PROTECTION":
                return "环保设备";
            case "COMPRESSOR":
                return "空压机";
            case "LIFTING":
                return "起重";
            case "OILTANK":
                return "酸碱油槽及电镀槽";
            case "PAINTING":
                return "涂装设备";
            case "MULTIPLE":
                return "综合设备";
            case "SELFSPECIAL":
                return "自有专用设备";
            case "PUNCHING":
                return "冲剪压";
            case "ROBOT":
                return "机器人";
            case "SAFEENCLOSURE":
                return "安全附件";
            case "PUMPCABINET":
                return "泵压机柜内检查";
            case "POSITIONER":
                return "变位机";
            case "SURFACE":
                return "表面";
            case "INSULATION":
                return "测绝缘及保养";
            case "EXTERIOR":
                return "车身外况";
            case "GEARBOX":
                return "齿轮箱";
            case "AIRTANK":
                return "储气罐";
            case "PROCESSSYSTEM":
                return "处理系统";
            case "DRIVESYSTEM":
                return "传动系统";
            case "TRANSMISSION":
                return "传动装置";
            case "CABLE":
                return "电缆";
            case "BATTERY":
                return "电瓶";
            case "BATTERYCHARGER":
                return "电瓶充电器及电器系统";
            case "BATTERYGROUP":
                return "电瓶组";
            case "ELECTRICAL":
                return "电气";
            case "ELECTRICALPART":
                return "电气部分";
            case "CONTROLMODULE":
                return "电气操控模块";
            case "ELECTRICALMODULE":
                return "电器部分";
            case "ELECTRICALSYSTEM":
                return "电器系统";
            case "POWERSUPPLY":
                return "电源";
            case "POWERSYSTEM":
                return "电源系统";
            case "POWERHOST":
                return "电源主机";
            case "ENGINE":
                return "发动机";
            case "VALVEMODULE":
                return "阀组试验模块";
            case "WATERFILTER":
                return "分水滤清器";
            case "AUXILIARYEQUIPMENT":
                return "辅助设备";
            case "WATERSUPPLYEQUIPMENT":
                return "给水设备";
            case "PIPING":
                return "管路";
            case "PIPINGSYSTEM":
                return "管路系统";
            case "TRACK":
                return "轨道";
            case "BOILERBODY":
                return "锅炉本体";
            case "FILTRATIONSYSTEM":
                return "过滤系统";
            case "WELDINGHANDLE":
                return "焊把";
            case "WELDLINE":
                return "焊缝";
            case "INSIDEWELDINGMACHINE":
                return "焊机内部";
            case "WELDINGTORCH":
                return "焊枪";
            case "WELDINGGUNMECHANISM":
                return "焊枪机构";
            case "WALKINGMECHANISM":
                return "行走机构";
            case "ROBOTNOUMENON":
                return "机器人本体";
            case "MECHANICS":
                return "机械";
            case "MECHANICALSYSTEM":
                return "机械系统";
            case "LASER":
                return "激光器";
            case "EMERGENCYSTOPBUTTON":
                return "急停按钮";
            case "DECELERATIONDRIVE":
                return "减速传动装置";
            case "GEARBOXSYSTEM":
                return "减速箱、传动、润滑系统";
            case "GEARBOXTRANSMISSIONSYSTEM":
                return "减速箱、传动系统";
            case "AIRWINDOW":
                return "进出风窗";
            case "PRECISIONRECOVERY":
                return "精度恢复";
            case "PRECISIONADJUSTMENT":
                return "精度调整";
            case "WARNINGSYSTEM":
                return "警示系统";
            case "PURIFICATIONSYSTEM":
                return "净化系统";
            case "PURIFICATIONUNIT":
                return "净化装置";
            case "AIRCONDITIONER":
                return "空调";
            case "AIRCOMPRESSOR":
                return "空压机";
            case "CONTROLCABINET":
                return "控制柜";
            case "COLDDRYERFILTER":
                return "冷干机及过滤器";
            case "COOLINGFAN":
                return "冷却风扇";
            case "COOLINGWATERSYSTEM":
                return "冷却水系统";
            case "COOLINGWATERTANK":
                return "冷却水箱";
            case "COOLINGSYSTEM":
                return "冷却系统";
            case "COLUMNCANTILEVERBEAM":
                return "立柱及悬臂梁";
            case "CONNECTINGCABLE":
                return "连接电缆";
            case "FURNACEBODY":
                return "炉体";
            case "TYRE":
                return "轮胎";
            case "SEALUP":
                return "密封";
            case "BLOWDOWNSYSTEM":
                return "排污系统";
            case "POWERDISTRIBUTIONCABINET":
                return "配电柜";
            case "FLATNESS":
                return "平面度";
            case "OTHER":
                return "其他";
            case "LIFTINGMECHANISM":
                return "起升机构";
            case "LIFTINGSYSTEM":
                return "起升系统";
            case "TRACHEA":
                return "气管";
            case "GASPIPELINEPART":
                return "气路管道部分";
            case "GASPLANER":
                return "气刨机内部";
            case "GASCYLINDERS":
                return "气瓶及配气盘";
            case "GASSOURCEINSPECTION":
                return "气源检查";
            case "AIRPURIFICATIONDEVICE":
                return "气源净化装置";
            case "CLEANINGSAFETY":
                return "清洁和安全";
            case "DRIVESTEERING":
                return "驱动、转向、门架、液压、刹车";
            case "COMBUSTIONSYSTEM":
                return "燃烧系统";
            case "LUBRICATION":
                return "润滑";
            case "EQUIPMENTBODY":
                return "设备本体";
            case "LIFTINGDEVICE":
                return "升降装置";
            case "TEACHINGBOX":
                return "示教盒";
            case "PRESSUREMEDIUM":
                return "试压介质";
            case "APPEARANCEMACHINE":
                return "试验机外观";
            case "FLASHLIGHTDOOR":
                return "手电门";
            case "WATERTREATMENTSYSTEM":
                return "水处理系统";
            case "WATERCOOLINGDEVICE":
                return "水冷装置";
            case "WATERTANK":
                return "水箱";
            case "WATERTANKFILTERSCREEN":
                return "水箱及过滤器滤网";
            case "AIRSUPPLYSYSTEM":
                return "送气系统";
            case "WIREFEEDINGROLLER":
                return "送丝滚轮";
            case "WIREFEEDER":
                return "送丝机";
            case "WIREFEEDERCOVER":
                return "送丝机防护罩";
            case "WIREFEEDINGHOSE":
                return "送丝软管";
            case "WIREFEEDINGSYSTEM":
                return "送丝系统";
            case "TROLLEY":
                return "台车";
            case "PLATFORM":
                return "台架";
            case "SHUTDOWNMAINTENANCE":
                return "停炉保养";
            case "EXTERNALHYDRAULIC":
                return "外部液压管路检查";
            case "OUTERAXIS":
                return "外部轴";
            case "SYSTEM":
                return "系统";
            case "LIMITDEVICE":
                return "限位装置";
            case "LINEINSPECTION":
                return "线路检查";
            case "CAR":
                return "小车";
            case "CANTILEVERBEAM":
                return "悬臂梁";
            case "CIRCULATINGCOOLINGWATER":
                return "循环冷却水";
            case "PRESSUREGAUGE":
                return "压力表";
            case "PRESSURETRANSMITTER":
                return "压力表、压力变送器";
            case "HYDRAULICPRESSURE":
                return "液压";
            case "HYDRAULICPUMPTESTMODULE":
                return "液压泵试验模块";
            case "HYDRAULICPART":
                return "液压部分";
            case "HYDRAULICPOWERMODULE":
                return "液压动力模块";
            case "HYDRAULICAUXILIARYMODULE":
                return "液压辅件模块";
            case "HYDRAULICANDBRAKESYSTEM":
                return "液压及制动系统";
            case "HYDRAULICMOTORTESTMODULE":
                return "液压马达试验模块";
            case "HYDRAULICLUBRICATIONSYSTEM":
                return "液压润滑系统";
            case "CYLINDER":
                return "油缸";
            case "OILGASPIPELINESYSTEM":
                return "油气管路系统";
            case "OILGASSYSTEM":
                return "油气系统";
            case "OILATOMIZER":
                return "油雾器";
            case "HYDRAULICPRESSTABLE":
                return "油压机工作台";
            case "APPEARANCESURFACEOILPRESS":
                return "油压机外观及表面";
            case "LIGHTINGDISTRIBUTIONCABINET":
                return "照明配电柜";
            case "BRAKINGSYSTEM":
                return "制动系统";
            case "HOST":
                return "主机";
            case "HOSTPOWERSUPPLY":
                return "主机电源";
            case "MAINENGINESWITCH":
                return "主机开关";
            case "MAINENGINEHOUSING":
                return "主机外壳";
            case "MAINBEAM":
                return "主梁";
            case "STEERINGSYSTEM":
                return "转向系统";
            case "unreal":
                return "虚拟设备";
            case "CHECK":
                return "检测";
            default:
                return assettype;
        }
    }
    //保养类型文字
    public String getMaintainTypeText(String maintainType) {
        if (maintainType == null) {
            return "保养类型为空";
        }
        switch (maintainType) {
            case "DAILY":
                return "日保养";
            case "WEEKLY":
                return "周保养";
            case "FIRSTLEVEL":
                return "一级保养";
            case "SECONDLEVEL":
                return "二级保养";
            default:
                return maintainType;
        }
    }
    //保养状态文字
    public String getStatusText(String status) {
        if (status == null) {
            return "保养状态为空";
        }
        switch (status) {
            case "PENDING":
                return "待处理";
            case "PROCESSED":
                return "已处理";
            case "LOCKED":
                return "已锁定";
            case "OVERTIME":
                return "已超时";
            case "FIRSTCHECK":
                return "一次抽检";
            case "SECONDCHECK":
                return "二次抽检";
            case "DONE":
                return "结束";
            default:
                return status;
        }
    }


    //@AceAuth("获取单个项目信息")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        main getOne = mainService.getById(id);
        return R.ok().put("instance", getOne);
    }

    //    @AceAuth("新增项目信息")
    @RequestMapping(method = RequestMethod.POST)
    public R save(@RequestBody main instance) {

        List<Object> bas = mainService.listObjs(new QueryWrapper<main>().eq("maintask_id", instance.getMaintaintaskId()));
        if (bas.size() > 0)
        {
            return R.error("任务编号已存在 不可重复使用");
        }
        else
        {
            if (mainService.save(instance))
            {
                return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
            }
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    //    @AceAuth("修改项目信息")
    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody main instance)
    {
        if (mainService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        } else {
            return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }
    }


    //    @AceAuth("删除项目信息")
    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        List<String> idList = Arrays.asList(ids);
        QueryWrapper<main> wrapper = new QueryWrapper<>();
        wrapper.in("maintask_id", idList);
        mainService.remove(wrapper);
        if (mainService.remove(wrapper)) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }
}
