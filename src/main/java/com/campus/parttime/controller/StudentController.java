package com.campus.parttime.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.parttime.entity.Application;
import com.campus.parttime.entity.StudentProfile;
import com.campus.parttime.mapper.ApplicationMapper;
import com.campus.parttime.mapper.StudentProfileMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private ApplicationMapper applicationMapper;

    @Autowired
    private StudentProfileMapper studentProfileMapper;

    // 学生投递简历
    @PostMapping("/apply")
    public Map<String, Object> apply(@RequestParam Long jobId,
                                     @RequestParam Long studentId,
                                     @RequestParam(required = false) String msg) {
        Map<String, Object> result = new HashMap<>();
        QueryWrapper<Application> query = new QueryWrapper<>();
        query.eq("job_id", jobId);
        query.eq("student_id", studentId);
        if (applicationMapper.selectCount(query) > 0) {
            result.put("code", 400);
            result.put("msg", "你已经投递过该岗位啦，请耐心等待回复！");
            return result;
        }

        Application app = new Application();
        app.setJobId(jobId);
        app.setStudentId(studentId);
        app.setStatus(0);
        app.setStudentMsg(msg != null ? msg : "你好，我想应聘这个岗位！");
        app.setCreateTime(LocalDateTime.now());
        applicationMapper.insert(app);

        result.put("code", 200);
        result.put("msg", "投递成功！商家会尽快查看你的简历。");
        return result;
    }

    // 保存学生个人信息
    @PostMapping("/profile")
    public Map<String, Object> updateProfile(@RequestParam Long studentId,
                                             @RequestParam String realName,
                                             @RequestParam String phone,
                                             @RequestParam String major,
                                             @RequestParam String intro) {
        Map<String, Object> result = new HashMap<>();
        QueryWrapper<StudentProfile> query = new QueryWrapper<>();
        query.eq("user_id", studentId);
        StudentProfile profile = studentProfileMapper.selectOne(query);

        if (profile == null) {
            profile = new StudentProfile();
            profile.setUserId(studentId);
        }
        profile.setRealName(realName);
        profile.setPhone(phone);
        profile.setMajor(major);
        profile.setIntro(intro);

        if (profile.getId() == null) {
            studentProfileMapper.insert(profile);
        } else {
            studentProfileMapper.updateById(profile);
        }

        result.put("code", 200);
        result.put("msg", "个人信息保存成功！");
        return result;
    }

    // 商家端获取学生详细信息
    @GetMapping("/info/{studentId}")
    public StudentProfile getStudentInfo(@PathVariable Long studentId) {
        QueryWrapper<StudentProfile> query = new QueryWrapper<>();
        query.eq("user_id", studentId);
        return studentProfileMapper.selectOne(query);
    }
    // 获取学生的投递记录
    @GetMapping("/my-applications")
    public java.util.List<Application> getMyApps(@RequestParam Long studentId) {
        QueryWrapper<Application> query = new QueryWrapper<>();
        query.eq("student_id", studentId);
        query.orderByDesc("create_time");
        return applicationMapper.selectList(query);
    }
}


