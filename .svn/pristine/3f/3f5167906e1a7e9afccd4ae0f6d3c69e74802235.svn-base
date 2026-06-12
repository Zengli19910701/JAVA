package com.example.demo.dataAnalysis.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.csicit.ace.common.utils.server.R;
import com.example.demo.superTools.mqtt.Callback;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

@Slf4j
@RestController
@RequestMapping("/tbms")
public class TBMSController {

    public static long dataTime = 0L;
    public static String t_img = "";
    //运行时间
    public static long yxsj = 73;
    //计数器
    public static int cnt = 0;

    @RequestMapping(method = RequestMethod.GET)
    public R getLastWeekData(@RequestParam(value = "current", defaultValue = "1") Integer current,
                             @RequestParam(value = "size", defaultValue = "15") Integer size)
    {
        String msg = Callback.msg==null?"":Callback.msg;

        if(msg.isEmpty()||msg.length()<1)
        {
            return R.error();
        }

        Map<String,Object> msgMap=new HashMap<>();

        JSONArray rtmsgList = JSON.parseArray(msg);

        if(cnt >1800 )
        {//每2秒一次请求
            yxsj +=1;
            cnt = 0;
        }
        else
        {
            cnt++;
        }
        //转速
        double zs = 0.0;
        //流量
        double ll=0.0;
        //扬程
        double yc = 0.0;
        //输入功率
        double srgl = 0.0;
        //轴功率 --输出功率
        double zgl = 0.0;
        //泵效率 =输入功率/输出功率
        double bxl = 0.0;
        //主马达1：运行/true，停止/false
        boolean m1=false;
        //主马达2：运行/true，停止/false
        boolean m2=false;
        //主马达3：运行/true，停止/false
        boolean m3=false;
        //主马达4：运行/true，停止/false
        boolean m4=false;
        //补油泵马达1：运行/true，停止/false
        boolean bm1=false;
        //补油泵马达2：运行/true，停止/false
        boolean bm2=false;

        //控制压力
        double  kzyl=0.0;
        //出口压力
        double ckyl = 0.0;
        //进口压力
        double jkyl = 0.0;

        for(int i=0;i<rtmsgList.size();i++)
        {
            JSONObject rm = rtmsgList.getJSONObject(i);
            String id = "";
            id = rm.getString("id");
            if(id.equals("WMMPNELMMECargoPump"))
            {
                JSONArray dataList = rm.getJSONArray("dev_data");
                for(int j=0;j<dataList.size();j++)
                {
                    JSONObject dt = dataList.getJSONObject(j);
                    String num = dt.getString("tagnum");
                    String val = dt.getString("value");
                    Random r= new Random();
                    if(isDouble(val))
                    {
//                        if("11".equalsIgnoreCase(num))
//                        {
//                            ll = Double.parseDouble(dt.getString("value"));
//                        }
//                        else if("12".equalsIgnoreCase(num))
//                        {
//                            zs = Double.parseDouble(dt.getString("value"));
//                        }
//                        else if("14".equalsIgnoreCase(num))
//                        {
//                            yc = Double.parseDouble(dt.getString("value"));
//                        }
//                        else if("16".equalsIgnoreCase(num))
//                        {
//                            zgl = Double.parseDouble(dt.getString("value"));
//                        }
//                        else if("18".equalsIgnoreCase(num))
//                        {
//                            srgl = Double.parseDouble(dt.getString("value"));
//                        }
                        if("2".equalsIgnoreCase(num))
                        {
                            kzyl = Double.parseDouble(dt.getString("value"));
                        }
                    }
                    else
                    {
                        if("20".equalsIgnoreCase(num))
                        {
                            m1 = Boolean.parseBoolean(dt.getString("value"));
                        }
                        else if("21".equalsIgnoreCase(num))
                        {
                            m2 = Boolean.parseBoolean(dt.getString("value"));
                        }
                        else if("22".equalsIgnoreCase(num))
                        {
                            m3 = Boolean.parseBoolean(dt.getString("value"));
                        }
                        else if("23".equalsIgnoreCase(num))
                        {
                            m4 = Boolean.parseBoolean(dt.getString("value"));
                        }
                        else if("24".equalsIgnoreCase(num))
                        {
                            bm1 = Boolean.parseBoolean(dt.getString("value"));
                        }
                        else if("25".equalsIgnoreCase(num))
                        {
                            bm2 = Boolean.parseBoolean(dt.getString("value"));
                        }
                    }
                }
            }
            else if(id.equals("WMMPMXB"))
            {
                JSONArray dataList = rm.getJSONArray("dev_data");
                for(int j=0;j<dataList.size();j++)
                {
                    JSONObject dt = dataList.getJSONObject(j);
                    String num = dt.getString("tagnum");
                    String val = dt.getString("value");
                    Random r = new Random();
                    if (isDouble(val))
                    {
                        if ("1".equalsIgnoreCase(num))
                        {
                            ll = Double.parseDouble(dt.getString("value"));
                        }
                        else if ("2".equalsIgnoreCase(num))
                        {
                            ckyl = Double.parseDouble(dt.getString("value"));
                        }
                        else if ("3".equalsIgnoreCase(num))
                        {
                            jkyl = Double.parseDouble(dt.getString("value"));
                        }
                        else if ("4".equalsIgnoreCase(num))
                        {
                            yc = Double.parseDouble(dt.getString("value"));
                        }
                    }
                }

            }
        }

        //换算
//        if(zs>1000)
//        {
//            double mid = 2620/zs;
//            ll = ll*mid;
//            yc = yc * mid * mid;
//            zgl = zgl * mid * mid * mid;
//            srgl = srgl * mid * mid * mid;
//            //泵效率 =输出功率/输入功率
//            if(srgl>0&&zgl>0)
//            {
//                bxl = zgl/srgl;
//            }
//            else
//            {
//                bxl=0;
//            }
//        }
//        else
//        {
//            //泵效率 =输出功率/输入功率
//            if(srgl>0&&zgl>0)
//            {
//                bxl = zgl/srgl;
//            }
//            else
//            {
//                bxl=0;
//            }
//        }


        msgMap.put("ll",Math.round(ll*100)/100);
        msgMap.put("yc",Math.round(yc*100)/100);
//        msgMap.put("zgl",Math.round(zgl*100)/100);
//        msgMap.put("bxl",Math.round(bxl*100*100)/100);
//        msgMap.put("srgl",Math.round(srgl*100)/100);
        msgMap.put("jkyl",Math.round(jkyl*100)/100);
        msgMap.put("ckyl",Math.round(ckyl*100)/100);
        msgMap.put("kzyl",Math.round(kzyl*100)/100);
        msgMap.put("m1",m1);
        msgMap.put("m2",m2);
        msgMap.put("m3",m3);
        msgMap.put("m4",m4);
        msgMap.put("bm1",bm1);
        msgMap.put("bm2",bm2);
        msgMap.put("yxsj",yxsj);
        msgMap.put("zs",zs);
        //String msgStr = JSON.toJSONString(msgMap);
        //System.out.println("msg："+msgStr);
        return R.ok(msgMap);
    }

    @RequestMapping(value = "/video", method = RequestMethod.GET)
    public R getLastVideo()
    {
        String imgA = "";
        String imgB = "";
        String imgC = "";
        String imgD = "";
        String imgE = "";
        String imgF = "";

        Map<String,Object> imgMap=new HashMap<>();

        imgA = Callback.imgA;

        imgB = Callback.imgB;

        imgC = Callback.imgC;

        imgD = Callback.imgD;

        imgE = Callback.imgE;

        imgF = Callback.imgF;

        if(!imgA.equals(null)&&!imgA.isEmpty())
        {
            JSONObject rmA = JSON.parseObject(imgA);
            JSONObject rmB = JSON.parseObject(imgB);
            JSONObject rmC = JSON.parseObject(imgC);
            JSONObject rmD = JSON.parseObject(imgD);
            JSONObject rmE = JSON.parseObject(imgE);
            JSONObject rmF = JSON.parseObject(imgF);

            String title_str = "data:image/png;base64,";
            String imgA_str = "";
            String imgB_str = "";
            String imgC_str = "";
            String imgD_str = "";
            String imgE_str = "";
            String imgF_str = "";

            imgA_str = title_str + rmA.getString("pic");
            imgB_str = title_str + rmB.getString("pic");
//            imgC_str = title_str + rmC.getString("pic");
            imgD_str = title_str + rmD.getString("pic");
            imgE_str = title_str + rmE.getString("pic");
//            imgF_str = title_str + rmF.getString("pic");

            imgMap.put("videoA",imgA_str);
            imgMap.put("videoB",imgB_str);
            imgMap.put("videoD",imgD_str);
            imgMap.put("videoE",imgE_str);

//            long ts = rm.getLong("ts");
//            if(ts>dataTime)
//            {
//                dataTime  = ts;
//
//                if(id.equalsIgnoreCase(rm.getString("id")))
//                {
//                    img_str+=rm.getString("pic");
//                    t_img =img_str;
//                }
//                imgMap.put(id,t_img);
//            }
//            else
//            {
//                imgMap.put(id,t_img);
//            }
            return R.ok(imgMap);
        }
        else
        {
            return R.error();
        }

    }
    /*
    *判断是否是都double
     */
    private static boolean isDouble(String s) {
        Pattern pattern = Pattern.compile("[+-]?\\d+(.\\d+)?");
        return pattern.matcher(s).matches();
    }

}
