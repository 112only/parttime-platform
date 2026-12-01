package com.campus.parttime.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.parttime.entity.User;
import com.campus.parttime.mapper.UserMapper;
import com.campus.parttime.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {
    @Autowired
    private com.campus.parttime.mapper.MerchantProfileMapper merchantProfileMapper;

    @Autowired
    private UserMapper userMapper;

    // 注册接口
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();

        // 检查用户名是否已存在
        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("username", user.getUsername());
        if (userMapper.selectCount(query) > 0) {
            result.put("code", 400);
            result.put("msg", "用户名已存在");
            return result;
        }

        user.setStatus(1);
        // 目前为了测试方便，密码明文存储。实际项目需加密。
        userMapper.insert(user);

        if ("MERCHANT".equals(user.getRole())) {
            com.campus.parttime.entity.MerchantProfile profile = new com.campus.parttime.entity.MerchantProfile();
            profile.setUserId(user.getId());
            profile.setCompanyName(user.getUsername() + "的公司");
            profile.setAuditStatus(1); // 1代表直接审核通过！
            merchantProfileMapper.insert(profile);
        }

        result.put("code", 200);
        result.put("msg", "注册成功");
        return result;
    }

    // 登录接口
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User loginUser) {
        Map<String, Object> result = new HashMap<>();

        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("username", loginUser.getUsername());
        User user = userMapper.selectOne(query);

        if (user == null || !user.getPassword().equals(loginUser.getPassword())) {
            result.put("code", 400);
            result.put("msg", "用户名或密码错误");
            return result;
        }

        if (user.getStatus() == 0) {
            result.put("code", 403);
            result.put("msg", "账号已被封禁");
            return result;
        }

        // 生成 Token
        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());

        result.put("code", 200);
        result.put("msg", "登录成功");
        result.put("token", token);
        result.put("role", user.getRole());
        result.put("userId", user.getId());
        return result;
    }
}
