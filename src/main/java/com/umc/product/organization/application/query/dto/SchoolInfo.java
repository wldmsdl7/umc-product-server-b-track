package com.umc.product.organization.application.query.dto;

public record SchoolInfo(
        Long schoolId,
        String name,
        String shortName,
        String description
) { }
