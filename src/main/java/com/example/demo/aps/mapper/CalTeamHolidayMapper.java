package com.example.demo.aps.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.aps.entity.CalTeamHoliday;

import java.util.List;

/**
 * 节假日设置Mapper接口
 * 
 * @author yinjinlu
 * @date 2022-06-08
 */
public interface CalTeamHolidayMapper extends BaseMapper<CalTeamHoliday> {

    /**
     * 查询节假日设置
     * 
     * @param teamHolidayId 节假日设置主键
     * @return 节假日设置
     */
     CalTeamHoliday selectCalTeamHolidayByHolidayId(Long teamHolidayId);

    /**
     * 查询节假日设置列表
     * 
     * @param calTeamHoliday 节假日设置
     * @return 节假日设置集合
     */
    List<CalTeamHoliday> selectCalTeamHolidayList(CalTeamHoliday calTeamHoliday);

    /**
     * 新增节假日设置
     * 
     * @param calTeamHoliday 节假日设置
     * @return 结果
     */
     int insertCalTeamHoliday(CalTeamHoliday calTeamHoliday);

    /**
     * 修改节假日设置
     * 
     * @param calTeamHoliday 节假日设置
     * @return 结果
     */
     int updateCalTeamHoliday(CalTeamHoliday calTeamHoliday);

    /**
     * 删除节假日设置
     * 
     * @param teamHolidayId 节假日设置主键
     * @return 结果
     */
     int deleteCalTeamHolidayByHolidayId(Long teamHolidayId);

    /**
     * 批量删除节假日设置
     * 
     * @param teamHolidayIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCalTeamHolidayByHolidayIds(Long[] teamHolidayIds);
}
