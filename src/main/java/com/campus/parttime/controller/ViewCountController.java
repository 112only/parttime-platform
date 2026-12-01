package com.campus.parttime.controller;

import com.campus.parttime.service.ViewCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 岗位浏览量接口：学生打开岗位详情时调用一次。
 */
@RestController
@RequestMapping("/api/jobs")
public class ViewCountController {

    @Autowired
    private ViewCountService viewCountService;

    @GetMapping("/{jobId}/views")
    public Map<String, Object> countView(@PathVariable Long jobId) {
        long count = viewCountService.increase(jobId);
        Map<String, Object> data = new HashMap<>();
        data.put("jobId", jobId);
        data.put("views", count);
        return data;
    }
}
