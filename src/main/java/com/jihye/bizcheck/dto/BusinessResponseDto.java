package com.jihye.bizcheck.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class BusinessResponseDto {

    private String b_no;
    private String status;
    private String tax_type;

//      "b_no": "1234567890",
//      "status": "VALID",
//      "tax_type": "일반과세자"

}
