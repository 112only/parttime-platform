package com.campus.parttime.service.impl;

import com.campus.parttime.entity.Job;
import com.campus.parttime.mapper.JobMapper;
import com.campus.parttime.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {
    @Autowired
    private JobMapper jobMapper;

    @Override
    public List<Job> getJobByCondition(String category, String salaryType, Integer minSalary, Integer maxSalary) {
        return jobMapper.selectList(null);
    }
}

