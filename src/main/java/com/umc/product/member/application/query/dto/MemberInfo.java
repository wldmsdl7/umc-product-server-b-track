package com.umc.product.member.application.query.dto;

import com.umc.product.member.domain.enums.Part;

public record MemberInfo(
        Long memberId,
        String name,
        Part role
) {}