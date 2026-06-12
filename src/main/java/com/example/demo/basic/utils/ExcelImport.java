package com.example.demo.basic.utils;

import jxl.Workbook;
import java.io.File;

public class ExcelImport
{
    //此函数用于读取名为XlsName.xls的外部的Excel表格中的数据到内存中，并缓存在Workbook类型的变量中
    public Workbook ReadExcel(String XlsName){
        try {
            File TmpFile=new File(XlsName);
            return Workbook.getWorkbook(TmpFile);
        } catch (Exception e){
            e.printStackTrace();//导入失败时在控制台输出错误信息及错误位置，并返回null值
        }
        return null;
    }
//    import jxl.Cell;
//import jxl.Sheet;
//    Workbook wk = new ExcelImport().ReadExcel("D:\\Java\\MyCodes\\ResPowOperByDP\\InflowData.xls");
//    Sheet sheet = wk.getSheet(0);
//    double[] Q_in = new double[36];
//        for (int i = 1; i < 37; i++)
//    {
//        Cell[] cell = sheet.getRow(i); //把第一行返回成一个一个格子的形式给你
//        Q_in[i-1]=Double.parseDouble(cell[2].getContents());
//    }
//        System.out.println(Q_in[20]);

}
