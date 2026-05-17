package com.umc.product.organization.application.query.dto;

public record StudyMemberInfo(
        Long memberId,
        String memberName,
        String schoolName,
        Boolean isLeader
) { }