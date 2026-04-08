package com.jihye.bizcheck.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class BusinessResponseDto {

    private String b_no;
    private String tax_type;      // API 원본 메시지
    private String statusDesc;   // "계속사업자" 등 가공된 문구
    private String statusColor;  // "success", "danger" 등 UI용 색상
    private String queryDate;    // 조회 시각

//    private String b_no;
//    private String status;
//    private String tax_type;

//      "b_no": "1234567890",
//      "status": "VALID",
//      "tax_type": "일반과세자"

}
