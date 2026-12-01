package com.campus.parttime.controller;

import com.campus.parttime.entity.Job;
import com.campus.parttime.entity.MerchantProfile;
import com.campus.parttime.mapper.JobMapper;
import com.campus.parttime.mapper.MerchantProfileMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private JobMapper jobMapper;

    @Autowired
    private MerchantProfileMapper merchantMapper;

    // 审核商家资质 (pass=true 通过, pass=false 驳回)
    @PutMapping("/merchant/{id}/audit")
    public Map<String, Object> auditMerchant(@PathVariable Long id, @RequestParam boolean pass) {
        Map<String, Object> result = new HashMap<>();
        MerchantProfile merchant = merchantMapper.selectById(id);
        if (merchant == null) {
            result.put("code", 400);
            result.put("msg", "商家不存在");
            return result;
        }
        merchant.setAuditStatus(pass ? 1 : 2);
        merchantMapper.updateById(merchant);
        result.put("code", 200);
        result.put("msg", pass ? "审核通过" : "已驳回");
        return result;
    }

    // 审核兼职岗位 (pass=true 通过, pass=false 驳回)
    @PutMapping("/job/{id}/audit")
    public Map<String, Object> auditJob(@PathVariable Long id, @RequestParam boolean pass) {
        Map<String, Object> result = new HashMap<>();
        Job job = jobMapper.selectById(id);
        if (job == null) {
            result.put("code", 400);
            result.put("msg", "岗位不存在");
            return result;
        }
        job.setAuditStatus(pass ? 1 : 2);
        jobMapper.updateById(job);
        result.put("code", 200);
        result.put("msg", pass ? "审核通过" : "已驳回");
        return result;
    }
}