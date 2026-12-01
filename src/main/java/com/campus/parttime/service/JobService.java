package com.campus.parttime.service;

import com.campus.parttime.entity.Job;
import java.util.List;

public interface JobService {
    List<Job> getJobByCondition(String category, String salaryType, Integer minSalary, Integer maxSalary);
}
