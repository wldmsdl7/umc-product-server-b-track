package com.umc.product.organization.adapter.in.web.dto.response;

import com.umc.product.organization.application.query.dto.GenerationInfo;

public record GenerationResponse(
        Long generationId,
        String name
) {
    public static GenerationResponse from (GenerationInfo info) {
        return new GenerationResponse(
                info.generationId(),
                info.name()
        );
    }
}