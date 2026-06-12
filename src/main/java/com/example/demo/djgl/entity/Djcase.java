package com.example.demo.djgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@TableName("spring_partyaffair.t_file_case")
public class Djcase {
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
