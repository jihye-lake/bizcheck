package com.jihye.bizcheck.service;

import com.jihye.bizcheck.dto.BusinessResponseDto;
import org.springframework.stereotype.Service;

@Service
public class BusinessService {

    public BusinessResponseDto checkBusiness(String bNo) {

        return BusinessResponseDto.builder()
                .b_no(bNo)
                .status("VALID")
                .tax_type("일반과세자")
                .build();
    }
}
