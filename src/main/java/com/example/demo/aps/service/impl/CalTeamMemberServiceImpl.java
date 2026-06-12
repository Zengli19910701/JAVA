package com.example.demo.aps.service.impl;
import com.example.demo.aps.entity.CalTeamMember;
import com.example.demo.aps.mapper.CalTeamMemberMapper;
import com.example.demo.aps.service.ICalTeamMemberService;
//import com.ktg.common.constant.UserConstants;
//import com.ktg.common.utils.DateUtils;
//import com.ktg.common.utils.StringUtils;
//import com.ktg.mes.cal.domain.CalTeamMember;
//import com.ktg.mes.cal.mapper.CalTeamMemberMapper;
//import com.ktg.mes.cal.service.ICalTeamMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;
import com.example.demo.aps.util.DateUtils;
/**
 * 班组成员Service业务层处理
 * 
 * @author yinjinlu
 * @date 2022-06-05
 */
@Service
public class CalTeamMemberServiceImpl extends ServiceImpl<CalTeamMemberMapper, CalTeamMember> implements  ICalTeamMemberService
{
//    @Autowired
//    private CalTeamMemberMapper calTeamMemberMapper;

    /**
     * 查询班组成员
     * 
     * @param memberId 班组成员主键
     * @return 班组成员
     */
    @Override
    public CalTeamMember selectCalTeamMemberByMemberId(Long memberId)
    {
        return baseMapper.selectCalTeamMemberByMemberId(memberId);
    }

    /**
     * 查询班组成员列表
     * 
     * @param calTeamMember 班组成员
     * @return 班组成员
     */
    @Override
    public List<CalTeamMember> selectCalTeamMemberList(CalTeamMember calTeamMember)
    {
        return baseMapper.selectCalTeamMemberList(calTeamMember);
    }

//    @Override
//    public String checkUserUnique(CalTeamMember calTeamMember) {
//        CalTeamMember member = CalTeamMemberMapper.checkUserUnique(calTeamMember);
//        Long memberId = calTeamMember.getMemberId()==null?-1L:calTeamMember.getMemberId();
//        if(StringUtils.isNotNull(member) && memberId !=member.getMemberId()){
//            return UserConstants.NOT_UNIQUE;
//        }
//        return UserConstants.UNIQUE;
//    }

    /**
     * 新增班组成员
     * 
     * @param calTeamMember 班组成员
     * @return 结果
     */
    @Override
    public int insertCalTeamMember(CalTeamMember calTeamMember)
    {
        calTeamMember.setCreateTime(DateUtils.getNowDate());
        return baseMapper.insertCalTeamMember(calTeamMember);
    }

    /**
     * 修改班组成员
     * 
     * @param calTeamMember 班组成员
     * @return 结果
     */
    @Override
    public int updateCalTeamMember(CalTeamMember calTeamMember)
    {
        calTeamMember.setUpdateTime(DateUtils.getNowDate());
        return baseMapper.updateCalTeamMember(calTeamMember);
    }

    /**
     * 批量删除班组成员
     * 
     * @param memberIds 需要删除的班组成员主键
     * @return 结果
     */
    @Override
    public int deleteCalTeamMemberByMemberIds(Long[] memberIds)
    {
        return baseMapper.deleteCalTeamMemberByMemberIds(memberIds);
    }

    @Override
    public int deleteByTeamId(Long teamId) {
        return baseMapper.deleteByTeamId(teamId);
    }

    /**
     * 删除班组成员信息
     * 
     * @param memberId 班组成员主键
     * @return 结果
     */
    @Override
    public int deleteCalTeamMemberByMemberId(Long memberId)
    {
        return baseMapper.deleteCalTeamMemberByMemberId(memberId);
    }
}
