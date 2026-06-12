package com.example.demo.webservice.icxf.icxfimpl;

import cn.hutool.extra.pinyin.PinyinUtil;
import com.csicit.ace.interfaces.service.ISecurity;
import com.example.demo.basic.service.BasDOORService;
import com.example.demo.basic.service.BasMDMService;
import com.example.demo.webservice.config.AutoPublishWS;
import com.example.demo.webservice.icxf.DOORService;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.Iterator;
import java.util.UUID;

@WebService
@Service
@AutoPublishWS(publishPath = "GetDOORBaseInfos")
@Slf4j
public class DOORServiceImpl implements DOORService {

    @Autowired
    public ISecurity iSecurity;

    @Autowired
    private BasDOORService basDOORService;

    @Autowired
    private BasMDMService basMDMService;


    //获取门户 组织信息
    @Override
    public String setDeptsInfo(@WebParam(name = "dept",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String dept)
            throws Exception {
        String rus = errorXML("1", "未解析");
        try
        {
            dept ="<?xml version=\"1.0\" encoding=\"utf-8\"?> "+dept;
            //log.info("xmldept:"+dept);
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(dept);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            Iterator it = rootElment.elementIterator("ORG");
            while(it.hasNext())
            {
                count++;
                Element element = (Element)it.next();

                //获取<ACCOUNT>节点下的父节点ID
                Element parentdeptcode = element.element("PARENTDEPTCODE");
                //获取<ACCOUNT>节点下的父节点名称
                Element parentdeptname = element.element("PARENTDEPTNAME");
                //获取<ACCOUNT>节点下的部门状态
                Element deptstatus = element.element("DEPTSTATUS");
                //获取<ACCOUNT>节点下的部门名称
                Element deptname = element.element("DEPTNAME");
                //获取<ACCOUNT>节点下的部门ID
                Element deptcode = element.element("DEPTCODE");

                //上级部门编码
                String parentcode = parentdeptcode.getTextTrim();
                //上级部门主键
                String parentId = "0";
                if (parentcode != null && iSecurity.getDeptByCode(parentcode) != null){
                    parentId = iSecurity.getDeptByCode(parentcode).getId();
                }
                //部门名称
                String name = deptname.getTextTrim();
                //部门编码
                String code = deptcode.getTextTrim();
                if (code == null){
                    throw new Exception("部门编码为空，数据异常");
                }
                //状态（是否删除）
                int status = 0;
                if(deptstatus.getTextTrim().equals("0")){
                    status = 1;
                }

                //所属集团主键
                String groupId = "ffae76a27c1d4567881cc54b3a428767";
                //版本主键(得到32位的uuid)
                String versionId = UUID.randomUUID().toString().replace("-","").toLowerCase();
                //所属组织主键
                String organzationId = "d4e41c5720e34a0e9ba2a7be9a5e1636";
                //创建用户id
                String createUser = "93f472b1eee040aeb88fac4b61a8525d";
                //排序号
                String sortIndex = deptcode.getTextTrim();
                //排序路径
                String sortPath = deptcode.getTextTrim();

                //主键(得到32位的uuid)
                String id = UUID.randomUUID().toString().replace("-","").toLowerCase();
                if (iSecurity.getDeptByCode(code) == null){
                    //添加 部门信息_版本 表信息
                    basDOORService.insertDepartV(versionId,parentId,groupId,organzationId,name,code,createUser,sortIndex);
                    //添加 部门信息 表信息
                    basDOORService.insertDepart(id,status,parentId,groupId,versionId,organzationId,name,code,createUser,sortIndex,sortPath);
                }else {
                    id = iSecurity.getDeptByCode(code).getId();
                    //根据部门编码进行更新
                    //更新 部门信息_版本 表信息
                    basDOORService.updateDepartV(id,parentId);
                    //更新 部门信息 表信息
                    basDOORService.updateDepart(id,name,parentId,status);
                }
            }
            log.info("传输成功"+count+"条数据");
            rus = errorXML("0", "成功");
        }catch (DocumentException e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }

        return rus;
    }

    //获取门户 用户信息
    @Override
    public String setUserInfo(@WebParam(name = "user",targetNamespace = "http://icxfimpl.icxf.webservice.demo.example.com/")String user)
            throws Exception {
        log.info(user);
        String rus = errorXML("1", "未解析");
        try
        {
            user ="<?xml version=\"1.0\" encoding=\"utf-8\"?> "+user;
            //将给定的String文本解析为XML文档并返回新创建的document
            org.dom4j.Document document = DocumentHelper.parseText(user);
            //获取根节点，即<ROOT></ROOT>间的值
            Element rootElment = document.getRootElement();
            int count=0;

            Iterator it = rootElment.elementIterator("ACCOUNT");
            while(it.hasNext())
            {
                count++;
                Element element = (Element)it.next();

                //获取<ACCOUNT>节点下的密码
                String password = element.element("USERPASSWORD").getTextTrim();
                //获取<ACCOUNT>节点下的手机号
                String mobile = element.element("MOBILE").getTextTrim();
                //获取<ACCOUNT>节点下的性别
                String usergender = element.element("GENDER").getTextTrim();
                //获取<ACCOUNT>节点下的用户账号
                String useraccount = element.element("USERACCOUNT").getTextTrim();
                //获取<ACCOUNT>节点下的部门ID
                String deptcode = element.element("DEPTCODE").getTextTrim();
                //获取<ACCOUNT>节点下的用户状态
                String userstatus = element.element("USERSTATUS").getTextTrim();
                //获取<ACCOUNT>节点下的部门名称
                String deptname = element.element("DEPTNAME").getTextTrim();
                //获取<ACCOUNT>节点下的用户名称
                String username = element.element("USERNAME").getTextTrim();

                //人员档案主键
                String personDocId;
                if(basDOORService.queryPersonDocId(useraccount) == null){
                    throw new DocumentException("人员不存在，请重新同步人员信息");
                }else {
                    personDocId = basDOORService.queryPersonDocId(useraccount);
                }
                //性别
                int gender = 0;
                if (usergender.equals("女")){
                    gender = 1;
                }
                //部门id
                String deptid;
                if (basDOORService.queryDeptidBycode(deptcode) == null){
                    throw new DocumentException("部门不存在，请重新同步部门信息");
                }else {
                    deptid = basDOORService.queryDeptidBycode(deptcode);
                }

                //拼音
                String pinYin = PinyinUtil.getPinyin(username,"");
                //创建用户id
                String createUser  = "93f472b1eee040aeb88fac4b61a8525d";
                //所属集团主键
                String groupId = "ffae76a27c1d4567881cc54b3a428767";
                //所属组织主键
                String organzationId = "d4e41c5720e34a0e9ba2a7be9a5e1636";
//                String logs = "===id:"+id+",useraccount:"+useraccount+",username:"+username+",mobile:"+mobile
//                +",personDocId:"+personDocId+",pinYin:"+pinYin+",createUser:"+createUser+",organzationId:"+organzationId
//                +",groupId:"+groupId;
//                log.info(logs);
                if(basDOORService.queryUseridBycode(useraccount) == null){
                    //主键(得到32位的uuid)
                    String id = UUID.randomUUID().toString().replace("-","").toLowerCase();
                    //新增
                    basDOORService.insertUser(id,useraccount,username,mobile,userstatus,password,personDocId,pinYin,createUser,organzationId,groupId);
                }else {
                    //更新
                    basDOORService.updateUser(useraccount,username,mobile,password,userstatus);
                }
                // 人员信息
                basDOORService.updatePerson(personDocId,username,useraccount,mobile,gender,pinYin);
                //更新人员职务岗位关联的用户信息
                basDOORService.updateJob(personDocId,deptid,useraccount);
            }
            log.info("传输成功"+count+"条数据");
            rus = errorXML("0", "成功");
        }catch (Exception e)
        {
            e.printStackTrace();
            log.error(e.getMessage());
            rus = errorXML("1", e.getMessage());
        }
        return rus;
    }

    public String errorXML(String ERRCODE, String ERRTEXT) {
        return "<LIST><ERRCODE>" + ERRCODE + "</ERRCODE><ERRTEXT>" + ERRTEXT + "</ERRTEXT></LIST>";
    }
}
