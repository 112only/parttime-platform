package com.campus.parttime.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("application")
public class Application {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long jobId;
    private Long studentId;
    private Integer status; // 0待查看 1已查看 2录用 3拒绝

    // 👇 加上这两个新字段 👇
    private String studentMsg; // 学生投递时的留言
    private String rejectReason; // 商家拒绝的理由

    private LocalDateTime createTime;
}
