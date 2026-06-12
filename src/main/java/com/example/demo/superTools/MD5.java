package com.example.demo.superTools;

import org.apache.commons.codec.digest.DigestUtils;

public class MD5 {
    /**
     * @param text
     * @param key
     * @return 密文
     */
    // 带秘钥加密
    public static String md5(String text, String key) {
        String md5str="";
        // 加密后的字符串
        try
        {
            md5str = DigestUtils.md5Hex(text + key);
        }catch (Exception e)
        {
            String mgs =e.getMessage();//得到异常的详细信息
            System.out.println(mgs);
            System.out.println("==============================================");

            StackTraceElement [] arr=e.getStackTrace();//堆栈层次的数组
            System.out.println(arr);
            System.out.println("===============================");
            e.printStackTrace();//打印错误的堆栈信息，即错误输出流，可以看到错误原因和所在位置
        }
        return md5str;
    }

    // 不带秘钥加密 32位小写
    public static String md52(String text) {
        String md5str="";
        try
        {
            // 加密后的字符串
            md5str = DigestUtils.md5Hex(text);
        }catch (Exception e)
        {
            String mgs =e.getMessage();//得到异常的详细信息
            System.out.println(mgs);
            System.out.println("==============================================");

            StackTraceElement [] arr=e.getStackTrace();//堆栈层次的数组
            System.out.println(arr);
            System.out.println("===============================");
            e.printStackTrace();//打印错误的堆栈信息，即错误输出流，可以看到错误原因和所在位置
        }
        return md5str;
    }

    /**
     * MD5验证方法
     *
     * @param text
     * @param key
     * @param md5
     */
    // 根据传入的密钥进行验证
    public static boolean verify(String text, String key, String md5) {
        try
        {
            String md5str = md5(text, key);
            if (md5str.equalsIgnoreCase(md5))
            {
                System.out.println("MD5验证通过");
                return true;
            }
        }catch (Exception e)
        {
            String mgs =e.getMessage();//得到异常的详细信息
            System.out.println(mgs);
            System.out.println("==============================================");

            StackTraceElement [] arr=e.getStackTrace();//堆栈层次的数组
            System.out.println(arr);
            System.out.println("===============================");
            e.printStackTrace();//打印错误的堆栈信息，即错误输出流，可以看到错误原因和所在位置
        }
        return false;
    }
}


