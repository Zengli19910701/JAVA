package com.example.demo.production.util;

import java.util.Calendar;
import java.util.Date;

public class EditDate {
    //获取指定时间的秒
    public static  int getSec(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.SECOND);
    }

    //获取指定时间的分
    public static  int getMin(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.MINUTE);
    }

    //获取指定时间的小时
    public static  int getHour(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.HOUR_OF_DAY);
    }

    //获取指定时间的天
    public static  int getDay(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.DATE);
    }

    //获取指定时间是一周的第几天
    public static  int getDayOfWeek(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.DAY_OF_WEEK);
    }

    //获取指定时间的月
    public static  int getMonth(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.MONTH);
    }

    //获取指定时间的年份
    public static  int getYear(Date dt)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        return cd.get(Calendar.YEAR);
    }

    //日期增加 i秒
    public static Date addSecs(Date dt,int i)
    {
        if(dt == null)
        {
            return new Date();
        }
        else
        {
            Calendar cd=Calendar.getInstance();
            cd.setTime(dt);
            cd.add(Calendar.SECOND,i);
            Date newDate= cd.getTime();
            return newDate;
        }
    }

    //日期增加 i分
    public static Date addMins(Date dt,int i)
    {
        if(dt == null)
        {
            return new Date();
        }
        else
        {
            Calendar cd=Calendar.getInstance();
            cd.setTime(dt);
            cd.add(Calendar.MINUTE,i);
            Date newDate= cd.getTime();
            return newDate;
        }
    }

    //日期增加 i小时
    public static Date addHours(Date dt,int i)
    {
        if(dt == null)
        {
            return new Date();
        }
        else
        {
            Calendar cd=Calendar.getInstance();
            cd.setTime(dt);
            cd.add(Calendar.HOUR_OF_DAY,i);
            Date newDate= cd.getTime();
            return newDate;
        }
    }

    //日期增加 i天
    public static Date addDays(Date dt,int i)
    {
        if(dt == null)
        {
            return new Date();
        }
        else
        {
            Calendar cd=Calendar.getInstance();
            cd.setTime(dt);
            cd.add(Calendar.DATE,i);
            Date newDate= cd.getTime();
            return newDate;
        }
    }

    //日期增加 i 月
    public static Date addMonths(Date dt,int i)
    {
        if(dt == null)
        {
            return new Date();
        }
        else
        {
            Calendar cd=Calendar.getInstance();
            cd.setTime(dt);
            cd.add(Calendar.MONTH,i);
            Date newDate= cd.getTime();
            return newDate;
        }
    }

    //日期增加 i 年
    public static Date addYears(Date dt,int i)
    {
        if(dt == null)
        {
            return new Date();
        }
        else
        {
            Calendar cd=Calendar.getInstance();
            cd.setTime(dt);
            cd.add(Calendar.YEAR,i);
            Date newDate= cd.getTime();
            return newDate;
        }
    }

    //设置时分秒
    public static Date setHMS(Date dt,int hour,int min,int sec)
    {
        Calendar cd=Calendar.getInstance();
        cd.setTime(dt);
        cd.set(Calendar.HOUR_OF_DAY,hour);
        cd.set(Calendar.MINUTE,min);
        cd.set(Calendar.SECOND,sec);
        return cd.getTime();
    }
}
