package com.campus.parttime.controller;

import com.campus.parttime.dto.JobDTO;
import com.campus.parttime.utils.ResultUtil;
import com.campus.parttime.vo.ResultVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.parttime.entity.Application;
import com.campus.parttime.entity.Job;
import com.campus.parttime.mapper.ApplicationMapper;
import com.campus.parttime.mapper.JobMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/merchant")
public class MerchantController {

    @Autowired
    private JobMapper jobMapper;
    @Autowired
    private ApplicationMapper applicationMapper;
    // 获取商家自己所有岗位
    @GetMapping("/myJob")
    public ResultVO<?> getMerchantAllJob(){
        return ResultUtil.ok();
    }

    @PutMapping("/updateJob")
    public ResultVO<?> updateJob(@RequestBody JobDTO dto){
        return ResultUtil.ok();
    }

    @PutMapping("/offJob/{jobId}")
    public ResultVO<?> offJob(@PathVariable Long jobId){
        return ResultUtil.ok();
    }

    @GetMapping("/allApplication")
    public ResultVO<?> getAllApplication(){
        return ResultUtil.ok();
    }



    // 商家发布兼职（带敏感词拦截，发布即上线）
    @PostMapping("/job")
    public Map<String, Object> publishJob(@RequestBody Job job, @RequestParam Long merchantUserId) {
        Map<String, Object> result = new HashMap<>();

        // 1. 敏感词拦截（防止刷单、诈骗）
        String text = job.getTitle() + job.getDescription();
        String[] badWords = {"刷单", "垫付", "网拍", "打字员"};
        for (String word : badWords) {
            if (text.contains(word)) {
                result.put("code", 400);
                result.put("msg", "发布失败：包含违规敏感词【" + word + "】，请修改后重试！");
                return result;
            }
        }

        // 2. 初始化岗位状态
        job.setMerchantId(merchantUserId);
        job.setHiredCount(0);
        job.setStatus(1); // 1开放
        job.setAuditStatus(1); // 直接视为已通过，不审核
        job.setCreateTime(LocalDateTime.now());
        job.setExpireTime(LocalDateTime.now().plusDays(15)); // 默认15天后过期

        jobMapper.insert(job);

        result.put("code", 200);
        result.put("msg", "发布成功！岗位已直接上线。");
        return result;
    }

    // 查看某个岗位的投递列表（带简历和留言）
    @GetMapping("/job/{jobId}/applications")
    public List<Application> getApplications(@PathVariable Long jobId) {
        QueryWrapper<Application> query = new QueryWrapper<>();
        query.eq("job_id", jobId);
        return applicationMapper.selectList(query);
    }

    // 录用或拒绝学生
    @PutMapping("/application/{appId}/status")
    public Map<String, Object> handleApplication(
            @PathVariable Long appId,
            @RequestParam Integer status,
            @RequestParam(required = false) String reason) {

        Map<String, Object> result = new HashMap<>();
        Application app = applicationMapper.selectById(appId);

        if (app != null) {
            app.setStatus(status); // 2录用，3拒绝

            if (status == 3 && reason != null) {
                app.setRejectReason(reason); // 填入拒绝理由
            }
            applicationMapper.updateById(app);

            // 如果录用了，岗位招聘人数 +1，如果招满了就关闭岗位
            if (status == 2) {
                Job job = jobMapper.selectById(app.getJobId());
                if (job != null) {
                    job.setHiredCount(job.getHiredCount() + 1);
                    if (job.getHiredCount() >= job.getHeadcount()) {
                        job.setStatus(2); // 状态2表示招满
                    }
                    jobMapper.updateById(job);
                }
            }

            result.put("code", 200);
            result.put("msg", status == 2 ? "已录用该学生" : "已拒绝该学生");
        } else {
            result.put("code", 400);
            result.put("msg", "投递记录不存在");
        }
        return result;
    }
    // 商家下架岗位
    @PutMapping("/job/{jobId}/offline")
    public Map<String, Object> offlineJob(@PathVariable Long jobId) {
        Map<String, Object> result = new HashMap<>();
        Job job = jobMapper.selectById(jobId);
        if (job != null) {
            job.setStatus(0); // 0代表已下架
            jobMapper.updateById(job);
            result.put("code", 200);
            result.put("msg", "岗位已下架");
        } else {
            result.put("code", 400);
            result.put("msg", "岗位不存在");
        }
        return result;
    }
}
