package com.example.demo.aps.service;

//import com.ktg.mes.cal.domain.CalTeamshift;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.entity.CalTeamshift;
import java.util.List;

/**
 * 班组排班Service接口
 * 
 * @author yinjinlu
 * @date 2022-06-11
 */
public interface ICalTeamshiftService extends IService<CalTeamshift>
{
    /**
     * 查询班组排班
     * 
     * @param recordId 班组排班主键
     * @return 班组排班
     */
     CalTeamshift selectCalTeamshiftByRecordId(Long recordId);

    /**
     * 查询班组排班列表
     * 
     * @param calTeamshift 班组排班
     * @return 班组排班集合
     */
     List<CalTeamshift> selectCalTeamshiftList(CalTeamshift calTeamshift);

    /**
     * 新增班组排班
     * 
     * @param calTeamshift 班组排班
     * @return 结果
     */
     int insertCalTeamshift(CalTeamshift calTeamshift);

    /**
     * 修改班组排班
     * 
     * @param calTeamshift 班组排班
     * @return 结果
     */
     int updateCalTeamshift(CalTeamshift calTeamshift);

    /**
     * 批量删除班组排班
     * 
     * @param recordIds 需要删除的班组排班主键集合
     * @return 结果
     */
     int deleteCalTeamshiftByRecordIds(Long[] recordIds);

    /**
     * 删除班组排班信息
     * 
     * @param recordId 班组排班主键
     * @return 结果
     */
     int deleteCalTeamshiftByRecordId(Long recordId);


//     void genRecords(Long plandId);


}
