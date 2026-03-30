package com.jihye.bizcheck.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
//public List<String> getB_no() { ... }
//public void setB_no(List<String> b_no) { ... }
public class ExternalRequestDto {
    private List<String> b_no; //외부 API 요구사항 때문에 추가!
}
