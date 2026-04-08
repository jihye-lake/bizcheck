package com.jihye.bizcheck.service;

import com.jihye.bizcheck.dto.BizStatus; // 추가됨
import com.jihye.bizcheck.dto.BusinessResponseDto;
import com.jihye.bizcheck.dto.ExternalRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BusinessService {

    private final RestTemplate restTemplate;

    @Value("${business.api.service-key}")
    private String serviceKey;

    @Value("${business.api.url}")
    private String apiUrl;

    public BusinessResponseDto checkBusiness(String bNo) {
        // 1. 외부 API 요청용 DTO 생성
        ExternalRequestDto requestDto = new ExternalRequestDto();
        requestDto.setB_no(List.of(bNo));

        // 2. URL 생성 및 API 호출
        String url = apiUrl + "?serviceKey=" + serviceKey;
        ResponseEntity<Map> response = restTemplate.postForEntity(url, requestDto, Map.class);

        // 3. 응답 파싱
        Map body = response.getBody();
        List<Map<String, Object>> data = (List<Map<String, Object>>) body.get("data");
        Map<String, Object> result = data.get(0);

        // 4. [가공 로직 추가] API 결과 문구(tax_type)를 기반으로 상태 파악
        String taxType = (String) result.get("tax_type");
        BizStatus status = BizStatus.of(taxType);

        // 5. 우리의 Response DTO로 변환 (추가된 필드 적용)
        return BusinessResponseDto.builder()
                .b_no((String) result.get("b_no"))
                .tax_type(taxType) // 원본 문구
                .statusDesc(status.getDescription()) // "계속사업자" 등 가공 문구
                .statusColor(status.getColorTag())   // "success" 등 색상 태그
                .queryDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                .build();
    }
}