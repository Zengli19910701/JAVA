package com.example.demo.aiControl.util;

import java.text.SimpleDateFormat;

public class DateUtil {

    public static SimpleDateFormat rendersdf(String para)
    {
        ThreadLocal<SimpleDateFormat> threadLocal=new ThreadLocal<SimpleDateFormat>()
        {
            @Override
            protected SimpleDateFormat initialValue()
            {
                return new SimpleDateFormat(para);
            }
        };
        return threadLocal.get();
    }
}
