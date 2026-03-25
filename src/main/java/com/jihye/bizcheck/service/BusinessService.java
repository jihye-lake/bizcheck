package com.jihye.bizcheck.service;

import com.jihye.bizcheck.dto.BusinessResponseDto;
import com.jihye.bizcheck.dto.ExternalRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor //필수 필드만을 파라미터로 받는 생성자 자동 생성
public class BusinessService {

    private final RestTemplate restTemplate;

    @Value("${business.api.service-key}")
    private String serviceKey;

    @Value("${business.api.url}")
    private String apiUrl;

    public BusinessResponseDto checkBusiness(String bNo) {

        // 외부 API 요청용 DTO 생성
        ExternalRequestDto requestDto = new ExternalRequestDto();
        requestDto.setB_no(List.of(bNo));

        // URL 생성
        String url = apiUrl + "?serviceKey=" + serviceKey;

        // API 호출
        ResponseEntity<Map> response = restTemplate.postForEntity(url, requestDto, Map.class);

        // 응답 파싱
        Map body = response.getBody();

        List<Map<String, Object>> data = (List<Map<String, Object>>) body.get("data");

        Map<String, Object> result = data.get(0);

        // 우리의 Response DTO로 변환
        BusinessResponseDto res = BusinessResponseDto.builder()
                .b_no((String) result.get("b_no"))
                .status((String) result.get("b_stt"))
                .tax_type((String) result.get("tax_type"))
                .build();

        return res;
    }
}
