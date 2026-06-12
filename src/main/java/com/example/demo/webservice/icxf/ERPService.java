package com.example.demo.webservice.icxf;

public interface ERPService {
    //获取ERP 领料审批
    String UpdatePickingListStatus(String vals) ;

    //获取ERP 退料审批
    String UpdateBackingListStatus(String vals) ;

    //获取ERP 计划订单投放
    String SetOrderPlan(String vals) ;

    //获取ERP 计划订单时间变更
    String UpdateOrderTime(String vals) ;

    //获取ERP 条码信息
    String BarcodeManagement(String vals) ;

    //获取ERP 物料代用关系
    String MESERPMaterSub(String vals) ;

    //获取ERP 传递BOM差异变更单
    String SetOrderPlanUpdate(String vals) ;

    //获取ERP 协作申请审批
    String SetXZSQBillAudit(String vals) ;

    //获取ERP 外协出厂审批
    String SetWXOutInfo(String vals) ;

    //获取ERP 外协回厂交接
    String SetWXInInfo(String vals) ;

    //获取ERP 领料删除
    String UpdatePickingListBack(String vals) ;

    //获取ERP 同步检验组
    String MESERPCheckGroupUpdate(String vals) ;

    //获取ERP 工号暂停、复工
    String UpdateCommesseStatus(String vals) ;

    //获取ERP 工时例外调整
    String ExTimeUpdate(String vals) ;

    //获取ERP 同步采购检验信息
    String SetCheckList(String vals) ;

    //获取ERP ERP获取MES生产订单进度信息
    String SelectProcess(String vals) ;

    //获取ERP 外协删除
    String UpdateWxListBack(String vals) ;
}
