package com.campus.parttime.controller;

import com.campus.parttime.service.ViewCountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 岗位浏览量接口：学生打开岗位详情时调用一次。
 * 参数非法时返回 400 与统一错误体，避免暴露系统异常。
 */
@RestController
@RequestMapping("/api/jobs")
public class ViewCountController {

    private final ViewCountService viewCountService;

    public ViewCountController(ViewCountService viewCountService) {
        this.viewCountService = viewCountService;
    }

    @GetMapping("/{jobId}/views")
    public ResponseEntity<Map<String, Object>> countView(@PathVariable String jobId) {
        Long parsed;
        try {
            parsed = Long.parseLong(jobId);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(errorBody("jobId 必须为数字"));
        }

        if (parsed <= 0) {
            return ResponseEntity.badRequest().body(errorBody("jobId 必须为正整数"));
        }

        long count = viewCountService.increase(parsed);
        Map<String, Object> data = new HashMap<>();
        data.put("jobId", parsed);
        data.put("views", count);
        return ResponseEntity.status(HttpStatus.OK).body(data);
    }

    private Map<String, Object> errorBody(String message) {
        Map<String, Object> body = new HashMap<>();
        body.put("code", 400);
        body.put("message", message);
        return body;
    }
}
