package com.example.demo.technology.util;

import cn.hutool.core.util.XmlUtil;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XmlUtils {

    public static Map<String,Object> map=new HashMap<>();

    /**
     * soap报文解析
     * @param soap
     * @return
     * @throws DocumentException
     * @Author  刘
     */
    public  static Map<String,Object> parse(String soap) throws DocumentException {
        Document document = DocumentHelper.parseText(soap);//将字符串转成xml
        Element rootElement = document.getRootElement();//获取根节点
        iterator(rootElement);
        return map;
    }
    public static void iterator(Element rootElement){
        if(rootElement.elements()!=null){
            List<Element> elements = rootElement.elements();
            for (Element e:elements){
                if(e.elements().size()>0){
                    iterator(e);
                }
                if(e.elements().size()==0){
                    map.put(e.getName(),e.getTextTrim());
                }
            }
        }
    }
}
