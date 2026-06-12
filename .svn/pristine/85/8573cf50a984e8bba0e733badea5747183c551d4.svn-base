package com.example.demo.production.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.csicit.ace.bpm.BpmManager;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.common.utils.system.SecurityUtils;
//import com.example.demo.storage.entity.InStorageDetail;
//import com.example.demo.storage.model.InStorageDetailListModel;
//import com.example.demo.storage.model.InStorageDetailModel;
//import com.example.demo.storage.service.InStorageDetailService;
//import com.example.demo.storage.service.NowStorageService;
import com.example.demo.production.entity.ManufOrderDetails;
import com.example.demo.production.model.ManufOrderDetailsModel;
import com.example.demo.production.model.ManufOrderDetailsListModel;
import com.example.demo.production.service.ManufOrderDetailsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/ManufOrderDetails")
public class ManufOrderDetailsController extends BaseController {
//    @Autowired
//    private InStorageDetailService inStorageDetailService;
    @Autowired
    BpmManager bpmManager;
    @Autowired
    protected SecurityUtils securityUtils;
//    @Autowired
//    private NowStorageService nowStorageService;

    @Autowired
    private ManufOrderDetailsService manufOrderDetailsService;

    //    @AceAuth("获取学生列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        String search = params.get("search").toString();
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String startDate=params.get("beginTime")!=null?params.get("beginTime").toString():"";
        String endDate = params.get("endTime") != null ? params.get("endTime").toString() : "";
        String workShop=params.get("workShop")!=null?params.get("workShop").toString():"";
        String orderState=params.get("orderState")!=null?params.get("orderState").toString():"";
        String clientName=params.get("clientName")!=null?params.get("clientName").toString():"";
//        String workShop = ((JSONObject) JSON.parse(workShopStr)).get("label")!=null?((JSONObject) JSON.parse(workShopStr)).get("label").toString():"";
        Integer startNum = (current - 1) * size+1;
        //((JSONObject) aa).get("label")
        Integer endNum = current * size;

        Map<String,Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        map.put("search", search);
        map.put("startDate", startDate);
        map.put("endDate", endDate);
        map.put("workShop", workShop);
        map.put("orderState", orderState);
        map.put("clientName", clientName);
        List<ManufOrderDetailsListModel> records = manufOrderDetailsService.queryManufOrderDetailsList(map);
        Integer totalCount = manufOrderDetailsService.totalManufOrderDetails(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
    }

//    @Transactional
//    @RequestMapping(value = "/update",method=RequestMethod.POST)
//    public R save(@RequestBody ManufOrderDetails manufOrderDetails){
//        manufOrderDetails.setFlowCodeId(manufOrderDetails.getFlowCodeId());
//        manufOrderDetails.setFlowCode("CountChange");
//        manufOrderDetails.setCreateTime(new Date());
//        manufOrderDetails.setCreateUserId(securityUtils.getCurrentUserId());
//        manufOrderDetails.setCreateUserName(securityUtils.getCurrentUser().getRealName());
//        System.out.println("142454545"+manufOrderDetails);
//        String iDD = manufOrderDetails.getId();
//        Integer amountOfStock = manufOrderDetails.getQuantity();
//           FlowInstance countChange = bpmManager.createFlowInstanceByCode("CountChange",manufOrderDetails.getFlowCodeId());
//           if(countChange.getId().length()>0) {
//               manufOrderDetailsService.updateById(manufOrderDetails);
////               nowStorageService.updateNo(amountOfStock,iDD);
//           }
//         return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ManufOrderDetailsModel manufOrderDetailsModelList = manufOrderDetailsService.GetManufOrderDetails(id);
        return R.ok().put("instance", manufOrderDetailsModelList);
    }

    @RequestMapping(method = RequestMethod.PUT)
    public R update(@RequestBody ManufOrderDetails instance) {
        if (manufOrderDetailsService.updateById(instance)) {
            return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
    }
//    @RequestMapping(value = "/moallocateView", method = RequestMethod.GET)
//    public R queryMoallocateDetail(@RequestParam(value = "id") String id,
//                              @RequestParam(value = "prodNumber") String prodNumber,
//                              @RequestParam(value = "lineNumber") String lineNumber) {
//        Map<String,Object> map = new HashMap<>();
//        map.put("id", id);
//        map.put("prodNumber", prodNumber);
//        map.put("lineNumber", lineNumber);
//        Map<String, Object> MoallocateDetail = manufOrderDetailsService.GetMoallocateDetail(map);
//        return R.ok().put("instance", MoallocateDetail);
//    }
    @RequestMapping(value = "/moallocateView", method = RequestMethod.GET)
    public R queryMoallocateDetail(@RequestParam(value = "id") String id,
                                   @RequestParam(value = "prodNumber") String prodNumber,
                                   @RequestParam(value = "lineNumber") String lineNumber) {
        Map<String,Object> map = new HashMap<>();
        map.put("id", id);
        map.put("prodNumber", prodNumber);
        map.put("lineNumber", lineNumber);
        List<Map<String, Object>> MoallocateDetail = manufOrderDetailsService.GetMoallocateDetail(map);
        return R.ok().put("instance", MoallocateDetail);
    }


    /**
     * 订单分割
     * */
    @RequestMapping(value = "/ManufOrderSplit", method = RequestMethod.POST)
    public R manufOrderSplit(@RequestParam(value = "ManuOrderId") String ManuOrderId,
                             @RequestParam(value = "remainQty") String remainQty,
                             @RequestParam(value = "splitQty") String splitQty,
                             @RequestParam(value = "OrderRemark") String OrderRemark) {
//        ManufOrderDetailsModel originalmanufOrder = manufOrderDetailsService.GetManufOrderDetails(ManuOrderId);
        ManufOrderDetails originalmanufOrder = manufOrderDetailsService.getById(ManuOrderId);
        ManufOrderDetails splitmanufOrder=new ManufOrderDetails();
        originalmanufOrder.setOrdenumber(remainQty);
        BeanUtils.copyProperties(originalmanufOrder,splitmanufOrder);
        splitmanufOrder.setId(null);
        splitmanufOrder.setOrdenumber(splitQty);
//        List<ManufOrderDetails> ManufOrderList = manufOrderDetailsService.list(new QueryWrapper<ManufOrderDetails>()
//                        .eq("prodnumber", originalmanufOrder.getProdnumber())
//                        .eq("linenumber",originalmanufOrder.getLinenumber()));
//        int findrow=ManufOrderList.size();
        String Batchnumber=originalmanufOrder.getBatchnumber();
        originalmanufOrder.setBatchnumber(Batchnumber+"_01");
        splitmanufOrder.setBatchnumber(Batchnumber+"_02");
        manufOrderDetailsService.save(splitmanufOrder);
        manufOrderDetailsService.updateById(originalmanufOrder);
//        splitmanufOrder.setBatchNumber(originalmanufOrder.getBatchNumber()+"_01");
//        manufOrderDetailsService.save(splitmanufOrder);
//        splitmanufOrder=originalmanufOrder;
//        originalmanufOrder.setOrdeNumber(remainQty);
//        splitmanufOrder.setOrdeNumber(splitQty);
//        splitmanufOrder.setBatchNumber(splitmanufOrder.getOrdeNumber()+"_01");
        return R.ok("订单分割成功!");
    }

    /**
     * 批量维护交货期
     * */
    @RequestMapping(value = "/BatchEdit", method = RequestMethod.POST)
    public R batchEdit(@RequestParam Map<String, Object> params) {
        String selectRecordIds = params.get("selectRecordIds") != null ? params.get("selectRecordIds").toString() : "";
        String planStartTime = params.get("planStartTime") != null ? params.get("planStartTime").toString() : "";
        Date date1 = null;
        try {
            date1 = new SimpleDateFormat("yyyy-MM-dd").parse(planStartTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        JSONArray RecordIds = JSON.parseArray(selectRecordIds);
        if(RecordIds.size()>0) {
            for (int i = 0; i < RecordIds.size(); i++) {
                ManufOrderDetails ManufOrderDetails = manufOrderDetailsService.getById(RecordIds.get(i).toString());
                ManufOrderDetails.setActualdelitime(date1);
                manufOrderDetailsService.updateById(ManufOrderDetails);
            }
        }
        return R.ok("维护交货期成功!");
    }

    /**
     * 更新最小齐套数量
     * */
    @RequestMapping(value = "/complete", method = RequestMethod.POST)
    public R complete(@RequestParam(value = "ManuOrderId") String ManuOrderId) {
        List<Map<String, Object>> num;
        List<ManufOrderDetails> ManufOrderList=manufOrderDetailsService.list(new QueryWrapper<ManufOrderDetails>().isNotNull("prodnumber"));
        for (int i = 0; i <ManufOrderList.size() ; i++) {
            Map<String,Object> map = new HashMap<>();
            map.put("id", ManufOrderList.get(i).getProdnumber());
            num= manufOrderDetailsService.getcompletenum(map);
            String complete=num!=null ? num.get(0).get("dd").toString(): "";
            ManufOrderList.get(i).setRemarks(complete);
            manufOrderDetailsService.updateById(ManufOrderList.get(i));
        }
        return R.ok("更新齐套数成功!");
    }
    /**
     * 齐套分析页面
     * */
    @RequestMapping(value = "/CompleteOrderDetails",method = RequestMethod.POST)
    public R completelist(@RequestParam Map<String, Object> params) {
        String RecordIds = params.get("selectRecordIds") != null ? params.get("selectRecordIds").toString() : "";
        String RecordNumbers = params.get("selectRecordNumbers") != null ? params.get("selectRecordNumbers").toString() : "";
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size+1;
        Integer endNum = current * size;
        Map<String,Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        JSONArray Ids = JSON.parseArray(RecordIds);
        JSONArray Numbers = JSON.parseArray(RecordNumbers);
        map.put("Ids", Ids);
        map.put("Numbers",Numbers);
        List<ManufOrderDetailsListModel> records = manufOrderDetailsService.queryManufOrderByIds(map);
        //根据订单号ERP查询子见清单库存信息
        List<Map<String, Object>> queryMatterInfo= manufOrderDetailsService.queryMatterInfo(map);
        //先清空上次齐套性MES表中信息
        manufOrderDetailsService.deleteMatterInfo(map);
        //把子件清单的库存写进MES表中
        manufOrderDetailsService.insertMatterInfo(queryMatterInfo);
        Integer totalCount = manufOrderDetailsService.totalManufOrderDetails(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
    }

    /**
     * 派工
     * */
    @RequestMapping(value = "/DispatchOrder", method = RequestMethod.POST)
    public R dispatchOrder(@RequestParam(value = "ManuOrderId") String ManuOrderId,
                             @RequestParam(value = "remainQty") String remainQty,
                             @RequestParam(value = "splitQty") String splitQty,
                             @RequestParam(value = "OrderRemark") String OrderRemark) {
        ManufOrderDetails originalmanufOrder = manufOrderDetailsService.getById(ManuOrderId);
        ManufOrderDetails splitmanufOrder=new ManufOrderDetails();
        originalmanufOrder.setOrdenumber(remainQty);
        BeanUtils.copyProperties(originalmanufOrder,splitmanufOrder);
        splitmanufOrder.setId(null);
        splitmanufOrder.setOrdenumber(splitQty);
//        List<ManufOrderDetails> ManufOrderList = manufOrderDetailsService.list(new QueryWrapper<ManufOrderDetails>()
//                        .eq("prodnumber", originalmanufOrder.getProdnumber())
//                        .eq("linenumber",originalmanufOrder.getLinenumber()));
//        int findrow=ManufOrderList.size();
        String Batchnumber=originalmanufOrder.getBatchnumber();
        originalmanufOrder.setBatchnumber(Batchnumber+"_01");
        splitmanufOrder.setBatchnumber(Batchnumber+"_02");
        splitmanufOrder.setOrderstate("已派工");
        manufOrderDetailsService.save(splitmanufOrder);
        manufOrderDetailsService.updateById(originalmanufOrder);
//        ManufOrderDetails originalmanufOrder = manufOrderDetailsService.getById(ManuOrderId);
//        ManufOrderDetails splitmanufOrder=new ManufOrderDetails();
//        originalmanufOrder.setOrdenumber(remainQty);
//        BeanUtils.copyProperties(originalmanufOrder,splitmanufOrder);
//        splitmanufOrder.setId(null);
//        splitmanufOrder.setOrdenumber(splitQty);
//        String Batchnumber=originalmanufOrder.getBatchnumber();
//        originalmanufOrder.setBatchnumber(Batchnumber+"_01");
//        splitmanufOrder.setBatchnumber(Batchnumber+"_02");
//        manufOrderDetailsService.save(splitmanufOrder);
//        manufOrderDetailsService.updateById(originalmanufOrder);
        return R.ok("订单分割成功!");
    }
    /**
     * 同步生产订单数据
     * */
    @RequestMapping(value = "/getOrderFormErp",method = RequestMethod.POST)
    public R getOrderFormErp(@RequestParam Map<String, Object> params) {
        Map<String,Object> map = new HashMap<>();
//        map.put("startNum", startNum);
//        map.put("endNum", endNum)
        String RecordIds = params.get("selectRecordIds") != null ? params.get("selectRecordIds").toString() : "";
        String RecordNumbers = params.get("selectRecordNumbers") != null ? params.get("selectRecordNumbers").toString() : "";
        JSONArray Ids = JSON.parseArray(RecordIds);
        JSONArray Numbers = JSON.parseArray(RecordNumbers);
        map.put("Ids", Ids);
        map.put("Numbers",Numbers);
        List<Map<String, Object>> queryErpOrder=manufOrderDetailsService.getOrderFormErp(map);
        int num0=manufOrderDetailsService.insertMesOrder();
        int num=manufOrderDetailsService.updateMesOrder(queryErpOrder);
        return R.ok("订单分割成功!");
    }

    /**
     * 计算齐套数量
     * */
    @RequestMapping(value = "/calculateComplete",method = RequestMethod.POST)
    public R calculateComplete(@RequestParam Map<String, Object> params) {
//        int arr[] = { 33,9,-1,19,-2 };
//		System.out.println("排序前");
//		System.out.println(Arrays.toString(arr));
//        bublleSort(arr);
//		System.out.println("排序后");
//		System.out.println(Arrays.toString(arr));
        JSONArray tainOptionTemp=params.get("tainOption") != null ? JSON.parseArray(params.get("tainOption").toString()): null;
        bublleSort(tainOptionTemp);
        //优先级结果倒排
        List<JSONObject> list = JSONArray.parseArray(tainOptionTemp.toJSONString(), JSONObject.class);
        Collections.reverse(list);
        JSONArray tainOption = JSONArray.parseArray(list.toString());
        List Ids = new ArrayList();
        for (int i = 0; i < tainOption.size(); i++) {
            Ids.add(((JSONObject) tainOption.get(i)).get("id").toString());
        }
//        String RecordIds = params.get("selectRecordIds") != null ? params.get("selectRecordIds").toString() : "";
//        String RecordNumbers = params.get("selectRecordNumbers") != null ? params.get("selectRecordNumbers").toString() : "";
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size+1;
        Integer endNum = current * size;
        Map<String,Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
//        JSONArray Ids = JSON.parseArray(RecordIds);
//        JSONArray Numbers = JSON.parseArray(RecordNumbers);
        map.put("Ids", Ids);
//        map.put("Numbers",Numbers);
        List<ManufOrderDetailsListModel> records = manufOrderDetailsService.queryManufOrderByIds(map);
        Integer totalCount = manufOrderDetailsService.totalManufOrderDetails(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
// return R.ok("齐套计算成功!");
//        String RecordIds = params.get("selectRecordIds") != null ? params.get("selectRecordIds").toString() : "";
//        String RecordNumbers = params.get("selectRecordNumbers") != null ? params.get("selectRecordNumbers").toString() : "";
//        int current = Integer.parseInt(params.get("current").toString());
//        int size = Integer.parseInt(params.get("size").toString());
//        Integer startNum = (current - 1) * size+1;
//        Integer endNum = current * size;
//        Map<String,Object> map = new HashMap<>();
//        map.put("startNum", startNum);
//        map.put("endNum", endNum);
//        JSONArray Ids = JSON.parseArray(RecordIds);
//        JSONArray Numbers = JSON.parseArray(RecordNumbers);
//        map.put("Ids", Ids);
//        map.put("Numbers",Numbers);
//        List<ManufOrderDetailsListModel> records = manufOrderDetailsService.queryManufOrderByIds(map);
//        List<Map<String, Object>> queryMatterInfo= manufOrderDetailsService.queryMatterInfo(map);
//        manufOrderDetailsService.deleteMatterInfo(queryMatterInfo);
//        manufOrderDetailsService.insertMatterInfo(queryMatterInfo);
//        Integer totalCount = manufOrderDetailsService.totalManufOrderDetails(map);
//        Map<String, Object> pageMap = new HashMap<>();
//        pageMap.put("records", records);
//        pageMap.put("total", totalCount);
//        return R.ok().put("page", pageMap);
    }
    public void bublleSort(JSONArray arr) {
//        int getcompletestat = getcompletestat("1000450450", 100);
        SimpleDateFormat format =
                new SimpleDateFormat("yyyy-MM-dd");
        Object temp = null;// 定义临时变量
        boolean flag = false;// 标识变量，表示是否进行过交换
        for (int i = 0; i < arr.size() - 1; i++) {
            //给物料arr[i]分配物料,更新completeset中tempstock值
//            String prodNumber_i= ((JSONObject) arr.get(arr.size() - 1-i)).get("prodNumber").toString();
//            int qty_i= Integer.parseInt(((JSONObject) arr.get(arr.size() - 1-i)).get("ordeNumber").toString());
//            updateTempStocks(prodNumber_i,qty_i);
            for (int j = 0; j < arr.size()- 1 - i; j++) {
                //订单优先级比较
                int priority_j = Integer.valueOf(((JSONObject) arr.get(j)).get("priority").toString());
                int priority_j_1 = Integer.valueOf(((JSONObject) arr.get(j + 1)).get("priority").toString());
                if (priority_j>priority_j_1) {
                    flag = true;// 标识变量为真，那么就执行这段代码
                    temp = arr.get(j);
                    arr.set(j,arr.get(j+1));
                    arr.set(j + 1,temp);
                }else if(priority_j==priority_j_1){
                    try {
                        //交货期比较
                        Date contDelitime_j = format.parse(((JSONObject) arr.get(j)).get("contDelitime").toString());
                        Date contDelitime_j_1 = format.parse(((JSONObject) arr.get(j + 1)).get("contDelitime").toString());
                        int compareTo = contDelitime_j.compareTo(contDelitime_j_1);
                        if (compareTo == -1) {
                            flag = true;// 标识变量为真，那么就执行这段代码
                            temp = arr.get(j);
                            arr.set(j, arr.get(j + 1));
                            arr.set(j + 1, temp);
                        } else if (compareTo == 0) {
                            //比较齐套状态
                            String prodNumber_j = ((JSONObject) arr.get(j)).get("prodNumber").toString();
                            int qty_j = Integer.parseInt(((JSONObject) arr.get(j)).get("ordeNumber").toString());
                            String prodNumber_j_1 = ((JSONObject) arr.get(j + 1)).get("prodNumber").toString();
                            int qty_j_1 = Integer.parseInt(((JSONObject) arr.get(j + 1)).get("ordeNumber").toString());
                            int stat_j = getcompletestat(prodNumber_j, qty_j);
                            int stat_j_1 = getcompletestat(prodNumber_j_1, qty_j_1);
                            if (stat_j > stat_j_1) {
                                flag = true;// 标识变量为真，那么就执行这段代码
                                temp = arr.get(j);
                                arr.set(j, arr.get(j + 1));
                                arr.set(j + 1, temp);
                            } else if (stat_j == stat_j_1) {
                            //比较批次号 先比较_的个数 相同再比较_01个数
                            //_的个数越少优先级越高，_01个数多优先级高
                            String batchNumber_j = ((JSONObject) arr.get(j)).get("batchNumber").toString();
                            String batchNumber_j_1 = ((JSONObject) arr.get(j + 1)).get("batchNumber").toString();
                            int Number_j = batchNumber_j.length() - batchNumber_j.replaceAll("_", "").length();
                            int Number_j_1 = batchNumber_j_1.length() - batchNumber_j_1.replaceAll("_", "").length();
                            if (Number_j < Number_j_1) {
                                flag = true;// 标识变量为真，那么就执行这段代码
                                temp = arr.get(j);
                                arr.set(j, arr.get(j + 1));
                                arr.set(j + 1, temp);
                            } else if (Number_j == Number_j_1) {
                                int Number_01_j = batchNumber_j.length() - batchNumber_j.replaceAll("_01", "").length();
                                int Number_01_j_1 = batchNumber_j_1.length() - batchNumber_j_1.replaceAll("_01", "").length();
                                if (Number_01_j > Number_01_j_1) {
                                    flag = true;// 标识变量为真，那么就执行这段代码
                                    temp = arr.get(j);
                                    arr.set(j, arr.get(j + 1));
                                    arr.set(j + 1, temp);
                                }
                            }
                        }
                    }
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
            }
//            给物料arr[i]分配物料,更新completeset中tempstock值
            String prodNumber_i= ((JSONObject) arr.get(arr.size() - 1-i)).get("prodNumber").toString();
            int qty_i= Integer.parseInt(((JSONObject) arr.get(arr.size() - 1-i)).get("ordeNumber").toString());
            updateTempStocks(prodNumber_i,qty_i);
//            System.out.println("第"+i+"次排序");
//            System.out.println(Arrays.toString(arr));

            if (flag == false) {// 在一趟排序中，一次都没交换过
                break;
            } else {
                flag = false;// 重置flag，进行下一次轮询（判断，循环）
            }
        }
    }
    //获取订单齐套状态 返回不齐套状态值0或者齐套状态值1
    public int getcompletestat(String prodNumber, Integer order_qty) {
        Map<String,Object> map = new HashMap<>();
//        map.put("id", id);
        map.put("prodNumber", prodNumber);
//        map.put("lineNumber", lineNumber);
        List<Map<String, Object>> MoallocateDetail = manufOrderDetailsService.GetMoallocateDetail(map);
//        List<Map<String, Object>> Detaillist =new ArrayList<Map<String, Object>>();
        for (int i = 0; i < MoallocateDetail.size(); i++) {
            Map<String,Object> Detail = new HashMap<>();
            Detail.put("InvCode",MoallocateDetail.get(i).get("InvCode"));
            Detail.put("WhCode",MoallocateDetail.get(i).get("WhCode"));
            Detail.put("Qty",new BigDecimal(MoallocateDetail.get(i).get("Qty").toString()).intValue()*order_qty);
            int completestat=manufOrderDetailsService.getcompletestat(Detail);
            if(completestat<0){
                return 0;
            }
        }
        return 1;
    }
    public void updateTempStocks(String prodNumber, Integer order_qty) {
      //减去分配好的物料
        Map<String,Object> map = new HashMap<>();
//        map.put("id", id);
        map.put("prodNumber", prodNumber);
//        map.put("lineNumber", lineNumber);
        List<Map<String, Object>> MoallocateDetail = manufOrderDetailsService.GetMoallocateDetail(map);
//        List<Map<String, Object>> Detaillist =new ArrayList<Map<String, Object>>();
        for (int i = 0; i < MoallocateDetail.size(); i++) {
            Map<String,Object> Detail = new HashMap<>();
            Detail.put("InvCode",MoallocateDetail.get(i).get("InvCode"));
            Detail.put("WhCode",MoallocateDetail.get(i).get("WhCode"));
            Detail.put("Qty",new BigDecimal(MoallocateDetail.get(i).get("Qty").toString()).intValue()*order_qty);
            manufOrderDetailsService.updateTempStocks(Detail);
        }
    }


//    public class bolle {
//        public static void main(String[] args) {
//            int arr[] = { 3, 9, 10, 19, 20 };
//            bublleSort(arr);
//        }
//
//    }

}
