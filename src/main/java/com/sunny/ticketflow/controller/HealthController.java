package com.sunny.ticketflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
//负责接收http和返回数据
@RestController
public class HealthController {
    //处理http的get请求
    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
    @GetMapping("/api/info")
    public Map<String,String> info(){
        return Map.of("name","TicketFlow",
                      "version","1.0",
                      "author","Sunny");
    }
}