package com.campus.parttime.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

/**
 * 岗位浏览量统计服务。
 * 使用内存计数，避免为了一个计数场景引入额外的中间件依赖。
 */
@Service
public class ViewCountService {

    private final Map<Long, LongAdder> counters = new ConcurrentHashMap<>();

    /**
     * 记录一次浏览，返回累加后的浏览次数。
     */
    public long increase(Long jobId) {
        if (jobId == null) {
            throw new IllegalArgumentException("jobId 不能为空");
        }
        if (jobId <= 0) {
            throw new IllegalArgumentException("jobId 必须为正整数");
        }
        LongAdder adder = counters.computeIfAbsent(jobId, k -> new LongAdder());
        adder.increment();
        return adder.longValue();
    }

    /**
     * 查询某个岗位的浏览次数，未浏览过返回 0。
     */
    public long get(Long jobId) {
        LongAdder adder = counters.get(jobId);
        return adder == null ? 0L : adder.longValue();
    }

    /**
     * 清空所有计数，仅用于测试。
     */
    public void clear() {
        counters.clear();
    }
}
