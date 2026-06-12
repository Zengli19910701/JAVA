package com.example.demo.storage.controller;

//import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.bpm.controller.BaseController;
import com.csicit.ace.common.utils.StringUtils;
import com.csicit.ace.common.utils.internationalization.InternationUtils;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IAceCode;
import com.example.demo.storage.entity.InStorage;
import com.example.demo.storage.entity.InStorageDetail;
import com.example.demo.storage.entity.NowStorage;
import com.example.demo.storage.entity.StorageRoom;
import com.example.demo.storage.model.InStorageDetailModel;
import com.example.demo.storage.model.InStorageModel;
import com.example.demo.storage.model.InStorageRecords;
import com.example.demo.storage.service.InStorageDetailService;
import com.example.demo.storage.service.InStorageService;
import com.example.demo.storage.service.NowStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/inStorage")
public class InStorageController extends BaseController {
    @Autowired
    private InStorageService inStorageService;
    @Autowired
    private InStorageDetailService inStorageDetailService;
    @Autowired
    private NowStorageService nowStorageService;
    @Autowired
    private IAceCode iAceCode;


    //    @AceAuth("获取单个学生")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        InStorage inStorage = inStorageService.getById(id);
        return R.ok().put("instance", inStorage);
    }

    //    @AceAuth("获取学生列表并分页")
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam Map<String, Object> params) {
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        Integer startNum = (current - 1) * size + 1;
        Integer endNum = current * size;
        Map<String, Object> map = new HashMap<>();
        map.put("startNum", startNum);
        map.put("endNum", endNum);
        List<InStorageModel> records = inStorageService.queryInStorageList(map);
        Integer totalCount = inStorageService.totalInStorage(map);
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("records", records);
        pageMap.put("total", totalCount);
        return R.ok().put("page", pageMap);
    }

    @RequestMapping(value="searchByCode",method = RequestMethod.GET)
    public R listByCode(@RequestParam Map<String, Object> params){
        int current = Integer.parseInt(params.get("current").toString());
        int size = Integer.parseInt(params.get("size").toString());
        String search = params.get("search").toString();
        Page<InStorage> page = new Page<>(current, size);
        IPage list = inStorageService.page(page, new QueryWrapper<InStorage>()
                .and(StringUtils.isNotBlank(search), i -> i.like("room_no",search).or()
                        .like("address",search)));
        return R.ok().put("page", list);
    }

    /**
     * 查询出 仓库 的ID 和 名称（ROOM_NO + ROOM_NAME)
     */
    @RequestMapping (value="roomList",method = RequestMethod.GET)
    public R roomList() {
        List<StorageRoom> map = inStorageService.queryRoomIdAndName();
        return R.ok().put("list", map);
    }


    //    @AceAuth("获取入库单号")
    @RequestMapping(value = "getSquenceNo", method = RequestMethod.GET)
    public R squenceNo() {
        String code = iAceCode.getNextNum("znzz-szf-a", "inStorageCode");
//        System.out.println("2354354324545"+code);
        return R.ok().put("list",code);
    }




    /**
     * 通过ID查询出 仓库 的ID 和 名称（ROOM_NO + ROOM_NAME)
     */
    @RequestMapping(value = "findRoomIdAndNameById/{id}", method = RequestMethod.GET)
    public R findRoomIdAndNameById(@PathVariable("id") String id) {
        StorageRoom storageRoom = inStorageService.findRoomIdAndNameById(id);
        return R.ok().put("instance", storageRoom);
    }

    /**
     * 查出     入库单的明细
     */
    //    @AceAuth("获取存货信息")
    @GetMapping("/action/getInStoreDetailList")
    public R getInStoreDetailList(@RequestParam Map<String, Object> params) {
        String inStorageId = params.get("inStorageId").toString();
        List<InStorageDetailModel> list = inStorageService.queryInStorageDetailByInStorageId(inStorageId);
        return R.ok().put("page", list);
    }


    /**
     * 添加/修改入库单详情
     *
     * @param params
     * @return
     */
    @RequestMapping(method = RequestMethod.POST, value = "/action/addOrUpdateInStorage")
    public R save(@RequestBody Map<String, Object> params) {
//        System.out.println(params);
        Date date = new Date();
        String isInserting = params.get("isInserting").toString();
        String inStorageId = params.get("id").toString();
        String inStorageNo = params.get("inStorageNo").toString();
        String inStorageCategory = params.get("inStorageCategory").toString();
        String source = params.get("source").toString();
        String roomId = params.get("roomId").toString();
        String receiverId = params.get("receiverId").toString();
        String receiverName = params.get("receiverName").toString();

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");//注意月份是MM
        ParsePosition pos = new ParsePosition(0);
        Date receiveTime = simpleDateFormat.parse(params.get("receiveTime").toString(), pos);
        String locationNo = (String) params.get("locationNo");
        String orderNo = params.get("orderNo").toString();
        String receiveDepId = params.get("receiveDepId").toString();
        String receiveDepName = params.get("receiveDepName").toString();
//        String giverId = params.get("giverId").toString();
//        String giverName = params.get("giverName").toString();
//        String giveDepId = params.get("giveDepId").toString();
//        String giveDepName = params.get("giveDepName").toString();
        String createUserId = params.get("createUserId").toString();
        String createUserName = params.get("createUserName").toString();
        String createTime = params.get("createTime").toString();
        String remarks = (String) params.get("remarks");
//        remarks = (String) (params.get("remarks"));
        try {
            if (isInserting == "true") {
                InStorage inStorage = new InStorage();
                inStorage.setId(inStorageId);
                inStorage.setInStorageNo(inStorageNo);
                inStorage.setInStorageCategory(inStorageCategory);
                inStorage.setSource(source);
                inStorage.setRoomId(roomId);
                inStorage.setLocationNo(locationNo);
                inStorage.setOrderNo(orderNo);
                inStorage.setReceiverId(receiverId);
                inStorage.setReceiverName(receiverName);
                inStorage.setReceiveTime(receiveTime);
                inStorage.setReceiveDepId(receiveDepId);
                inStorage.setReceiveDepName(receiveDepName);
//                inStorage.setGiverId(giverId);
//                inStorage.setGiverName(giverName);
//                inStorage.setGiveDepId(giveDepId);
//                inStorage.setGiveDepName(giveDepName);
                inStorage.setCreateUserId(createUserId);
                inStorage.setCreateUserName(createUserName);
                inStorage.setCreateTime(date);
                inStorage.setRemarks(remarks);
                inStorageService.save(inStorage);
            } else if (isInserting == "false") {
                String id = params.get("id").toString();
                InStorage inStorage = new InStorage();
                inStorage.setId(id);
                inStorage.setSource(source);
                inStorage.setInStorageNo(inStorageNo);
                inStorage.setInStorageCategory(inStorageCategory);
                inStorage.setOrderNo(orderNo);
                inStorage.setLocationNo(locationNo);
//                inStorage.setGiverId(giverId);
//                inStorage.setGiverName(giverName);
//                inStorage.setGiveDepId(giveDepId);
//                inStorage.setGiveDepName(giveDepName);
                inStorage.setReceiverId(receiverId);
                inStorage.setReceiverName(receiverName);
                inStorage.setReceiveDepId(receiveDepId);
                inStorage.setReceiveDepName(receiveDepName);
                inStorage.setReceiveTime(receiveTime);
                inStorage.setUpdateUserId(receiverId);
                inStorage.setUpdateUserName(receiverName);
                inStorage.setUpdateTime(date);
                inStorage.setRemarks(remarks);
                inStorageService.updateById(inStorage);
            }
            if ((List<Map<String, Object>>) params.get("insertRecords") != null) {
                //添加
                List<InStorageRecords> stores1 = new ArrayList<>();
                List<Map<String, Object>> list1 = (List<Map<String, Object>>) params.get("insertRecords");
                for (int i = 0; i < list1.size(); i++) {
                    Map<String, Object> map = list1.get(i);
                    InStorageRecords item = new InStorageRecords();
                    item.setId((String) map.get("id"));
                    item.setBatchNo((String) map.get("batchNo"));
                    item.setInventoryId((String) map.get("inventoryId"));
                    item.setInventoryName((String) map.get("inventoryName"));
                    item.setQuantity((Integer.parseInt(map.get("quantity").toString())));
                    item.setMainUnit((String) map.get("mainUnit"));
                    item.setSupplierName((String) map.get("supplierName"));
                    item.set_XID((String) map.get("_XID"));
//                    item.setStorageCode((String) map.get("storageCode"));
                    item.setRemarks((String) map.get("remarks"));
//                    System.out.println("ssda" + item);
                    stores1.add(item);
                }
                List<InStorageDetail> insertRecords = new ArrayList<>();
                for (InStorageRecords dou : stores1) {
                    InStorageDetail inStorageDetail = new InStorageDetail();
                    inStorageDetail.setId(UUID.randomUUID().toString());
                    inStorageDetail.setBatchNo(dou.getBatchNo());
                    inStorageDetail.setInventoryId(dou.getInventoryId());
                    inStorageDetail.setOrderNo(orderNo);
                    inStorageDetail.setInstorageId(inStorageId);
                    inStorageDetail.setQuantity(dou.getQuantity());
                    inStorageDetail.setCreateUserId(createUserId);
                    inStorageDetail.setCreateUserName(createUserName);
                    inStorageDetail.setCreateTime(new Date());
//                    inStorageDetail.setStorageCode(dou.getStorageCode());
                    inStorageDetail.setRemarks(dou.getRemarks());
                    insertRecords.add(inStorageDetail);
                }
//                System.out.println("insertRecords");
//                System.out.println(insertRecords.size());
//                System.out.println("添加");
                if (insertRecords.size() > 0) {
                    inStorageDetailService.saveBatch(insertRecords);
                }
            } else if ((List<Map<String, Object>>) params.get("updateRecords") != null) {
                //修改
                List<InStorageRecords> stores2 = new ArrayList<>();
                List<Map<String, Object>> list2 = (List<Map<String, Object>>) params.get("updateRecords");
                for (int i = 0; i < list2.size(); i++) {
                    Map<String, Object> map = list2.get(i);
                    InStorageRecords item = new InStorageRecords();
                    item.setId((String) map.get("id"));
                    item.setBatchNo((String) map.get("batchNo"));
                    item.setInventoryId((String) map.get("inventoryId"));
                    item.setInventoryName((String) map.get("inventoryName"));
                    item.setQuantity((Integer.parseInt(map.get("quantity").toString())));
                    item.setMainUnit((String) map.get("mainUnit"));
                    item.setSupplierName((String) map.get("supplierName"));
                    item.set_XID((String) map.get("_XID"));
//                    item.setStorageCode((String) map.get("storageCode"));
                    item.setRemarks((String) map.get("remarks"));
                    stores2.add(item);
                }
                List<InStorageDetail> updateRecords = new ArrayList<>();
                for (InStorageRecords dou : stores2) {
                    InStorageDetail inStorageDetail = new InStorageDetail();
                    inStorageDetail.setId(dou.getId());
                    inStorageDetail.setBatchNo(dou.getBatchNo());
                    inStorageDetail.setQuantity(dou.getQuantity());
                    inStorageDetail.setOrderNo(orderNo);
                    inStorageDetail.setCreateUserId(createUserId);
                    inStorageDetail.setCreateUserName(createUserName);
                    inStorageDetail.setCreateTime(new Date());
//                    inStorageDetail.setStorageCode(dou.getStorageCode());
                    inStorageDetail.setRemarks(dou.getRemarks());
                    updateRecords.add(inStorageDetail);
                }
                System.out.println("updateRecords");
                System.out.println(updateRecords.size());
                System.out.println("修改");
                if (updateRecords.size() > 0) {
                    inStorageDetailService.updateBatchById(updateRecords);
                }
            } else if ((List<Map<String, Object>>) params.get("removeRecords") != null) {
                //删除
                List<InStorageRecords> stores3 = new ArrayList<>();
                List<Map<String, Object>> list3 = (List<Map<String, Object>>) params.get("removeRecords");
                for (int i = 0; i < list3.size(); i++) {
                    Map<String, Object> map = list3.get(i);
                    InStorageRecords item = new InStorageRecords();
                    item.setId((String) map.get("id"));
                    item.setBatchNo((String) map.get("batchNo"));
                    item.setInventoryId((String) map.get("inventoryId"));
                    item.setInventoryName((String) map.get("inventoryName"));
                    item.setQuantity((Integer.parseInt(map.get("quantity").toString())));
                    item.setMainUnit((String) map.get("mainUnit"));
                    item.setSupplierName((String) map.get("supplierName"));
                    item.set_XID((String) map.get("_XID"));
//                    item.setStorageCode((String) map.get("storageCode"));
                    item.setRemarks((String) map.get("remarks"));
                    stores3.add(item);
                }
                String ids = "";
                for (InStorageRecords dou : stores3) {
                    ids += dou.getId() + ',';
                }
//                System.out.println("removeRecord ids.length");
//                System.out.println(ids.length());
//                System.out.println("删除");
                inStorageDetailService.removeByIds(Arrays.asList(ids.split(",")));
            }
        } catch (Exception e) {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
        return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));
    }


    /**
     *
      * @param params
     * @return
     */
    @PostMapping("/inStorageDetailSubmit")
    public R inStorageDetailSubmit(@RequestBody Map<String, Object> params) {
//        System.out.println(params);
        String inStorageId = params.get("inStorageId").toString();
        String createUserId = params.get("createUserId").toString();
        String createUserName = params.get("createUserName").toString();
        String orderNo = params.get("orderNo").toString();
        QueryWrapper<InStorageDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("instorage_id", inStorageId);
        List<InStorageDetail> list = inStorageDetailService.list(queryWrapper);
        //将所有的 入库 信息 插入 中间库 现有库存  NOWSTORAGE
        List<NowStorage> nowStorageList = new ArrayList<>();
        for (InStorageDetail dou : list) {

            InStorageDetail inStorageDetail = new InStorageDetail();
            inStorageDetail.setId(dou.getId());
            inStorageDetail.setOrderNo(orderNo);
            inStorageDetail.setSubmitUserId(createUserId);
            inStorageDetail.setSubmitUserName(createUserName);
            inStorageDetail.setSubmitTime(new Date());
            inStorageDetailService.updateById(inStorageDetail);

            NowStorage nowStorage = new NowStorage();
            nowStorage.setInstorageDetailId(dou.getId());
            nowStorage.setAmountOfStock(dou.getQuantity());
            nowStorageList.add(nowStorage);
        }
        try {
            if (nowStorageList.size() > 0) {
                nowStorageService.saveBatch(nowStorageList);

                //将确定提交标识变成    “1“
                InStorage inStorage = new InStorage();
                inStorage.setId(inStorageId);
                inStorage.setEnsureFlag(1);
                inStorage.setCreateTime(new Date());
                inStorageService.updateById(inStorage);
            }
            return R.ok(InternationUtils.getInternationalMsg("SAVE_SUCCESS"));

        } catch (Exception e) {
            return R.error(InternationUtils.getInternationalMsg("SAVE_FAILED"));
        }
    }


    @RequestMapping(method = RequestMethod.DELETE)
    public R delete(@RequestBody String[] ids) {
        if (inStorageService.removeByIds(Arrays.asList(ids))) {
            return R.ok(InternationUtils.getInternationalMsg("DELETE_SUCCESS"));
        }
        return R.error(InternationUtils.getInternationalMsg("DELETE_FAILED"));
    }


}

