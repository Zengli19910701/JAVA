package com.example.demo.aps.controller;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.aps.entity.ApsBasCalendar;
import com.example.demo.aps.service.IApsBasCalendarService;
import com.example.demo.basic.entity.Team;
import com.example.demo.basic.service.TeamService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/**
 * @Description: TODO
 * @author: yangkaiyue
 * @date: 2020年06月23日 17:48
 */
@RestController
@RequestMapping("/basCalendar")
@Slf4j
public class ApsBasCalendarController {
    @Autowired
    private TeamService teamService;
    @Autowired
    private IApsBasCalendarService apsBasCalendarService;

//    @GetMapping(value = "/list")
//    public Result<?> queryPageList(ApsBasCalendar apsBasCalendar,
//                                   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
//                                   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
//                                   HttpServletRequest req) {
//        QueryWrapper<ApsBasCalendar> queryWrapper = QueryGenerator.initQueryWrapper(apsBasCalendar, req.getParameterMap());
//        Page<ApsBasCalendar> page = new Page<ApsBasCalendar>(pageNo, pageSize);
//        IPage<ApsBasCalendar> pageList = apsBasCalendarService.page(page, queryWrapper);
//        return Result.ok(pageList);
//    }
    @GetMapping(value = "/listTeam")
    public List<Team> queryTeamList() {
        List<Team> list = teamService.list(new QueryWrapper<>());
        return list;
    }

    @GetMapping(value = "/listByWorkTeamNo")
    public List<ApsBasCalendar> queryPageList2(String sqp) {


        List<ApsBasCalendar> list=  apsBasCalendarService.QueryRecordByteamNo(sqp);





        return list ;
    }

        @SneakyThrows
        @PostMapping(value = "/edit")
        public void edit(@RequestBody HashMap  apsBasCalendar) {
            HashMap  apsBasCalendar2= (HashMap) apsBasCalendar.get("apsBasCalendar");
            ApsBasCalendar SS= new ApsBasCalendar();
            String id=null;

           boolean as=  apsBasCalendar2.get("id").equals("");

if(as==true) {
    id = java.util.UUID.randomUUID().toString();
}
else{

    id=apsBasCalendar2.get("id").toString();

}


            SS.setId(id);
            SS.setWorkteamNo((String) apsBasCalendar2.get("workteamNo"));
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            SS.setWorkDate( df.parse((String) apsBasCalendar2.get("workDate")));
            SS.setComments((String) apsBasCalendar2.get("comments"));
            SS.setWorkAddStatus((String) apsBasCalendar2.get("workAddStatus"));
            apsBasCalendarService.saveOrUpdate(SS);

        }


}
