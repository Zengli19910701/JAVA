//package com.example.demo.aps.controller;
//
//
//import com.alibaba.fastjson.*;
//import com.example.demo.aps.entity.ApsDht;
//import com.example.demo.aps.service.IApsDhtService;
//import com.sa.service.Algorithm;
//import com.alibaba.fastjson.serializer.SerializerFeature;
//import com.example.demo.aps.service.IApsBasCalendarService;
//import com.example.demo.aps.service.IApsScProductionOrderModelService;
//import com.example.demo.basic.service.TeamService;
//import com.example.demo.basic.service.WorkshopService;
//import com.example.demo.device.mapper.DeviceMapper;
//import com.example.demo.device.service.DeviceService;
//import com.example.demo.technology.model.ProductionSfTreeBomModel;
//import com.example.demo.technology.model.TechnologyManagementProcessModel;
//import com.example.demo.technology.service.IBomManagementSfService;
//import com.example.demo.technology.service.ITechnologyManagementService;
//import lombok.SneakyThrows;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//
//import java.text.SimpleDateFormat;
//import java.util.*;
//
//@RestController
//@RequestMapping("/apsResource")
//@Slf4j
//public class sfInPut {
//    @Autowired
//    private IApsDhtService apsDhtService  ;
//    @Autowired
//    private WorkshopService workshopService;
//    @Autowired
//    private TeamService teamService;
//    @Autowired
//    private IApsBasCalendarService apsBasCalendarService;
//    @Autowired
//    private DeviceService deviceService;
//    @Autowired
//    private IApsScProductionOrderModelService apsScProductionOrderModelService;
//    @Autowired
//    private ITechnologyManagementService technologyManagementService;
//    @Autowired
//    private IBomManagementSfService bomManagementSfService;
//    public static List<String> arrDg = new ArrayList<>();
//    public static List<String> arrDg2 = new ArrayList<>();
//
//    @GetMapping(value = "/queryResuorceList")
//    public String queryResuorceList() {
//
//
//        List<Map<String, Object>> ls2 = teamService.SelectWorkteamList();
//
//
//
//        String json = JSON.toJSONString(ls2, true);
//
//        return json;
//
//
//    }
//
////算法拼接接口
//    @PostMapping(value = "/PJsfData")
//    public String PJsfData(@RequestBody HashMap multipleSelection) {
//
//      Object a2=     multipleSelection.get("multipleSelection");
//        List<Map<String, String>> listObjectFir = (List<Map<String, String>>) multipleSelection.get("multipleSelection");
//        List<String> ww = new ArrayList<>();//放no
//        List<String> ww2 = new ArrayList<>();//放bom
//        List<String> ww3 = new ArrayList<>();//放编号
//
//        for (Map<String, String> mapList : listObjectFir) {
//            String orderId = "";
//            String selectId = "";
//            for (Map.Entry entry : mapList.entrySet()) {
//                if (entry.getKey() == "orderid") {
//                    ww.add(entry.getValue().toString());
//                }
//                if (entry.getKey() == "idor") {
//                    ww3.add(entry.getValue().toString());
//                    orderId = entry.getValue().toString();
//
//                    deepNode2(selectId, orderId);
//                    List<String> list = arrDg;
//                    for (int i = 0; i < list.size(); i++) {
//                        ww2.add(list.get(i));
//                    }
//                }
//                if (entry.getKey() == "steps") {
//                    selectId = entry.getValue().toString();
//                }
//            }//for map
//        }
//        List<Map<String, Object>> ls5 = teamService.SelectSFCALWorkteamList();
//        Map<String, Object> map4 = new HashMap<>();
//        List<HashMap<String, Object>> lt9 = new ArrayList<>();
//        for (int i = 0; i < ww3.size(); i++) {
//            List<ProductionSfTreeBomModel> ss = bomManagementSfService.queryProductionBomTreeList(ww3.get(i));
//            HashMap<String, Object> ht = new HashMap<>();
//            ht.put("orderId", ww3.get(i));
//            ht.put("orderNO", ww.get(i));
//            ht.put("workInfo", ss);
//            lt9.add(ht);
//        }
//
//        List<TechnologyManagementProcessModel> ps2 = new ArrayList<>();
//        for (int i = 0; i < ww2.size(); i++) {
//            List<TechnologyManagementProcessModel> lo = technologyManagementService.selectTec(ww2.get(i));
//            int a = lo.size();
//            if (a != 0) {
//                for (int w = 0; w < a; w++) {
//                    ps2.add(lo.get(w));
//                }
//            }
//
//        }
//        List<HashMap<String, Object>> lt2 = new ArrayList<>();
//        for (int P = 0; P < ps2.size(); P++) {
//            HashMap<String, Object> map6 = new HashMap<>();
//            map6.put("id", ps2.get(P).getId());
//            map6.put("processId", ps2.get(P).getProcessId());
//            map6.put("processNo",ps2.get(P).getSequence());
//            map6.put("processName", ps2.get(P).getProcessName());
//            map6.put("ratedHour", Integer.parseInt(ps2.get(P).getRatedHour()));
//            map6.put("processCategory",1);
//            map6.put("selfMadeId", ps2.get(P).getSelfmadeId());
//            lt2.add(map6);
//        }
//
//        List<Map<String, Object>> ls6 = new ArrayList<>();
//        List<HashMap<String, String>> lt = new ArrayList<>();
//        List<String> LK3 = new ArrayList<>();
////日期
//        for (int y = 0; y < ww.size(); y++) {
//
////    根据订单id获取开始和戒指日期
//            String orderid = ww.get(y);
//            List<String> LK = new ArrayList<>();
//            List<String> LK2 = new ArrayList<>();
//            lt = apsScProductionOrderModelService.getOrderDate(orderid);
//            for (Map<String, String> mapList : lt) {
//                for (Map.Entry entry : mapList.entrySet()) {
////                System.out.println( entry.getKey()  + "  " +entry.getValue());
//
//                    Object OB = null;
//                    if (entry.getKey().equals("STARTTIME")) {
//                        OB = entry.getValue();
//                        LK = getVocation(Integer.parseInt(entry.getValue().toString()));
//
//                        for (int i = 0; i < LK2.size(); i++) {
//
//                            LK3.add(LK.get(i));
//
//
//                        }
//
//                    }
//
//                    if (entry.getKey().equals("ENDTIME") && !entry.getValue().equals(OB)) {
//
//                        LK2 = getVocation(Integer.parseInt(entry.getValue().toString()));
//
//                        for (int i = 0; i < LK2.size(); i++) {
//
//                            LK3.add(LK2.get(i));
//
//
//                        }
//
//
//                    }
//                    //if
//
//
//                }//for entry
//
//            } // for
//
//
//        }// for  ww.size
//
//        for (Map<String, Object> mapList : ls5) {
//            List<String> ll = new ArrayList<>();
//            List<String> ll2 = new ArrayList<>();
//            List<String> ll3 = new ArrayList<>();
//            List<String> ls7 = new ArrayList<>();
//            //周六周日放假全年数组
//            ls7 = LK3;
//            Iterator it = ls7.iterator();
//            ;
//            Map<String, Object> map5 = new HashMap<>();
//            for (Map.Entry entry : mapList.entrySet()) {
//                Object a = new Object();
//                if (entry.getKey().equals("WORKTEAMID")) {
//                    a = entry.getValue();
//                    map5.put("workteamId", a);
//                }
//                //假期上班数组
//                ll = apsBasCalendarService.QueryWeekDayCalShowList((String) a);
//                ll2 = apsBasCalendarService.QueryVocationCalShowList((String) a);
//                //加上法定假期放假的时间
//                for (int j = 0; j < ll2.size(); j++) {
//                    ll3.add(ll2.get(j));
//                }
//
////减去周六周日加班时间
//                for (int i = 0; i < LK3.size(); i++) {
//                    int n = 0;
//                    for (int j = 0; j < ll.size(); j++) {
//                        if (LK3.get(i).equals(ll.get(j))) {
//                            n++;
//                        }
//                    }
//
//
//                    if (n == 0) {
//                        ll3.add(LK3.get(i));
//                    }
//                }//for
//
//
//                map5.put("vacation", ll3);
//                ls6.add(map5);
//
//            }
//
//
//        }
//
//
//
//        map4.put("workData", ls6);
//
//        map4.put("process", lt2);
//
//        map4.put("order", lt9);
//
//
//        List<Map<String, Object>> ls2 = deviceService.SelectSFEquipmentList();
//
//        map4.put("workEquipment", ls2);
//        List<Map<String, Object>> ls22 =workshopService.SelectRealWorkShopList();
//
//        List<Map<String, Object>> ls33=teamService.selectSFWorkteamListDetaill();
//        map4.put("workTeam", ls33);
//        map4.put("workshop", ls22);
//        String json = JSON.toJSONString(map4,
//
//                SerializerFeature.WriteMapNullValue);
//
//        json = json.replace("length", "Length");
//        json = json.replace("width", "Width");
//        json = json.replace("height", "Height");
//
//        return json;
//
//    }
//    public List<String> getVocation(int year) {
//
//        List<String> dateList = new ArrayList<String>();
//        SimpleDateFormat simdf = new SimpleDateFormat("dd-MM-yyyy");
//        Calendar calendar = new GregorianCalendar(year, 0, 1);
//        int i = 1;
//        while (calendar.get(Calendar.YEAR) < year + 1) {
//            calendar.set(Calendar.WEEK_OF_YEAR, i++);
//            calendar.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
//            if (calendar.get(Calendar.YEAR) == year) {
//                dateList.add(simdf.format(calendar.getTime()));
//            }
//            calendar.set(Calendar.DAY_OF_WEEK, Calendar.SATURDAY);
//            if (calendar.get(Calendar.YEAR) == year) {
//                dateList.add(simdf.format(calendar.getTime()));
//            }
//        }
//
//
//        System.out.println(dateList.size());
//        return dateList;
//    }
//
//
//
//    public void deepNode2(String bomId, String orderId) {
//
//        arrDg.add(bomId);
//        if (bomManagementSfService.queryBomChildrenExistByBoomIdandOrder(bomId, orderId)) {
//            ;
//            List<String> arr2 = bomManagementSfService.queryBomChildren(bomId, orderId);
//            for (int i = 0; i < arr2.size(); i++) {
//                deepNode2(arr2.get(i), orderId);
//
//            }
//        }
//    }
//
//    @GetMapping(value = "/TEST")
//    public List<TechnologyManagementProcessModel> TEST() {
//
//        List<TechnologyManagementProcessModel> lo = technologyManagementService.selectTec("3ffd65f3-baf7-4039-814a-9a92530321a4");
////        List<ProductionSfTreeBomModel> ss = bomManagementSfService.queryProductionBomTreeList("1231231");
//
//        return lo ;
//
//    }
//
//
//
////船体试图使用接口
//    @SneakyThrows
//    @PostMapping(value = "/SelectShipViewData")
//    public com.alibaba.fastjson.JSONObject SelectShipViewData(@RequestBody HashMap dataResource) {
//     Map<String, String> listObjectFir = (Map<String, String>) dataResource.get("dataResource");
//        String sf =listObjectFir.get("SFFLAG").toString();
//       Object sf3 =listObjectFir.get("DATA");
//      String sf2=  JSON.toJSONString(sf3, true);;
//
//        String data = "";
//        switch (sf) {
//            case "1":
//                //语句
//                System.out.println("最少等待时间");
//                data = Algorithm.RunMakeSpan(sf2);
//                break; //可选
//            case "2":
//                System.out.println("最少超期时间");
//                data = Algorithm.RunOutTime(sf2);
//                break; //可选
//            //你可以有任意数量的case语句
//            case "3":
//                System.out.println("优先级优先");
//                data = Algorithm.RunPriority(sf2);
//                break; //可选
//
//        }
//
//        int i = 0;
//        List<Map<String, Object>> map2 = (List<Map<String, Object>>) JSONArray.parse(data);
//
//        for (Map<String, Object> mapList : map2) {
//            List<Map<String, Object>> map3 = new ArrayList<>();
//            Object ob = new Object();
//            Object ob2 = new Object();
//            Object ob3 = new Object();
//            Boolean sb = false;
//            Boolean parentflag = false;
//            Boolean p = false;
//            String id = "";
//            String bomID = "";
//            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
//            for (Map.Entry entry : mapList.entrySet()) {
//
//                if (entry.getKey().equals("end_date") && entry.getValue().equals("null")) {
//                    entry.setValue("");
//                }
//                if (entry.getKey().equals("bomId")) {
//
//                    bomID = (String) entry.getValue();
////           if (  bomManagementService.queryBomChildrenExistByBoomId(id)){
////
////               p = true;
////
////           }
//
//                }
//                if (entry.getKey().equals("id")) {
//
//                    if (bomID.equals(entry.getValue())) {
//
//                        p = true;
//                    }
//                }
//
//                if (entry.getKey().equals("parent") && entry.getValue().equals("0")) {
//                    parentflag = true;
//
//                }
//                if (entry.getKey().equals("end_date") && entry.getValue().equals("null")) {
//                    entry.setValue("");
//
//                }
//                if (entry.getKey().equals("end_date") && !entry.getValue().equals("")) {
//                    String s = (String) entry.getValue();
//                    entry.setValue(formatter2.format(formatter.parse(s)));
//                }
//
//                if (entry.getKey().equals("start_date") && entry.getValue().equals("null")) {
//                    entry.setValue("");
//
//                }
//                if (entry.getKey().equals("start_date") && !entry.getValue().equals("")) {
//                    String s2 = (String) entry.getValue();
//                    entry.setValue(formatter2.format(formatter.parse(s2)));
//                }
//                if (entry.getKey().equals("workteamId") && entry.getValue() != "") {
//                    Map<String, Object> map4 = new HashMap<>();
//                    map4.put("resource_id", entry.getValue());
//                    map3.add(map4);
//                    sb = true;
//                }
//                if (entry.getKey().equals("workequipmentId") && entry.getValue() != "" && sb == false) {
//                    Map<String, Object> map4 = new HashMap<>();
//                    map4.put("resource_id", entry.getValue());
//                    map3.add(map4);
//                }
//                if (entry.getKey().equals("orderNo")) {
//                    ob3 = entry.getValue().toString();
//                }
//
//                if (entry.getKey().equals("processName")) {
//                    ob = ob3 + entry.getValue().toString();
//                }
//                if (entry.getKey().equals("name")) {
//                    ob2 = entry.getValue();
//
//                }
//
//            }
//            if (p == true) {
//                if (parentflag == true) {
//                    map2.get(i).put("type", "project");
//                }
//                map2.get(i).put("text", ob2);
//                Map<String, Object> map4 = new HashMap<>();
//                if (map3.size() != 0) {
//                    map3.remove(0);
//                    map4.put("resource_id", "1298809895215648770");
//                    map3.add(map4);
//                }
//            } else {
//                map2.get(i).put("text", ob);
//            }
//            map2.get(i).put("owner", map3);
//            i++;
//        }
//        Map<String, Object> map5 = new HashMap<>();
//        map5.put("data", map2);
//        String json = JSON.toJSONString(map5, true);
//        System.out.println(json);
//        JSONObject object = JSON.parseObject(json);
//        return object;
//
//    }
//
//    //保存展示
//    @GetMapping(value = "/SaveShowList")
//    public com.alibaba.fastjson.JSONObject SaveShowList() {
//        List<HashMap<String, Object>> map2 = apsDhtService.SaveShowList();
//        int i = 0;
//
//
//        List<Map<String, Object>> map9 = new ArrayList<>();
//
//        for (Map<String, Object> mapList : map2) {
//            List<Map<String, Object>> map3 = new ArrayList<>();
//            Boolean sb = false;
//            Boolean type = false;
//            Boolean flag = false;
//            Object o = new Object();
//
//            Boolean k = false;
//            Boolean Real = false;
//            if (mapList.get("parent")==null) {
//
//                type = true;
//            }
//            if (mapList.get("WORKTEAMID")==null) {
//
//                sb  = true;
//            }
//
//            for (Map.Entry entry : mapList.entrySet()) {
//
//
//
//                if (entry.getKey().equals("WORKEQUIPMENTID") && sb == true && type == false) {
//                    Map<String, Object> map4 = new HashMap<>();
//                    map4.put("resource_id", entry.getValue());
//                    map3.add(map4);
//                }
//
//
//
//                if (type == true && k == false) {
//                    Map<String, Object> map4 = new HashMap<>();
//                    map4.put("resource_id", "1298809895215648770");
//                    map3.add(map4);
//                    k = true;
//                }
//                if (entry.getKey().equals("WORKTEAMID") && sb == false) {
//                    Map<String, Object> map4 = new HashMap<>();
//                    map4.put("resource_id", entry.getValue());
//                    map4.put("value", 100);
//                    map3.add(map4);
//                }
//
//
//
//                if (entry.getKey().equals("name")) {
//
//                    o = entry.getValue();
//                }
//
//                if (entry.getKey().equals("text") && type == true) {
//
//                    entry.setValue(o);
//                }
//
//
//            }
//
//
//            if (type == true) {
//
//                map2.get(i).put("type", "project");
////                map2.get(i).set("type", "project");
//
//            }
////
////            if (flag == true) {
////
//////                map2.get(i).put("color", "red");
//////                map2.get(i).set("type", "project");
////
////            } else if (type == false) {
////
//////                map2.get(i).put("type", "task");
////
////            }
//
//            map2.get(i).put("owner", map3);
//            i++;
//
//        }
//
//        Map<String, Object> map5 = new HashMap<>();
//
//
//
//
//        map5.put("data", map2);
//
//        String json = JSON.toJSONString(map5, true);
//        System.out.println(json);
//        return JSON.parseObject(json);
//
//
//
//    }
//
//
//    @SneakyThrows
//    @PostMapping(value = "/InsertShipJson")
//    public void InsertShipJson( @RequestBody HashMap objData) {
//
//
//        Map<String,Object> listObjectFir = (Map<String, Object>) objData.get("objData");
//        List<Map<String, Object>> obj3 = (List<Map<String, Object>>)  listObjectFir.get("data");
//        Map<String, Object> sfsave3 = (Map<String, Object>) listObjectFir.get("objUp");
//        Map<String,Object>  obj4 = (Map<String, Object>)sfsave3.get("0");
//
//        List<Map<String, Object>> sfsave2=  (List<Map<String, Object>>) obj4.get("data");
//        int b = 2;
//        for (Map<String, Object> entry : sfsave2) {
//            Map<String, Object> sfsave = (Map<String, Object>) entry;
//            Boolean flag = false;
//            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");
//            SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//            String workteamId = (String) sfsave.get("workteamId");
//            String workequipmentId = (String) sfsave.get("workequipmentId");
//            String workshopId = (String) sfsave.get("workshopId");
//            String orderid = (String) sfsave.get("orderNo");
//            String startDate = (String) sfsave.get("start_date");
//            String endDate = (String) sfsave.get("end_date");
//            String processname = (String) sfsave.get("text");
//            String duration = sfsave.get("duration").toString();
////                String idflag = (String) sfsave.get("idflag");
//            String name = (String) sfsave.get("name");
//            String boomId = (String) sfsave.get("id");
////            String type = (String) sfsave.get("type");
////              String ts=         sfsave.get("parent").toString();
////
////
////            System.out.println("ts");
//            String parent = "";
//            if (sfsave.containsKey("parent")) {
//                parent = sfsave.get("parent").toString();
//            }
//
//
//            if (workequipmentId.equals("null") && workteamId.equals("null") && !parent.equals("0")) {
//
//                flag = true;
//
//            }
//
//
//            if (parent.equals("0")) {
//                parent = null;
//
//            } else {
//                if (flag == false) {
//                    name = null;
//                }
//                if (!sfsave.containsKey("type") && flag == false) {
//                    boomId = UUID.randomUUID().toString();
//                }
//
//
//            }
//
//
//            ApsDht as = new ApsDht();
//
//            as.setWorkshopid(workshopId);
//            as.setWorkteamid(workteamId);
//            if (flag == true) {
//
//                as.setWorkteamid("1298809895215648770");
//
//            }
//            as.setWorkequipmentid(workequipmentId);
//            if (!startDate.equals("")) {
//                as.setStartDate(formatter.parse(formatter.format(formatter2.parse(startDate))));
//            } else {
//
//                as.setStartDate(null);
//            }
//            if (!endDate.equals("")) {
//                as.setEndDate(formatter.parse(formatter.format(formatter2.parse(endDate))));
//            } else {
//
//                as.setEndDate(null);
//
//            }
//            if (parent != null) {
//                as.setOrderid(orderid);
//                if ((processname != null)) {
//                    as.setProcessname(processname.replaceAll(orderid, ""));
//                }
//                as.setDuration(duration);
//                as.setName(name);
//                as.setBomid(boomId);
//                as.setStates("0");
//                as.setParent(parent);
////           as.setPAICCOMENT("0");
//                int a = 0;
//                apsDhtService.InsertShipJson(as);
//            }
//
//        }
//
//    }
//
//
//
//
//
//    //实际生产反馈保存界面
//    @SneakyThrows
//    @PostMapping(value = "/saveJson2")
//    public void saveJson2(@RequestBody String obj) {
//
//
//        Map map = (Map) JSON.parse(obj);
//        Map<String, Object> sfsave1 = (Map<String, Object>) map.get("objData");
//        Map<String, Object> sfsave = (Map<String, Object>) sfsave1.get("objUp");
//
//        for (Map.Entry<String, Object> entry : sfsave.entrySet()) {
//            Map<String, Object> obj2 = (Map<String, Object>) entry.getValue();
//
//            Boolean ISWorkTeamid = false;
//            List<Map<String, Object>> obj3 = (List<Map<String, Object>>) obj2.get("owner");
//
//            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");
//            SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//            String start_date = (String) obj2.get("start_date");
//            String end_date = (String) obj2.get("end_date");
//
//            String id = (String) obj2.get("id");
//
//            HashMap<String, Object> map4 = new HashMap<>();
//            map4.put("id", id );
//            map4.put("group_id", obj3.get(0).get("resource_id"));
//            map4.put("start_date", formatter.format(formatter2.parse(start_date)));
//            map4.put("end_date", formatter.format(formatter2.parse(end_date)));
//
//
//
//            apsDhtService.updateWipPlan(map4);
//
//
//        }
//
//    }
//
////
////    @GetMapping(value = "/queryEquipmentResuorceList")
////    public String queryEquipmentResuorceList() {
////
////
////        List<Map<String, Object>> ls = deviceService.SelectEquipmentList();
////
////
////        List<Map<String, Object>> ls3 = new ArrayList<>();
////
////
////        for (Map<String, Object> WS2 : ls) {
////            Map<String, Object> map4 = new HashMap<>();
////            for (Map.Entry entry : WS2.entrySet()) {
////                if (entry.getKey().equals("WORKEQUIPMENT_NAME")) {
//////                    map4.put("label", entry.getValue());
//////                    map4.put("parent",null);
////                }
////
////                if (entry.getKey().equals("ID")) {
////                    map4.put("key", entry.getValue());
////
////                }
////
////
////            }
////            ls3.add(map4);
////        }
////
////
////        String json = JSON.toJSONString(ls3, true);
////
////        return json;
////
////
////
////
////
////
////    }
////
////
////    //banzu
////    @PostMapping(value = "/queryClassResuorceList2")
////    public com.alibaba.fastjson.JSONObject queryClassResuorceList2(@RequestBody HashMap dataResource) {
////        Map<String, String> listObjectFir = (Map<String, String>) dataResource.get("dataResource");
////        String sf =listObjectFir.get("SFFLAG").toString();
////        Object sf3 =listObjectFir.get("DATA");
////        String sf2=  JSON.toJSONString(sf3, true);;
////
////
////
////        String data = "";
////        switch (sf) {
////            case "1":
////                //语句
////                System.out.println("最少等待时间");
////                data = Algorithm.RunMakeSpan(sf2);
////                break; //可选
////            case "2":
////                System.out.println("最少超期时间");
////                data = Algorithm.RunOutTime(sf2);
////                break; //可选
////            //你可以有任意数量的case语句
////            case "3":
////                System.out.println("优先级优先");
////                data = Algorithm.RunPriority(sf2);
////                break; //可选
////
////        }
////
////
////        List<Map<String, Object>> map2 = (List<Map<String, Object>>) JSONArray.parse(data);
////        int i = 0;
////
////        for (Map<String, Object> mapList : map2) {
////            List<Map<String, Object>> map3 = new ArrayList<>();
////            Object ob = new Object();
////            Object ob2 = new Object();
////            Boolean sb = false;
////            for (Map.Entry entry : mapList.entrySet()) {
////
////
////                if (entry.getKey().equals("processName")) {
////                    ob = entry.getValue();
////
////                }
////
////
////                if (entry.getKey().equals("workteamId")) {
////                    ob2 = entry.getValue();
////
////                }
////
////
////            }
////            map2.get(i).put("text", ob);
////            map2.get(i).put("section_id", ob2);
////            i++;
////
////        }
////
////
////
////
////        Map<String, Object> map5 = new HashMap<>();
////        map5.put("data", map2);
////
////        String json = JSON.toJSONString(map5, true);
////        System.out.println(json);
////        return JSON.parseObject(json);
////
////
////    }
////
////
////    //shebei
////    @PostMapping(value = "/queryEquipmentResuorceList2")
////    public com.alibaba.fastjson.JSONObject queryEquipmentResuorceList2(@RequestBody HashMap dataResource) {
////        Map<String, String> listObjectFir = (Map<String, String>) dataResource.get("dataResource");
////        String sf =listObjectFir.get("SFFLAG").toString();
////        Object sf3 =listObjectFir.get("DATA");
////        String sf2=  JSON.toJSONString(sf3, true);;
////
////
////
////
////        String data = "";
////        switch (sf) {
////            case "1":
////                //语句
////                System.out.println("最少等待时间");
////                data = Algorithm.RunMakeSpan(sf2);
////                break; //可选
////            case "2":
////                System.out.println("最少超期时间");
////                data = Algorithm.RunOutTime(sf2);
////                break; //可选
////            //你可以有任意数量的case语句
////            case "3":
////                System.out.println("优先级优先");
////                data = Algorithm.RunPriority(sf2);
////                break; //可选
////
////        }
////
////
////        List<Map<String, Object>> map2 = (List<Map<String, Object>>) JSONArray.parse(data);
////        int i = 0;
////
////        for (Map<String, Object> mapList : map2) {
////            List<Map<String, Object>> map3 = new ArrayList<>();
////            Object ob = new Object();
////            Object ob2 = new Object();
////            Boolean sb = false;
////            for (Map.Entry entry : mapList.entrySet()) {
////
////
////                if (entry.getKey().equals("processName")) {
////                    ob = entry.getValue();
////
////                }
////
////
////                if (entry.getKey().equals("workequipmentId")) {
////                    ob2 = entry.getValue();
////
////                }
////
////
////            }
////            map2.get(i).put("text", ob);
////            map2.get(i).put("section_id", ob2);
////            i++;
////
////        }
////
////
////
////
////        Map<String, Object> map5 = new HashMap<>();
////        map5.put("data", map2);
////
////        String json = JSON.toJSONString(map5, true);
////        System.out.println(json);
////        return JSON.parseObject(json);
////
////
////    }
//
//    //banzu
//    @GetMapping(value = "/queryClassResuorceList")
//    public String queryClassResuorceList() {
//
//
//        List<Map<String, Object>> ls = teamService.SelectWorkteamList();
//
//
//        List<Map<String, Object>> ls3 = new ArrayList<>();
//
//
//        for (Map<String, Object> WS2 : ls) {
//            Map<String, Object> map4 = new HashMap<>();
//            for (Map.Entry entry : WS2.entrySet()) {
//                if (entry.getKey().equals("WORKTEAM_NAME")) {
//                    map4.put("label", entry.getValue());
////                    map4.put("parent",null);
//                }
//
//                if (entry.getKey().equals("ID")) {
//                    map4.put("key", entry.getValue());
//
//                }
//
//
//            }
//            ls3.add(map4);
//        }
//
//
//        String json = JSON.toJSONString(ls3, true);
//
//        return json;
//
//
//
//    }
//
//
//
//}
//
//
