package com.sunny.ticketflow.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

//指定测试对象
@WebMvcTest(HealthController.class)
public class HealthControllerTest {

    //创建模拟请求工具
    @Autowired
    private MockMvc mockMvc;

    //声明测试方法
    @Test
    public void testHealth() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
    @Test
    public void testInfo() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("TicketFlow"))
                .andExpect(jsonPath("$.version").value("1.0"))
                .andExpect(jsonPath("$.author").value("Sunny"));
    }
}