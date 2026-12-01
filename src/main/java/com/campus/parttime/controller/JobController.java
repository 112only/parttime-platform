package com.campus.parttime.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.parttime.entity.Job;
import com.campus.parttime.mapper.JobMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobMapper jobMapper;

    // 学生端接口
    @GetMapping
    public List<Job> getJobList() {
        try {
            QueryWrapper<Job> query = new QueryWrapper<>();
            query.eq("audit_status", 1);
            query.eq("status", 1);
            query.orderByDesc("create_time");
            return jobMapper.selectList(query);
        } catch (Exception e) {
            e.printStackTrace(); // 如果报错，打印到控制台
            return jobMapper.selectList(null); // 兜底：直接查所有
        }
    }

    // 商家端接口
    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return jobMapper.selectList(null);
    }
}
