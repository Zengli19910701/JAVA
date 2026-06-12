package com.example.demo.aps.service.impl;

//import com.ktg.common.utils.DateUtils;
import com.example.demo.aps.entity.CalHoliday;
import com.example.demo.aps.mapper.CalHolidayMapper;
import com.example.demo.aps.service.ICalHolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

/**
 * 节假日设置Service业务层处理
 * 
 * @author yinjinlu
 * @date 2022-06-08
 */
@Service
public class CalHolidayServiceImpl extends  ServiceImpl<CalHolidayMapper, CalHoliday> implements ICalHolidayService {

    /**
     * 查询节假日设置
     * 
     * @param holidayId 节假日设置主键
     * @return 节假日设置
     */

    public CalHoliday selectCalHolidayByHolidayId(Long holidayId)
    {
        return baseMapper.selectCalHolidayByHolidayId(holidayId);
    };

    /**
     * 查询节假日设置列表
     * 
     * @param calHoliday 节假日设置
     * @return 节假日设置
     */

    public List<CalHoliday> selectCalHolidayList(CalHoliday calHoliday)
    {
        return baseMapper.selectCalHolidayList(calHoliday);
    };

    /**
     * 新增节假日设置
     * 
     * @param calHoliday 节假日设置
     * @return 结果
     */

    public int insertCalHoliday(CalHoliday calHoliday)
    {
//        calHoliday.setCreateTime(DateUtils.getNowDate());
        return baseMapper.insertCalHoliday(calHoliday);
    };

    /**
     * 修改节假日设置
     * 
     * @param calHoliday 节假日设置
     * @return 结果
     */

    public int updateCalHoliday(CalHoliday calHoliday)
    {
//        calHoliday.setUpdateTime(DateUtils.getNowDate());
        return baseMapper.updateCalHoliday(calHoliday);
    };

    /**
     * 批量删除节假日设置
     * 
     * @param holidayIds 需要删除的节假日设置主键
     * @return 结果
     */

    public int deleteCalHolidayByHolidayIds(Long[] holidayIds)
    {
        return baseMapper.deleteCalHolidayByHolidayIds(holidayIds);
    };

    /**
     * 删除节假日设置信息
     * 
     * @param holidayId 节假日设置主键
     * @return 结果
     */

    public int deleteCalHolidayByHolidayId(Long holidayId)
    {
        return baseMapper.deleteCalHolidayByHolidayId(holidayId);
    };
}
