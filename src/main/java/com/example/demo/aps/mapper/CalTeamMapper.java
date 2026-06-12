package com.example.demo.aps.mapper;
import com.example.demo.aps.entity.CalTeam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.ktg.mes.cal.domain.CalTeam;

import java.util.List;

/**
 * 班组Mapper接口
 * 
 * @author yinjinlu
 * @date 2022-06-05
 */
public interface CalTeamMapper extends BaseMapper<CalTeam> {

    /**
     * 查询班组
     * 
     * @param teamId 班组主键
     * @return 班组
     */
     CalTeam selectCalTeamByTeamId(Long teamId);

    /**
     * 查询班组列表
     * 
     * @param calTeam 班组
     * @return 班组集合
     */
     List<CalTeam> selectCalTeamList(CalTeam calTeam);

    /**
     * 新增班组
     * 
     * @param calTeam 班组
     * @return 结果
     */
     int insertCalTeam(CalTeam calTeam);

    /**
     * 修改班组
     * 
     * @param calTeam 班组
     * @return 结果
     */
     int updateCalTeam(CalTeam calTeam);

    /**
     * 删除班组
     * 
     * @param teamId 班组主键
     * @return 结果
     */
     int deleteCalTeamByTeamId(Long teamId);

    /**
     * 批量删除班组
     * 
     * @param teamIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCalTeamByTeamIds(Long[] teamIds);
}
