package com.umc.product.organization.adapter.in.web.dto.response;

import com.umc.product.organization.application.query.dto.SchoolDetailInfo;

import java.util.List;

public record SchoolDetailResponse(
        Long schoolId,
        String name,
        String shortName,
        String description,
        List<GenerationResponse> generations
) {
    public static SchoolDetailResponse from(SchoolDetailInfo info) {
        return new SchoolDetailResponse(
                info.schoolId(),
                info.name(),
                info.shortName(),
                info.description(),
                info.generations().stream()
                        .map(GenerationResponse::from)
                        .toList()
        );
    }
}