package com.example.demo.storage.controller;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.annotation.AceAuth;
//import com.csicit.ace.common.pojo.domain.SysJobCalendarDO;
import com.example.demo.storage.entity.SysJobCalendarDO;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.dbplus.MapWrapper;
import com.csicit.ace.bpm.controller.BaseController;
//import com.csicit.ace.platform.core.service.SysJobCalendarService;
import com.example.demo.storage.service.SysJobCalendarService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping({"/sysJobCalendars"})
        public class SysJobCalendarController extends BaseController {
        @Autowired
        private SysJobCalendarService sysJobCalendarService;

        @RequestMapping(value = {"/{id}"}, method = {RequestMethod.GET})
        public R get(@PathVariable("id") String id) {
        SysJobCalendarDO instance = (SysJobCalendarDO)this.sysJobCalendarService.getById(id);
        return R.ok().put("instance", instance);
        }

        @RequestMapping(method = {RequestMethod.GET})
        public R list(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt((String)params.get("current"));
        int size = Integer.parseInt((String)params.get("size"));
        Page<SysJobCalendarDO> page = new Page(current, size);
        IPage list = this.sysJobCalendarService.page((IPage)page, (Wrapper)MapWrapper.getEqualInstance(params));
        return R.ok().put("page", list);
        }

        @RequestMapping(method = {RequestMethod.POST})
        public R save(@RequestBody SysJobCalendarDO instance) {
        if (this.sysJobCalendarService.save(instance))
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
        return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }

        @RequestMapping(method = {RequestMethod.PUT})
        public R update(@RequestBody SysJobCalendarDO instance) {
        if (this.sysJobCalendarService.updateById(instance))
        return R.ok(InternationUtils.getInternationalMsg("UPDATE_SUCCESS"));
        return R.error(InternationUtils.getInternationalMsg("UPDATE_FAILED"));
        }

        @RequestMapping(method = {RequestMethod.DELETE})
        public R delete(@RequestBody String[] ids) {
        if (!this.sysJobCalendarService.removeByIds(Arrays.asList(ids)))
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
        return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }

        @RequestMapping(value = {"/query/hasWorkDay/yearList"}, method = {RequestMethod.GET})
public R getHasWorkYearList(@RequestParam Map<String, Object> params) {
        String orgId = (String)params.get("orgId");
        List<String> years = this.sysJobCalendarService.getHasWorkYearList(orgId);
        return R.ok().put("workYearList", years);
        }

        @RequestMapping(value = {"/getWorkDayDataList"}, method = {RequestMethod.POST})
        public R getWorkDayDataList(@RequestBody Map<String, Object> params) {
        return this.sysJobCalendarService.getWorkDayDataList(params);
        }

        @RequestMapping(value = {"/setWorkState"}, method = {RequestMethod.POST})
        public R setWorkState(@RequestBody Map<String, Object> params) {
        if (!this.sysJobCalendarService.setWorkState(params))
        return R.error(InternationUtils.getInternationalMsg("SET_FAILED"));
        return R.ok(InternationUtils.getInternationalMsg("SET_SUCCESS"));
        }

        @RequestMapping(value = {"/setWorkDay"}, method = {RequestMethod.POST})
public R setWorkDay(@RequestBody Map<String, Object> params) {
        if (!this.sysJobCalendarService.setWorkDay(params))
        return R.error(InternationUtils.getInternationalMsg("SET_FAILED"));
        return R.ok(InternationUtils.getInternationalMsg("SET_SUCCESS"));
        }
        }



//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.csicit.ace.bpm.controller.BaseController;
//import com.csicit.ace.common.utils.internationalization.InternationUtils;
//import com.csicit.ace.common.utils.server.R;
//import com.csicit.ace.interfaces.service.IAceCode;
//import com.example.demo.basic.entity.BasInventory;
//import com.example.demo.basic.service.BasInventoryService;
//import com.example.demo.storage.entity.InStorageDetail;
//import com.example.demo.storage.entity.NowStorage;
//import com.example.demo.storage.entity.OutStorage;
//import com.example.demo.storage.entity.OutStorageDetail;
//import com.example.demo.storage.model.NowStorageDetailModel;
//import com.example.demo.storage.model.OutStorageDetailModel;
//import com.example.demo.storage.model.OutStorageRecords;
//import com.example.demo.storage.service.InStorageDetailService;
//import com.example.demo.storage.service.NowStorageService;
//import com.example.demo.storage.service.OutStorageDetailService;
//import com.example.demo.storage.service.OutStorageService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.text.ParsePosition;
//import java.text.SimpleDateFormat;
//import java.util.*;
//
//@RestController
//@RequestMapping("/outStorage")
//public class SysJobCalendarController extends BaseController {
//    @Autowired
//    private OutStorageService outStorageService;
//    @Autowired
//    private OutStorageDetailService outStorageDetailService;
//    @Autowired
//    private NowStorageService nowStorageService;
//    @Autowired
//    private InStorageDetailService inStorageDetailService;
//    @Autowired
//    private BasInventoryService basInventoryService;
//    @Autowired
//    private IAceCode iAceCode;
//
//    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
//    public R get(@PathVariable("id") String id) {
//        OutStorage outStorage = outStorageService.getById(id);
//        return R.ok().put("instance", outStorage);
//    }
//
//
//    //    @AceAuth("获取学生列表并分页")
//    @RequestMapping(method = RequestMethod.GET)
//    public R list(@RequestParam Map<String, Object> params) {
//
////        String search = params.get("search").toString();
//        int current = Integer.parseInt(params.get("current").toString());
//        int size = Integer.parseInt(params.get("size").toString());
//        Integer startNum = (current - 1) * size + 1;
//        Integer endNum = current * size;
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("startNum", startNum);
//        map.put("endNum", endNum);
////        map.put("firstDataId", firstDataId);
////        map.put("search", search);
//        List<OutStorage> records = outStorageService.queryOutStorageList(map);
//        Integer totalCount = outStorageService.totalOutStorage(map);
//        Map<String, Object> pageMap = new HashMap<>();
//        pageMap.put("records", records);
//        pageMap.put("total", totalCount);
//        return R.ok().put("page", pageMap);
//    }
//
//
//    @RequestMapping(value = "queryNowStorageDetailList",method = RequestMethod.GET)
//    public R queryNowStorageDetailList(@RequestParam Map<String, Object> params) {
//        String search = params.get("search").toString();
//        String roomId = params.get("roomId").toString();
//
//        int current = Integer.parseInt(params.get("current").toString());
//        int size = Integer.parseInt(params.get("size").toString());
//        Integer startNum = (current - 1) * size+1;
//        Integer endNum = current * size;
//
//        Map<String,Object> map = new HashMap<>();
//        map.put("startNum", startNum);
//        map.put("endNum", endNum);
//        map.put("search", search);
//        map.put("roomId", roomId);
//        List<NowStorageDetailModel> records = outStorageService.queryNowStorageDetailList(map);
//        Integer totalCount = outStorageService.totalNowStorageDetail(map);
//        Map<String, Object> pageMap = new HashMap<>();
//        pageMap.put("records", records);
//        pageMap.put("total", totalCount);
//        return R.ok().put("page", pageMap);
//    }
//
//    //    @AceAuth("获取出库单号")
//    @RequestMapping(value = "getOutStorageCode", method = RequestMethod.GET)
//    public R getOutStorageCode() {
//        String code = iAceCode.getNextNum("znzz-szf-a", "outStorageCode");
////        System.out.println("2354354324545"+code);
//        return R.ok().put("list",code);
//    }
////    /**
////     * 查询出 仓库 的ID 和 名称（ROOM_NO + ROOM_NAME)
////     */
////    @GetMapping("/action/roomList")
////    public R roomList() {
////        List<InStorage> map = inStorageService.queryRoomIdAndName();
////        return R.ok().put("page", map);
////    }
////
////    /**
////     * 通过ID查询出 仓库 的ID 和 名称（ROOM_NO + ROOM_NAME)
////     */
////    @RequestMapping(value = "findRoomIdAndNameById/{id}", method = RequestMethod.GET)
////    public R findRoomIdAndNameById(@PathVariable("id") String id) {
////        StorageRoom storageRoom = inStorageService.findRoomIdAndNameById(id);
////        return R.ok().put("instance", storageRoom);
////    }
////
//    /**
//     * 查出     出库单的明细
//     */
//    //    @AceAuth("获取学生列表并分页")
//    @GetMapping("/action/queryOutStorageDetailByOutStorageId")
//    public R getInStoreDetailList(@RequestParam Map<String, Object> params) {
//        String outStorageId = params.get("outStorageId").toString();
//        List<OutStorageDetailModel> list = outStorageService.queryOutStorageDetailByOutStorageId(outStorageId);
//        return R.ok().put("page", list);
//    }
//
//
//    /**
//     * 添加/修改出库单详情
//     * @param params
//     * @return
//     */
//    @RequestMapping(method = RequestMethod.POST, value = "/action/addOrUpdateOutStorage")
//    public R save(@RequestBody Map<String, Object> params) {
////System.out.println(params);
//        String isInserting = params.get("isInserting").toString();
//        String outStorageId = params.get("id").toString();
//        String outStorageNo = params.get("outStorageNo").toString();
//        String outStorageCategory = params.get("outStorageCategory").toString();
//        String orderNo = params.get("orderNo").toString();
//        String receiverId = params.get("receiverId").toString();
//        String receiverName = params.get("receiverName").toString();
//        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");//注意月份是MM
//        ParsePosition pos = new ParsePosition(0);
//        Date receiveTime = simpleDateFormat.parse(params.get("receiveTime").toString(), pos);
//        String receiveDepId = params.get("receiveDepId").toString();
//        String receiveDepName = params.get("receiveDepName").toString();
//        String updateUserName = params.get("updateUserName").toString();
//        String updateUserId = params.get("updateUserId").toString();
//        String createUserId = params.get("createUserId").toString();
//        String createUserName = params.get("createUserName").toString();
//        String createTime = params.get("createTime").toString();
//        String remarks = (String) (params.get("remarks"));
////        remarks = (String) (params.get("remarks"));
//        try {
//            if (isInserting == "true") {
//                OutStorage outStorage = new OutStorage();
//                outStorage.setId(outStorageId);
//                outStorage.setOrderNo(orderNo);
//                outStorage.setOutStorageNo(outStorageNo);
//                outStorage.setOutStorageCategory(outStorageCategory);
//                outStorage.setReceiverId(receiverId);
//                outStorage.setReceiverName(receiverName);
//                outStorage.setReceiveTime(receiveTime);
//                outStorage.setReceiveDepId(receiveDepId);
//                outStorage.setReceiveDepName(receiveDepName);
//                outStorage.setUpdateUserName(updateUserName);
//                outStorage.setUpdateUserId(updateUserId);
//                outStorage.setCreateUserId(createUserId);
//                outStorage.setCreateUserName(createUserName);
//                outStorage.setCreateTime(new Date());
//                outStorage.setRemarks(remarks);
//                outStorageService.save(outStorage);
//            } else if (isInserting == "false") {
//                String id = params.get("id").toString();
//                OutStorage outStorage = new OutStorage();
//                outStorage.setId(id);
//                outStorage.setOutStorageCategory(outStorageCategory);
//                outStorage.setOrderNo(orderNo);
//                outStorage.setOutStorageNo(outStorageNo);
//                outStorage.setReceiverId(receiverId);
//                outStorage.setReceiverName(receiverName);
//                outStorage.setReceiveDepId(receiveDepId);
//                outStorage.setReceiveDepName(receiveDepName);
//                outStorage.setReceiveTime(receiveTime);
//                outStorage.setUpdateUserId(receiverId);
//                outStorage.setUpdateUserName(receiverName);
//                outStorage.setUpdateUserName(updateUserName);
//                outStorage.setUpdateUserId(updateUserId);
//                outStorage.setUpdateTime(new Date());
//                outStorage.setRemarks(remarks);
//                outStorageService.updateById(outStorage);
//            }
//            //添加
//            List<OutStorageRecords> stores1 = new ArrayList<>();
//            List<Map<String, Object>> list1 = (List<Map<String, Object>>) params.get("insertRecords");
//            for (int i = 0; i < list1.size(); i++) {
//                Map<String, Object> map = list1.get(i);
//                OutStorageRecords item =
//                        new OutStorageRecords((String) map.get("id"), (Integer.parseInt(map.get("outNum").toString())),
//                                (String) map.get("instorageDetailId"), (String) map.get("remarks"));
//                stores1.add(item);
//            }
//            List<OutStorageDetail> insertRecords = new ArrayList<>();
//            for (OutStorageRecords dou : stores1) {
//                OutStorageDetail outStorageDetail = new OutStorageDetail();
//                outStorageDetail.setId(UUID.randomUUID().toString());
//                outStorageDetail.setInstorageDetailId(dou.getInstorageDetailId());
//                outStorageDetail.setOutstorageId(outStorageId);
//                outStorageDetail.setOutNum(dou.getOutNum());
//                outStorageDetail.setCreateUserId(createUserId);
//                outStorageDetail.setCreateUserName(createUserName);
//                outStorageDetail.setCreateTime(new Date());
//                outStorageDetail.setRemarks(dou.getRemarks());
//                insertRecords.add(outStorageDetail);
//            }
//            if (insertRecords.size() > 0) {
//                outStorageDetailService.saveBatch(insertRecords);
//            }
//            //修改
//            List<OutStorageRecords> stores2 = new ArrayList<>();
//            List<Map<String, Object>> list2 = (List<Map<String, Object>>) params.get("updateRecords");
//            for (int i = 0; i < list2.size(); i++) {
//                Map<String, Object> map = list2.get(i);
//                OutStorageRecords item =
//                        new OutStorageRecords((String) map.get("id"), (Integer.parseInt(map.get("outNum").toString())),
//                                (String) map.get("instorageDetailId"), (String) map.get("remarks"));
//                stores2.add(item);
//            }
//            List<OutStorageDetail> updateRecords = new ArrayList<>();
//            for (OutStorageRecords dou : stores2) {
//                OutStorageDetail outStorageDetail = new OutStorageDetail();
//                outStorageDetail.setId(dou.getId());
//                outStorageDetail.setOutNum(dou.getOutNum());
//                outStorageDetail.setInstorageDetailId(dou.getInstorageDetailId());
//                outStorageDetail.setCreateUserId(createUserId);
//                outStorageDetail.setCreateUserName(createUserName);
//                outStorageDetail.setCreateTime(new Date());
//                outStorageDetail.setRemarks(dou.getRemarks());
//                updateRecords.add(outStorageDetail);
//            }
//            if (updateRecords.size() > 0) {
//                outStorageDetailService.updateBatchById(updateRecords);
//            }
//            //删除
//            List<OutStorageRecords> stores3 = new ArrayList<>();
//            List<Map<String, Object>> list3 = (List<Map<String, Object>>) params.get("removeRecords");
//            for (int i = 0; i < list3.size(); i++) {
//                Map<String, Object> map = list3.get(i);
//                OutStorageRecords item =
//                        new OutStorageRecords((String) map.get("id"), (Integer.parseInt(map.get("outNum").toString())),
//                                (String) map.get("instorageDetailId"), (String) map.get("remarks"));
//                stores3.add(item);
//            }
//            String ids = "";
//            for (OutStorageRecords dou : stores3) {
//                ids += dou.getId() + ',';
//            }
////            System.out.println("removeRecord ids.length");
////            System.out.println(ids.length());
////            System.out.println("11111111111111111111111");
//            outStorageDetailService.removeByIds(Arrays.asList(ids.split(",")));
//        } catch (Exception e) {
//            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
//        }
//        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//    }
//
//
//    /**
//     * 出库单提交。减少当前库存
//     * @param params
//     * @return
//     */
//    @PostMapping("/nowStorageReduce")
//    public R inStorageDetailSubmit(@RequestBody Map<String, Object> params) {
//        String outStorageId = params.get("outStorageId").toString();
//        String createUserId = params.get("createUserId").toString();
//        String createUserName = params.get("createUserName").toString();
//        String orderNo = params.get("orderNo").toString();
//        String nowStorageAllSureFlag = "1";   //作为检查库存是否充足的标识
//        //查询出 所有的入库单内容
//        QueryWrapper<OutStorageDetail> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("outStorage_Id", outStorageId);
//        List<OutStorageDetail> list = outStorageDetailService.list(queryWrapper);
//        //先确定现有库存的库存量
//        for (OutStorageDetail dou : list) {
//            String inStorageDetailId = dou.getInstorageDetailId();
//            QueryWrapper<NowStorage> nowStorageQueryWrapper = new QueryWrapper<>();
//            nowStorageQueryWrapper.eq("instorage_detail_id", inStorageDetailId);
//            NowStorage nowStorage = nowStorageService.getOne(nowStorageQueryWrapper);
//            if (dou.getOutNum() > nowStorage.getAmountOfStock()||nowStorage.getAmountOfStock()==0) {
////                    QueryWrapper<InStorageDetail> inStorageDetailQueryWrapper = new QueryWrapper<>();
////                    inStorageDetailQueryWrapper.eq("id", inStorageDetailId);
//                InStorageDetail inStorageDetails = inStorageDetailService.getById(inStorageDetailId);
//                String inventoryId = inStorageDetails.getInventoryId();
//                String batchNo = inStorageDetails.getBatchNo();
//                BasInventory basInventory = basInventoryService.getById(inventoryId);
//                String basInventoryName = basInventory.getInventoryName();
//                nowStorageAllSureFlag = "0";
//                return R.error("批次号为'" + batchNo + "'" + "的'" + basInventoryName + "‘" + "物资库存不足");
//            }
//        }
//        if (nowStorageAllSureFlag == "1") {
//            List<NowStorage> nowStorageList = new ArrayList<>();
//            List<OutStorageDetail> outStorageDetails = new ArrayList<>();
//
//            for (OutStorageDetail dou : list) {
//                //更新提交人
//                OutStorageDetail outStorageDetail = new OutStorageDetail();
//                outStorageDetail.setOrderNo(orderNo);
//                outStorageDetail.setId(dou.getId());
//                outStorageDetail.setSubmitUserId(createUserId);
//                outStorageDetail.setSubmitTime(new Date());
//                outStorageDetail.setSubmitUserName(createUserName);
//                outStorageDetails.add(outStorageDetail);
//                //更新当前库存
//                QueryWrapper<NowStorage> nowStorageQueryWrapper = new QueryWrapper<>();
//                nowStorageQueryWrapper.eq("instorage_detail_id", dou.getInstorageDetailId());
//                NowStorage nowStorage = nowStorageService.getOne(nowStorageQueryWrapper);
//                nowStorage.setAmountOfStock(nowStorage.getAmountOfStock() - dou.getOutNum());
//                outStorageDetailService.updateBatchById(outStorageDetails);
//                nowStorageList.add(nowStorage);
//            }
//            nowStorageService.updateBatchById(nowStorageList);
//            OutStorage outStorage = outStorageService.getById(outStorageId);
//            outStorage.setEnsureFlag(1);
//            outStorage.setUpdateUserName(createUserName);
//            outStorage.setUpdateUserId(createUserId);
//            outStorage.setUpdateTime(new Date());
//            outStorageService.updateById(outStorage);
//            }
//        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
//    }
//}

