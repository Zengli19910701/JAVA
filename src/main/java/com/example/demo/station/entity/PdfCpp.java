package com.example.demo.station.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("pdf_cpp")
public class PdfCpp {
    private Integer id;
    private  Integer laId;
    private  String FILEPATH;
    private String pdfName;
}
