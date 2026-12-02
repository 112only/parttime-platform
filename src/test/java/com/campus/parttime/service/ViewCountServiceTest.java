package com.campus.parttime.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * ViewCountService 单元测试。
 */
class ViewCountServiceTest {

    private ViewCountService service;

    @BeforeEach
    void setUp() {
        service = new ViewCountService();
    }

    @Test
    @DisplayName("首次浏览应返回 1")
    void firstView() {
        assertEquals(1L, service.increase(1001L));
    }

    @Test
    @DisplayName("同一岗位重复浏览应累加")
    void repeatView() {
        service.increase(1001L);
        service.increase(1001L);
        assertEquals(3L, service.increase(1001L));
        assertEquals(3L, service.get(1001L));
    }

    @Test
    @DisplayName("不同岗位的计数互不影响")
    void differentJobs() {
        service.increase(1001L);
        service.increase(1002L);
        service.increase(1002L);
        assertEquals(1L, service.get(1001L));
        assertEquals(2L, service.get(1002L));
    }

    @Test
    @DisplayName("未浏览过的岗位返回 0")
    void unknownJob() {
        assertEquals(0L, service.get(9999L));
    }

    @Test
    @DisplayName("jobId 为空时抛出异常")
    void nullJobId() {
        assertThrows(IllegalArgumentException.class, () -> service.increase(null));
    }

    @Test
    @DisplayName("jobId 非正数时抛出异常（D-01 回归）")
    void nonPositiveJobId() {
        assertThrows(IllegalArgumentException.class, () -> service.increase(0L));
        assertThrows(IllegalArgumentException.class, () -> service.increase(-1L));
    }
}
