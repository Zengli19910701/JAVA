package com.example.demo.aps.mapper;

//import com.ktg.mes.cal.domain.CalShift;
import com.example.demo.aps.entity.CalShift;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

/**
 * 计划班次Mapper接口
 * 
 * @author yinjinlu
 * @date 2022-06-06
 */
public interface CalShiftMapper extends BaseMapper<CalShift>
{
    /**
     * 查询计划班次
     * 
     * @param shiftId 计划班次主键
     * @return 计划班次
     */
     CalShift selectCalShiftByShiftId(String shiftId);

    /**
     * 查询计划班次列表
     * 
     * @param calShift 计划班次
     * @return 计划班次集合
     */
     List<CalShift> selectCalShiftList(CalShift calShift);




     int checkShiftCount(Long planId);

    /**
     * 新增计划班次
     * 
     * @param calShift 计划班次
     * @return 结果
     */
     int insertCalShift(CalShift calShift);

    /**
     * 修改计划班次
     * 
     * @param calShift 计划班次
     * @return 结果
     */
     int updateCalShift(CalShift calShift);

    /**
     * 删除计划班次
     * 
     * @param shiftId 计划班次主键
     * @return 结果
     */
     int deleteCalShiftByShiftId(Long shiftId);

    /**
     * 批量删除计划班次
     * 
     * @param shiftIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCalShiftByShiftIds(Long[] shiftIds);

     int deleteByPlanId(Long planId);
}
