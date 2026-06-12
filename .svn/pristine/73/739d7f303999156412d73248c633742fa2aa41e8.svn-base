package com.example.demo.webservice.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * description: 动态发布WebService的自定义注解
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface AutoPublishWS {


    /**
     * description: 定义WebService的发布路径属性
     *
     * @return String
     * @author:liuchangming
     * @date: 2022-1-29
     */
    String publishPath();

}
