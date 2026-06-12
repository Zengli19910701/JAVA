package com.example.demo.aps.service.impl;

//import com.ktg.common.utils.DateUtils;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.aps.entity.CalTeamHoliday;
import com.example.demo.aps.mapper.CalTeamHolidayMapper;
import com.example.demo.aps.service.ICalTeamHolidayService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 节假日设置Service业务层处理
 * 
 * @author yinjinlu
 * @date 2022-06-08
 */
@Service
public class CalTeamHolidayServiceImpl extends  ServiceImpl<CalTeamHolidayMapper, CalTeamHoliday> implements ICalTeamHolidayService {

    /**
     * 查询节假日设置
     * 
     * @param teamHolidayId 节假日设置主键
     * @return 节假日设置
     */

    public CalTeamHoliday selectCalTeamHolidayByHolidayId(Long teamHolidayId)
    {
        return baseMapper.selectCalTeamHolidayByHolidayId(teamHolidayId);
    };

    /**
     * 查询节假日设置列表
     * 
     * @param calTeamHoliday 节假日设置
     * @return 节假日设置
     */

    public List<CalTeamHoliday> selectCalTeamHolidayList(CalTeamHoliday calTeamHoliday)
    {
        return baseMapper.selectCalTeamHolidayList(calTeamHoliday);
    };

    /**
     * 新增节假日设置
     * 
     * @param calTeamHoliday 节假日设置
     * @return 结果
     */

    public int insertCalTeamHoliday(CalTeamHoliday calTeamHoliday)
    {
//        calTeamHoliday.setCreateTime(DateUtils.getNowDate());
        return baseMapper.insertCalTeamHoliday(calTeamHoliday);
    };

    /**
     * 修改节假日设置
     * 
     * @param calTeamHoliday 节假日设置
     * @return 结果
     */

    public int updateCalTeamHoliday(CalTeamHoliday calTeamHoliday)
    {
//        calTeamHoliday.setUpdateTime(DateUtils.getNowDate());
        return baseMapper.updateCalTeamHoliday(calTeamHoliday);
    };

    /**
     * 批量删除节假日设置
     * 
     * @param teamHolidayIds 需要删除的节假日设置主键
     * @return 结果
     */

    public int deleteCalTeamHolidayByHolidayIds(Long[] teamHolidayIds)
    {
        return baseMapper.deleteCalTeamHolidayByHolidayIds(teamHolidayIds);
    };

    /**
     * 删除节假日设置信息
     * 
     * @param teamHolidayId 节假日设置主键
     * @return 结果
     */

    public int deleteCalTeamHolidayByHolidayId(Long teamHolidayId)
    {
        return baseMapper.deleteCalTeamHolidayByHolidayId(teamHolidayId);
    };
}
