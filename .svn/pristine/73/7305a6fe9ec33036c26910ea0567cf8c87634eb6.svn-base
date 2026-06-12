package com.example.demo.aps.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.csicit.ace.common.utils.server.R;
import com.csicit.ace.interfaces.service.IMenu;
import com.example.demo.aps.entity.ApsManuOrder;
import com.example.demo.aps.model.ApsManuOrderModel;
import com.example.demo.aps.service.ApsManuOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.basic.entity.BasProject;
import com.example.demo.basic.service.BasProjectService;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;

@RestController
@RequestMapping("/apsManuOrder")
public class ApsManuOrderController {

    @Autowired
    private  ApsManuOrderService apsmanuOrderSvr;
    @Autowired
    private IMenu imenu;
    @Autowired
    private  BasProjectService basProjectService;
    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    //获取生产订单列表
    @RequestMapping(method = RequestMethod.GET)
    public R list(@RequestParam(value = "current", defaultValue = "1") Integer current,
                  @RequestParam(value = "size", defaultValue = "18") Integer size,
                  @RequestParam(value = "search") String search) {
        Page<ApsManuOrderModel> page = new Page<>(current, size);
        IPage<ApsManuOrderModel> pageList = apsmanuOrderSvr.getManuOrderList(page,search);
        return R.ok().put("page", pageList);
    }

    //获取单个生产订单详细信息
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public R get(@PathVariable("id") String id) {
        ApsManuOrderModel manuOrder = apsmanuOrderSvr.getManuOrderByID(id);
        return R.ok().put("instance", manuOrder);
    }

    @RequestMapping(value = "/test",method = RequestMethod.GET)
    public R list() {
        Instant s=Instant.now();
        List<ApsManuOrder> ApsManuOrderModelList=apsmanuOrderSvr.list(new QueryWrapper<ApsManuOrder>().eq("PROJECT_NAME","舵E565-1"));
        List<Map<String,Object>> Optionlists=new ArrayList<>();
        String schuduleBegin="2022-07-20";
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        for (ApsManuOrder branch : ApsManuOrderModelList) {
            Map<String,Object> Option=new HashMap<>();
            Option.put("ID",branch.getOlId());
//            Option.put("OrderDelivDate",branch.getOlDtinprv());//订单计划结束时间（订单交货期）
            Option.put("OrderDelivDate",score(schuduleBegin,branch.getOlId(),formatter.format(branch.getOlDtinprv())));//交货期归一化
            Option.put("MainPart",branch.getMainPart());//主零标识
            Option.put("Priorita",branch.getPriorita());//优先级
            Option.put("WeightPriorita",branch.getWeightPriorita());//加权优先级
            Option.put("SlackTime",0);//松弛时间
            Option.put("PrecessingTime",0);//加工时间
            Optionlists.add(Option);
        }
        //开始插入排序
        Instant s0=Instant.now();
        List<Map<String,Object>> sorted=insertionSort(Optionlists);
        Instant s1=Instant.now();
        List<Map<String,Object>> sorted2=Optionlists.stream().sorted(Comparator.comparing((Map<String,Object> i) ->(BigDecimal) i.get("OrderDelivDate"))
                .thenComparing((Map<String,Object> i) ->(int) i.get("MainPart"))
                .thenComparing((Map<String,Object> i) ->(int) i.get("Priorita"))
                .thenComparing((Map<String,Object> i) ->(int) i.get("WeightPriorita")).reversed())
                .collect(Collectors.toList());
//        List<String> OlCodice=ApsManuOrderModelList.stream().filter(ApsManuOrder->ApsManuOrder.getOlQta()<4).limit(5).sorted(comparing(ApsManuOrder::getCreateDate)).map(ApsManuOrder::getOlCodice).collect(toList());
        Instant s2=Instant.now();
        System.out.println("haoshi0:"+Duration.between(s,s0));
        System.out.println("haoshi1:"+Duration.between(s0,s1));
        System.out.println("haoshi2:"+Duration.between(s1,s2));
        return R.ok("测试");
    }
    //插入排序算法
    public static List<Map<String, Object>> insertionSort(List<Map<String, Object>> arr){
        int n=arr.size();
        for(int i=1;i<n;i++){
            Map<String, Object> current=arr.get(i);//待出入元素
           int j=i-1;//已排序序列的尾部索引
            while(j >=0 && ((BigDecimal)arr.get(j).get("OrderDelivDate")).compareTo((BigDecimal)current.get("OrderDelivDate"))>0){
                arr.set(j+1,arr.get(j));
                j--;
            }
            arr.set(j+1,current);
        }
        return arr;
    }
    //交货期归一化
    public BigDecimal score(String schuduleBegin, String OlId, String orderDeliverDate){
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        BasProject BasProject=basProjectService.getOne(new QueryWrapper<BasProject>().eq("PROJECT_NAME",apsmanuOrderSvr.getManuOrderByID(OlId).getProjectname()));
//        String ProjectDeliverDate=BasProject.getQwjfq()!=null?BasProject.getQwjfq().toString():"2024-01-01";//项目交货期
        String ProjectDeliverDate="2024-01-01";
        int projectDuration=(int) Duration.between(LocalDate.parse(schuduleBegin,formatter).atTime(LocalTime.NOON),LocalDate.parse(ProjectDeliverDate).atTime(LocalTime.NOON)).toHours();
        int orderDuration=(int)Duration.between(LocalDate.parse(schuduleBegin).atTime(LocalTime.NOON),LocalDate.parse(orderDeliverDate).atTime(LocalTime.NOON)).toHours();
        BigDecimal score= BigDecimal.valueOf(projectDuration-orderDuration).divide(BigDecimal.valueOf(projectDuration),2,RoundingMode.HALF_UP);
        return score;
    }

//    //比较两个对象
//    public int compare(Map<String, Object> Object1, Map<String, Object> Object2){
//
//    }
}
