package com.example.demo.inspectorjob.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class bjTaskModel {
    /**
     * 主键,任务id
     */
    @Id
    @TableId(type = IdType.UUID)
    private Integer taskId;
    private Date callFinishedTime;          //发起人完工确认时间
    private String callTimeSet;             //新发起的呼叫时间集合，用于存放多次分级响应（设备忙）的时间
    private long craneRating;               //记录对操作人员的评价
    private String descriptionSet;          //处理方案说明集合，用于存放多次分级响应（设备忙）的方案集合
    private boolean earFlag;                //是否有吊耳
    private Date newcallTime;               //新发起的时间
    private String productCategory;         //产品类别
    private String productName;             //产品名称
    private String ratingDescription;       //评价说明
    private int reponseCount;               //分级响应次数，用于存放多次分级响应（设备忙）的次数
    private String size;                    //尺寸
    private String solution;                //处理方案
    private String solutionDescription;     //处理方案说明
    private long taskRating;                //任务评价
    private String taskStatus;              //任务状态
    private String teamPerson;              //协同人员
    private boolean urgentFlag;             //是否急件
    private String weight;                  //重量
    private long userId;                    //发起人id
    private long checkGroupCheckgroupId;    //检验组id
//    private long end_position_equipment_id;
//    private long end_region_region_id;
//    private long product_classify_classify_id;
//    private long start_position_equipment_id;
//    private long start_region_region_id;
//    private long checkGroup_checkgroup_id;
//    private long endPosition_equipment_id;
//    private long endRegion_region_id;
//    private long productClassify_classify_id;
//    private long startPosition_equipment_id;
//    private long startRegion_region_id;
//    private String lot_number;
//    private Date inspect_time;
//    private long leader_id;
//    private byte[] province_flag;
//    private int suspend_number;
//    private int close_number;
    //    private Date solutionTime;                //处理方案的时间
//    private User craneLeader;                //处理方案的人（起重工班组长）
//    //若分级响应为“人员忙”，选择了新的人员，则原任务接收ID集合存放原起重工信息，新任务接收ID集合存放新起重工信息
//    private String originalReceiveIds;        //原任务接收ID集合
//    private String newReceiveIds;            //新任务接收ID集合
    //private String taskSuffix;            //任务后缀，若分级响应任务，起重工班组长处理方案为设备忙，则增加任务后缀

    private String dept;//发起部门
    private String user;//发起人
    private String regionName;//报检地点
    private String jsr;//接单人
    private String checkGroupName;//检验组
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT")
    private Date callTime;//发单时间
    private String partAmount;//零件数量
    private Date orderTime;//接单时间
    private double xysj;//响应时间
    private double ztsj;//暂停时间
    private double zjysj;//总检验时间(含暂停)
    private double jysj;//检验时间
    private Date craneFinishedTime;//完成时间
    private String receiveStatus;//任务状态
    private String projectName;//工程编号
    private String partName;//零件名称
    private String operation;//工序
    private String treatReason;//异常原因
    private Date treateTime;//异常处理时间
    private String IsTreate;//是否异常:"fyc",否;"yc",是
    private String taskDescription;//备注

    private Date receiveTime;
    private long responseDuration;//响应时长
    private long suspendDuration;//暂停时长
    private Date suspendBeginTime;//暂停开始时间
    private Date suspendEndTime;//暂停结束时间
    private long craneDuration;//起重时长

    /**
     * 发单时间日期范围
     */
    private String [] datelist;
    /**
     * 接单时间日期范围
     */
    private String [] orderTimelist;
    /**
     * 完成时间日期范围
     */
    private String [] FinishTimelist;
    /**
     * 异常处理时间日期范围
     */
    private String [] treateTimelist;
}
