package com.example.demo.aps.service;

//import com.ktg.mes.cal.domain.CalPlanTeam;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.entity.CalPlanTeam;
/**
 * 计划班组Service接口
 * 
 * @author yinjinlu
 * @date 2022-06-07
 */
public interface ICalPlanTeamService extends IService<CalPlanTeam>
{
    /**
     * 查询计划班组
     * 
     * @param recordId 计划班组主键
     * @return 计划班组
     */
     CalPlanTeam selectCalPlanTeamByRecordId(Long recordId);

    /**
     * 查询计划班组列表
     * 
     * @param calPlanTeam 计划班组
     * @return 计划班组集合
     */
     List<CalPlanTeam> selectCalPlanTeamList(CalPlanTeam calPlanTeam);

     List<CalPlanTeam> selectCalPlanTeamListByPlanId(Long plandId);


//     String checkPlanTeamUnique(CalPlanTeam calPlanTeam);

    /**
     * 新增计划班组
     * 
     * @param calPlanTeam 计划班组
     * @return 结果
     */
     int insertCalPlanTeam(CalPlanTeam calPlanTeam);

    /**
     * 修改计划班组
     * 
     * @param calPlanTeam 计划班组
     * @return 结果
     */
     int updateCalPlanTeam(CalPlanTeam calPlanTeam);

    /**
     * 批量删除计划班组
     * 
     * @param recordIds 需要删除的计划班组主键集合
     * @return 结果
     */
     int deleteCalPlanTeamByRecordIds(Long[] recordIds);

    /**
     * 删除计划班组信息
     * 
     * @param recordId 计划班组主键
     * @return 结果
     */
     int deleteCalPlanTeamByRecordId(String recordId);

     int deleteByPlanId(Long plandId);
}
