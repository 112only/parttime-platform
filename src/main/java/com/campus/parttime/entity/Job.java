package com.campus.parttime.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("job")
public class Job {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long merchantId;       // 对应 merchant_id
    private String title;          // 对应 title (千万别写成 jobName)
    private String description;    // 对应 description
    private String salary;         // 对应 salary
    private String workTime;       // 对应 work_time
    private String location;       // 对应 location (千万别写成 address)
    private Integer headcount;     // 对应 headcount
    private Integer hiredCount;    // 对应 hired_count
    private Integer status;        // 对应 status
    private Integer auditStatus;   // 对应 audit_status
    private String category;       // 对应 category
    private String settleType;     // 对应 settle_type (千万别写成 pay_type)
    private LocalDateTime expireTime; // 对应 expire_time
    private LocalDateTime createTime; // 对应 create_time
}

