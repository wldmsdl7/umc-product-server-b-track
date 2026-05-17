package com.umc.product.organization.application.query.dto;

import java.util.List;

public record SchoolDetailInfo(
        Long schoolId,
        String name,
        String shortName,
        String description,
        List<GenerationInfo> generations
) { }