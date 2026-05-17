package com.umc.product.organization.adapter.in.web.dto.response;

import com.umc.product.organization.application.query.dto.SchoolInfo;

public record SchoolResponse(
        Long schoolId,
        String name,
        String description,
        String abbreviation
) {
    public static SchoolResponse from(SchoolInfo info) {
        return new SchoolResponse(
                info.schoolId(),
                info.name(),
                info.shortName(),
                info.description()
        );
    }
}