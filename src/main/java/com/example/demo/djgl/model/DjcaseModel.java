package com.example.demo.djgl.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
public class DjcaseModel {
    /**
     * 主键,id
     */
    @Id
    @TableId(type = IdType.UUID)
    private long fileId;
    private String fileName;//文件名
    private String fileUrl;//文件URL地址
    private String fileType;//文件类型（包含word ppt pdf 视频 图片等类型）
    private String fileSize;//文件大小
    private Date createTime;//创建时间
}
