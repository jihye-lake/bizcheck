package com.jihye.bizcheck.controller;

import com.jihye.bizcheck.dto.BusinessRequestDto;
import com.jihye.bizcheck.dto.BusinessResponseDto;
import com.jihye.bizcheck.service.BusinessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/business")
public class BusinessController {

    private final BusinessService businessService;

    public BusinessController(BusinessService businessService) {
        this.businessService = businessService;
    }

    @GetMapping("/test")
    public String test() {
        return "BusinessController 연결 성공 (Status: OK)";
    }

    @PostMapping("/check")
    public ResponseEntity<?> checkBusiness(@RequestBody BusinessRequestDto request) {

        // [추가된 유효성 검사] 사업자 번호가 비어있거나 10자리가 아닌 경우
        String bNo = request.getB_no();
        if (bNo == null || bNo.trim().isEmpty() || bNo.length() != 10) {
            return ResponseEntity.badRequest().body("사업자 번호 10자리를 정확히 입력해주세요.");
        }

        // 서비스 호출 및 결과 반환
        BusinessResponseDto result = businessService.checkBusiness(bNo);
        return ResponseEntity.ok(result);
    }
}