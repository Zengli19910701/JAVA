package com.example.demo.aps.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.aps.entity.CalTeamMember;
//import com.ktg.mes.cal.domain.CalTeamMember;

import java.util.List;

/**
 * 班组成员Service接口
 * 
 * @author yinjinlu
 * @date 2022-06-05
 */
public interface ICalTeamMemberService extends IService<CalTeamMember>
{
    /**
     * 查询班组成员
     * 
     * @param memberId 班组成员主键
     * @return 班组成员
     */
     CalTeamMember selectCalTeamMemberByMemberId(Long memberId);

    /**
     * 查询班组成员列表
     * 
     * @param calTeamMember 班组成员
     * @return 班组成员集合
     */
     List<CalTeamMember> selectCalTeamMemberList(CalTeamMember calTeamMember);


//     String checkUserUnique(CalTeamMember calTeamMember);

    /**
     * 新增班组成员
     * 
     * @param calTeamMember 班组成员
     * @return 结果
     */
     int insertCalTeamMember(CalTeamMember calTeamMember);

    /**
     * 修改班组成员
     * 
     * @param calTeamMember 班组成员
     * @return 结果
     */
     int updateCalTeamMember(CalTeamMember calTeamMember);

    /**
     * 批量删除班组成员
     * 
     * @param memberIds 需要删除的班组成员主键集合
     * @return 结果
     */
     int deleteCalTeamMemberByMemberIds(Long[] memberIds);

     int deleteByTeamId(Long teamId);

    /**
     * 删除班组成员信息
     * 
     * @param memberId 班组成员主键
     * @return 结果
     */
     int deleteCalTeamMemberByMemberId(Long memberId);
}
