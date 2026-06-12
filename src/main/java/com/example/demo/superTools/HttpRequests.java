package com.example.demo.superTools;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpRequests
{
    /**
     * HTTP请求方法
     *
     * @param url_str 请求地址及参数
     * @param reqtype 请求方式 POST GET
     */
    public static String req(String url_str,String reqtype)
    {
        String result="";
        HttpURLConnection con = null;

        BufferedReader buffer = null;
        StringBuffer resultBuffer = null;
        try {
            //请求传播列表
            URL url = new URL(url_str);
            //得到连接对象
            con = (HttpURLConnection) url.openConnection();
            //设置请求类型
            con.setRequestMethod(reqtype);
            //设置Content-Type，此处根据实际情况确定
            con.setRequestProperty("Content-Type", "application/json;charset=GBK");
            //允许写出
            con.setDoOutput(true);
            //允许读入
            con.setDoInput(true);
            //不使用缓存
            con.setUseCaches(false);
            //得到响应码
            int responseCode = con.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                //得到响应流
                InputStream inputStream = con.getInputStream();
                //将响应流转换成字符串
                resultBuffer = new StringBuffer();
                String line;
                buffer = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while ((line = buffer.readLine()) != null) {
                    resultBuffer.append(line);
                }
                result = resultBuffer.toString();
                //System.out.println("result:" + result);
            }
        } catch (Exception e)
        {
            e.printStackTrace();
        }
        return result;
    }
}
