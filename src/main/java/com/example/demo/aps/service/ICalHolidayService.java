package com.example.demo.aps.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.entity.CalHoliday;

import java.util.List;

/**
 * 节假日设置Service接口
 * 
 * @author yinjinlu
 * @date 2022-06-08
 */
public interface ICalHolidayService  extends IService<CalHoliday>
{
    /**
     * 查询节假日设置
     * 
     * @param holidayId 节假日设置主键
     * @return 节假日设置
     */
     CalHoliday selectCalHolidayByHolidayId(Long holidayId);

    /**
     * 查询节假日设置列表
     * 
     * @param calHoliday 节假日设置
     * @return 节假日设置集合
     */
     List<CalHoliday> selectCalHolidayList(CalHoliday calHoliday);

    /**
     * 新增节假日设置
     * 
     * @param calHoliday 节假日设置
     * @return 结果
     */
     int insertCalHoliday(CalHoliday calHoliday);

    /**
     * 修改节假日设置
     * 
     * @param calHoliday 节假日设置
     * @return 结果
     */
     int updateCalHoliday(CalHoliday calHoliday);

    /**
     * 批量删除节假日设置
     * 
     * @param holidayIds 需要删除的节假日设置主键集合
     * @return 结果
     */
     int deleteCalHolidayByHolidayIds(Long[] holidayIds);

    /**
     * 删除节假日设置信息
     * 
     * @param holidayId 节假日设置主键
     * @return 结果
     */
     int deleteCalHolidayByHolidayId(Long holidayId);
}
