package com.example.demo.aps.controller;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.example.demo.aps.model.ApsDhtModel;
import com.example.demo.aps.model.ApsScProductionOrderModel;
import com.example.demo.aps.model.WipTaskGantModel;
import com.example.demo.aps.service.IApsScProductionOrderModelService;
import com.example.demo.basic.entity.Team;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @Description: aps_ability
 * @Author: jeecg-boot
 * @Date:   2020-03-06
 * @Version: V1.0
 */
@RestController
@RequestMapping("/productionordermodel")
@Slf4j
public class ApsScProductionOrderModelController {
    @Autowired
    private IApsScProductionOrderModelService apsScProductionOrderModelService;
    /**
     */
    @GetMapping(value = "/listgant")
    public com.alibaba.fastjson.JSONObject queryGantListModel(@RequestParam Map<String, Object> params ) throws ParseException {
       int   pcStateFlag =  Integer.parseInt((String) params.get("pcStateFlag"));
        List<ApsDhtModel> List2 =apsScProductionOrderModelService.getDhtModel();

        SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        List<ApsDhtModel> List4=new ArrayList<>();
       List<String>  scbomId =new ArrayList<>();
      for(int i=0;i<List2 .size();i++)
      {

        Map<String,Object> map4=new HashMap<>();
          List2.get(i).setType("project");
         //获取bom id
          scbomId.add(List2.get(i).getId());
          List2.get(i).setText(List2.get(i).getOrderNo()+List2.get(i).getText());
          List2.get(i).setId( List2.get(i).getId()+List2.get(i).orderId);
          if(  !List2.get(i).getParent().equals("0")){
              List2.get(i).setParent( List2.get(i).getParent()+List2.get(i).getOrderId());

          }
              List2.get(i).setStart_date(formatter2.format(List2.get(i).getStartDate()));
              List2.get(i).setEnd_date(formatter2.format(List2.get(i).getEndDate()));

    }

        List<WipTaskGantModel> List3=apsScProductionOrderModelService.getRouteByBom( pcStateFlag);

        for(int j=0;j<List3 .size();j++){
            ApsDhtModel s=new ApsDhtModel();
            s.setId(List3.get(j).getId());
            s.setParent(List3.get(j).getBomNodeId()+List3.get(j).getWorkOrderId());

            s.setType("task");
            List<Map> a2 =new ArrayList<>();
            Map<String,Object> map1=new HashMap<>();
            if(pcStateFlag==0) {
                s.setStart_date(formatter2.format(List3.get(j).getPlanStartTime()));
                s.setEnd_date((formatter2.format(List3.get(j).getPlanEndTime())));
                map1.put("resource_id",List3.get(j).getTeamNo());
                map1.put("value", 100);
            }
            else{

               //根据父节点时间插入

                String parentBom=  s.getParent();
                String orderId= s.getOrderId();


                for(int i=0;i<List2.size();i++)
                {


                 if(List2.get(i).getId().equals(parentBom)&&List2.get(i).getOrderId().equals(orderId));

            if(List3.get(j).getPlanStartTime()==null) {
              s.setStart_date(List2.get(i).getStart_date());

             }
           if(List3.get(j).getPlanEndTime()==null) {
              s.setEnd_date(List2.get(i).getEnd_date());

           }
             if(List3.get(j).getPlanEndTime()!=null){

                 s.setEnd_date((formatter2.format(List3.get(j).getPlanEndTime())));

           }
             if(List3.get(j).getPlanStartTime()!=null){

                 s.setStart_date(formatter2.format(List3.get(j).getPlanStartTime()));
                    }
                    break;

                }//else





                //检查是否有mesemptyteam  字段信息没有再插进去一条 表示空组


      Boolean A=apsScProductionOrderModelService.teamEmptySelect();


           if(A==false)
          {
              Team team=new Team();
              team.setId( UUID.randomUUID().toString());
              team.setTeamNo("mesemptyteam");
              team.setHideFlag(1);
              team.setTeamName("空组");
              apsScProductionOrderModelService.insertTeamEmpty(team);

          }

if(List3.get(j).getGroupId()==null) {

    map1.put("resource_id", "mesemptyteam");
}
                if(List3.get(j).getGroupId()!=null) {

                    map1.put("resource_id", List3.get(j).getGroupId());
                }
            }
            s.setText(List3.get(j).getTaskNo()+List3.get(j).getProcessName());
            s.setOrderNo(List3.get(j).getWorkOrderNo());


            a2.add(map1);
            s.setOwner( a2);

            List4.add(s);

        }//if

        for(int j=0;j<List2 .size();j++){

            ApsDhtModel s2=new ApsDhtModel();
            s2=List2.get(j);

            List4.add(s2);

        }

        Map<String, Object> map5 = new HashMap<>();
        map5.put("data", List4);
        String json = JSON.toJSONString(map5, true);
        JSONObject object = JSON.parseObject(json);

        return object;


    }





    /**

     */
    @GetMapping(value = "/listmodel")
    public List<ApsScProductionOrderModel> queryPageListModel() {
        List<ApsScProductionOrderModel> List2 =apsScProductionOrderModelService.queryApsProducionOrder();







        return List2;
    }



////    SAController.GeneticAlgorithmController();
//    @GetMapping(value="/addDht")
//    public Result<?> addDht(@RequestParam(name = "formData")Map<String,Object> map){
////       String orderId =map.get(erpOrderId);
//
////        ApsDHT apsDHT = new ApsDHT();
////        apsDHT.setOrderid(map.erpOrderId);
//        System.out.println(map);
//        return Result.ok();
//    }


}
