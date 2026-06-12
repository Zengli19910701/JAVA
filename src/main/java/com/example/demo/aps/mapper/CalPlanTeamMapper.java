package com.example.demo.aps.mapper;
import com.example.demo.aps.entity.CalPlanTeam;
//import com.ktg.mes.cal.domain.CalPlanTeam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

/**
 * 计划班组Mapper接口
 * 
 * @author yinjinlu
 * @date 2022-06-07
 */
public interface CalPlanTeamMapper extends BaseMapper<CalPlanTeam>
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

     CalPlanTeam checkPlanTeamUnique(CalPlanTeam calPlanTeam);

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
     * 删除计划班组
     * 
     * @param recordId 计划班组主键
     * @return 结果
     */
     int deleteCalPlanTeamByRecordId(String recordId);

    /**
     * 批量删除计划班组
     * 
     * @param recordIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCalPlanTeamByRecordIds(Long[] recordIds);

     int deleteByPlanId(Long planId);
}
