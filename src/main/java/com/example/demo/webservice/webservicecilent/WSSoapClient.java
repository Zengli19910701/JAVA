package com.example.demo.webservice.webservicecilent;


import cn.hutool.http.webservice.SoapClient;
import org.apache.commons.lang.StringEscapeUtils;
import org.springframework.stereotype.Component;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/*
 * 调用远程接口类
 */
@Component
public class WSSoapClient {
    /*
     * 调用远程接口（无参）
     */
    public static String SoapClientNoParam(String wsdlUrl, String method, String namespaceURL, String name, String value) {
        //wsdl文档地址
        //String wsdlUrl = "http://localhost:8081/cxf/hellow";
        //创建soap客户端
        SoapClient soapClient = SoapClient.create(wsdlUrl)
                // 设置调用方法名称以及命名空间
                .setMethod(method, namespaceURL)
                // 设置参数名称及参数值
                //.setParam("name", "武汉")
                // 设置超时时间
                .setConnectionTimeout(15000).setReadTimeout(15000).timeout(15000);
        // 还有其他可以配置，根据自己的需求配置
        // 调用webservice接口
        String result = StringEscapeUtils.unescapeXml(soapClient.send());
        return result;
    }

    /*
     * 一个参数
     */
    public static String SoapClientParam(String wsdlUrl, String method, String namespaceURL, String name, String value) {
        //wsdl文档地址
        //String wsdlUrl = "http://localhost:8081/cxf/hellow";
        //创建soap客户端
        SoapClient soapClient = SoapClient.create(wsdlUrl)
                // 设置调用方法名称以及命名空间
                .setMethod(method, namespaceURL)
                // 设置参数名称及参数值
                .setParam(name, value)
                // 设置超时时间
                .setConnectionTimeout(15000).setReadTimeout(15000).timeout(15000);
        // 还有其他可以配置，根据自己的需求配置
        // 调用webservice接口
        String result = StringEscapeUtils.unescapeXml(soapClient.send());
        return result;
    }

    /*
     * 多个参数map
     */
    public static String SoapClientParams(String wsdlUrl, String method, String namespaceURL, Map<String, Object> map) {
        //wsdl文档地址
        //String wsdlUrl = "http://localhost:8081/cxf/hellow";
        //创建soap客户端
        SoapClient soapClient = SoapClient.create(wsdlUrl)
                // 设置调用方法名称以及命名空间
                .setMethod(method, namespaceURL)
                // 设置参数名称及参数值
                .setParams(map)
                // 设置超时时间
                .setConnectionTimeout(15000).setReadTimeout(15000).timeout(15000);
        // 还有其他可以配置，根据自己的需求配置
        // 调用webservice接口
        String result = StringEscapeUtils.unescapeXml(soapClient.send());
        return result;
    }

    /*
     * Andon第三方API
     */
    public static Integer doPost(String pathUrl, String data) {
        Integer a = 0;
        OutputStreamWriter out = null;
        BufferedReader br = null;
        StringBuffer result = new StringBuffer();
        // HttpResponse httpResponse=null;
        // HttpRrspons httpResponse=new HttpRrspons();
        try {
            URL url = new URL(pathUrl);
            //打开url链接
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            //设置通用请求属性
            conn.setRequestMethod("POST");
            conn.setRequestProperty("accept", "*/*");
            conn.setRequestProperty("connection", "Keep-Alive");
            conn.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1; SV1)");
            conn.setRequestProperty("Content-Type", "application/json;charset=utf-8");
            conn.setDoOutput(true);
            conn.setDoInput(true);
            //输出流
            out = new OutputStreamWriter(conn.getOutputStream());
            out.write(data);
            out.flush();
            //输入流
            InputStream is = conn.getInputStream();
            InputStreamReader inputStreamReader = new InputStreamReader(is, "utf-8");
            br = new BufferedReader(inputStreamReader);
            a = conn.getResponseCode();
            String str = "";
            while ((str = br.readLine()) != null) {
                result.append(str);
            }
            is.close();
            inputStreamReader.close();
            conn.disconnect();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (out != null)
                    out.close();
                if (br != null)
                    br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return a;
        }
    }


}
