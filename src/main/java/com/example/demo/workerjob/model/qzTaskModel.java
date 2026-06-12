package com.example.demo.workerjob.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class qzTaskModel {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Integer taskId;
    private Date callFinishedTime;        //发起人完工确认时间
    private Date callTime;        //呼叫时间
    private String ratingDescription;    //评价说明
    private String taskDescription;            //任务说明
    private long taskRating;            //任务评价
    private String taskStatus;            //任务状态
    private long userId;                    //发起人id
    //    private long end_position_equipment_id;
//    private long end_region_region_id;
//    private long start_position_equipment_id;
//    private long start_region_region_id;
    private String solution;            //处理方案
    private String solutionDescription;            //处理方案说明
    private long craneRating;            //记录对操作人员的评价
    private boolean earFlag;            //是否有吊耳
    private String productCategory;        //产品类别
    private String productName;            //产品名称
    private String size;                //尺寸
    private boolean urgentFlag;            //是否急件
    private String weight;                //重量
    private String callTimeSet;             //新发起的呼叫时间集合，用于存放多次分级响应（设备忙）的时间
    private String descriptionSet;                    //处理方案说明集合，用于存放多次分级响应（设备忙）的方案集合
    private Date newcallTime;            //新发起的时间
    private int reponseCount;            //分级响应次数，用于存放多次分级响应（设备忙）的次数
    private String operation;               //工序
    private String partName;                //零件名称
    private long checkGroupCheckgroupId;    //检验组id
    //    private long product_classify_classify_id;
    //    private Date solutionTime;                //处理方案的时间
//    private User craneLeader;                //处理方案的人（起重工班组长）
//    //若分级响应为“人员忙”，选择了新的人员，则原任务接收ID集合存放原起重工信息，新任务接收ID集合存放新起重工信息
//    private String originalReceiveIds;        //原任务接收ID集合
//    private String newReceiveIds;            //新任务接收ID集合
    //private String taskSuffix;            //任务后缀，若分级响应任务，起重工班组长处理方案为设备忙，则增加任务后缀

    private String user;//发起人
    private String dept;//部门
    private String jsr;//接收人
    private Integer shiftId;//班次
    private String teamPerson;//协同人员
    private long responseDuration;//响应时长
    private long craneDuration;//起重时长
    private Date orderTime;//起重工接单时间
    private Date craneFinishedTime;//起重工完工时间

    /**
     * 日期范围
     */
    private String [] datelist;
}
