package com.jihye.bizcheck.controller;

import com.jihye.bizcheck.dto.BusinessRequestDto;
import com.jihye.bizcheck.dto.BusinessResponseDto;
import com.jihye.bizcheck.service.BusinessService;
import org.springframework.web.bind.annotation.*;

@RestController //이 클래스는 API 응답용 컨트롤러임
@RequestMapping("/api/business") //컨트롤러의 기본 주소
public class BusinessController {

    private final BusinessService businessService;

    public BusinessController(BusinessService businessService) {
        this.businessService = businessService;
    }

    @GetMapping("/test")
    public String test() {
        return "BusinessController 연결 성공";
    }

    @PostMapping("/check") //POST 방식으로 /check 요청을 받음 -> 최종주소 : /api/busicess/check
    public BusinessResponseDto checkBusiness(@RequestBody BusinessRequestDto request) {
        return businessService.checkBusiness(request.getB_no());
    }
}
