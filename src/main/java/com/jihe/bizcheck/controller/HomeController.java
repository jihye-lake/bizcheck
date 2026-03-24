package com.jihe.bizcheck.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "BizCheck 시작";
    }

    @GetMapping("/api/hello")
    @ResponseBody
    public Map<String, String> helloApi() {
        return Map.of(
                "message", "첫 API 연결 성공",
                "status", "ok"
        );
    }
}
