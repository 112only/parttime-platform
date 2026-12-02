package com.campus.parttime.controller;

import com.campus.parttime.service.ViewCountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 浏览量接口测试：覆盖正常路径与非法参数（D-01、D-02 回归）。
 */
class ViewCountControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new ViewCountController(new ViewCountService()))
                .build();
    }

    @Test
    @DisplayName("合法 jobId 返回 200 且计数累加")
    void validJobId() throws Exception {
        mockMvc.perform(get("/api/jobs/1/views"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.jobId").value(1))
                .andExpect(jsonPath("$.views").value(1));

        mockMvc.perform(get("/api/jobs/1/views"))
                .andExpect(jsonPath("$.views").value(2));
    }

    @Test
    @DisplayName("非数字 jobId 返回 400")
    void nonNumericJobId() throws Exception {
        mockMvc.perform(get("/api/jobs/abc/views"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("jobId 必须为数字"));
    }

    @Test
    @DisplayName("jobId 为 0 返回 400")
    void zeroJobId() throws Exception {
        mockMvc.perform(get("/api/jobs/0/views"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("jobId 必须为正整数"));
    }

    @Test
    @DisplayName("jobId 为负数返回 400")
    void negativeJobId() throws Exception {
        mockMvc.perform(get("/api/jobs/-1/views"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("jobId 必须为正整数"));
    }
}
