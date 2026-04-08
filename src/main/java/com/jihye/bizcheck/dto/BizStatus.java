package com.jihye.bizcheck.dto;

import lombok.Getter;

@Getter
public enum BizStatus {
    ACTIVE("01", "계속사업자", "success"),
    CLOSED("02", "폐업자", "danger"),
    SUSPENDED("03", "휴업자", "warning"),
    UNKNOWN("99", "확인불가", "secondary");

    private final String code;
    private final String description;
    private final String colorTag; // 프론트엔드 배지 색상용

    BizStatus(String code, String description, String colorTag) {
        this.code = code;
        this.description = description;
        this.colorTag = colorTag;
    }

    public static BizStatus of(String description) {
        if (description.contains("계속")) return ACTIVE;
        if (description.contains("폐업")) return CLOSED;
        if (description.contains("휴업")) return SUSPENDED;
        return UNKNOWN;
    }
}